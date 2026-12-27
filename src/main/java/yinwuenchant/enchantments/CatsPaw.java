package yinwuenchant.enchantments;

import yinwuenchant.YinwuEnchantments;
import yinwuenchant.manager.ConfigManager;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.CreatureSpawnEvent;

public class CatsPaw extends CustomEnchantment {
    private final ConfigManager configManager;

    private double range = 16.0;
    private final FleeGoal fleeGoal = new FleeGoal();

    public CatsPaw(YinwuEnchantments plugin) {
        super(plugin, "cats_paw", "猫爪", 1, new Material[] {
            Material.LEATHER_BOOTS, Material.CHAINMAIL_BOOTS,
            Material.IRON_BOOTS, Material.GOLDEN_BOOTS,
            Material.DIAMOND_BOOTS, Material.NETHERITE_BOOTS,
        });
        this.configManager = plugin.getConfigManager();
    }

    @Override public Component displayName(int level) { return Component.text("猫爪"); }

    private volatile io.papermc.paper.threadedregions.scheduler.ScheduledTask scanTask;

    private void stopScan() {
        var previous = scanTask;
        scanTask = null;
        if (previous != null) previous.cancel();
    }

    @Override
    public synchronized void onEnable() {
        stopScan();
        if (!configManager.isEnchantmentEnabled("cats_paw")) return;
        range = plugin.getConfig().getDouble("enchantments.cats_paw.range", 16.0);
        int interval = plugin.getConfig().getInt("enchantments.cats_paw.check-interval", 60);

        // 周期检测：实时读取每个在线玩家盔甲栏靴子，有猫爪则恐吓周围苦力怕
        scanTask = plugin.getServer().getGlobalRegionScheduler().runAtFixedRate(plugin, (task) -> {
            for (Player player : plugin.getServer().getOnlinePlayers()) {
                player.getScheduler().run(plugin, t -> {
                    if (scanTask != task || !player.isOnline()) return;
                    var boots = player.getInventory().getBoots();
                    if (hasEnchantment(boots)) {
                        fleeGoal.fleeFrom(player, plugin, Creeper.class, range, 1.5, 30,
                            Sound.ENTITY_CAT_HISS, Particle.HEART);
                    }
                }, null);
            }
        }, 1L, Math.max(1L, interval));
    }

    @Override
    public synchronized void onDisable() {
        stopScan();
        fleeGoal.clear();
    }

    @Override
    public void registerEventSubscribers() {
        plugin.getEnchantmentManager().subscribeEvent(CreatureSpawnEvent.class, event -> {
            if (event.getEntity() instanceof Creeper creeper) {
                // 生成时实时检测附近有猫爪靴子的玩家
                var current = scanTask;
                creeper.getScheduler().runDelayed(plugin, t -> {
                    if (current == null || current != scanTask) return;
                    var spawn = creeper.getLocation();
                    for (Player player : creeper.getWorld().getPlayers()) {
                        player.getScheduler().run(plugin, t2 -> {
                            if (current != scanTask || !player.isOnline() || player.getWorld() != spawn.getWorld()) return;
                            var boots = player.getInventory().getBoots();
                            if (hasEnchantment(boots)
                                && player.getLocation().distanceSquared(spawn) <= range * range) {
                                fleeGoal.fleeFrom(player, plugin, Creeper.class, range, 1.5, 30,
                                    Sound.ENTITY_CAT_HISS, Particle.HEART);
                            }
                        }, null);
                    }
                }, null, 5L);
            }
        });
    }
}
