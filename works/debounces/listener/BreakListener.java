package works.debounces.listener;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;

import works.debounces.Veincutter;

public class BreakListener implements Listener {
	
	private Veincutter instance;
	
	public BreakListener(Veincutter instance) {
		this.instance = instance;
	}

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        Block block = event.getBlock();
        
        if (!instance.affectedPlayers.contains(player)) return;
        if (!block.getType().name().endsWith("_LOG")) return;

        ItemStack tool = player.getInventory().getItemInMainHand();
        if (tool == null) return;
        if (!tool.getType().name().endsWith("_AXE")) return;

        Set<Block> logs = getBlocks(block, 384);
        for (Block log : logs) {
            if (!isValidLog(log)) {
                return;
            }
        }

        event.setCancelled(true);

        if (tool.getItemMeta() instanceof Damageable) {
            Damageable meta = (Damageable) tool.getItemMeta();
            for (Block log : logs) {
                log.breakNaturally(tool);
                meta.setDamage(meta.getDamage() - 1);
            }
            tool.setItemMeta(meta);
        } else {
            for (Block log : logs) {
                log.breakNaturally(tool);
            }
        }
    }

    private Set<Block> getBlocks(Block start, int maxBlocks) {
        Set<Block> result = new HashSet<>();
        Queue<Block> queue = new ArrayDeque<>();

        queue.add(start);
        result.add(start);

        Block lastLog = null;
        while (!queue.isEmpty() && result.size() < maxBlocks) {
            Block current = queue.poll();

            for (BlockFace face : BlockFace.values()) { // TODO: accept blocks that are diagonal to the origin
                Block relative = current.getRelative(face);
                if (relative.getType().name().endsWith("_LOG")) {
                	if (lastLog != null && lastLog.getLocation().distance(relative.getLocation()) > 2) {
                		instance.sendDebugMessage("Log " + relative.getType().name() + " halted getBlocks function. Position: " + relative.getLocation().getX() + " " + relative.getLocation().getY() + " " + relative.getLocation().getZ() + " | Log type:" + lastLog.getType().name() + " | Distance/MaxDistance: " + lastLog.getLocation().distance(relative.getLocation()) + "/2");
                		continue;
                	}
                	
                	if (result.add(relative)) {
	                    queue.add(relative);
	                    lastLog = relative;
                	}
                }
                if (relative.getType().name().endsWith("_LEAVES")) {
                	if (lastLog != null && lastLog.getLocation().distance(relative.getLocation()) > instance.distanceBetween.get(lastLog.getType())) {
                		instance.sendDebugMessage("Leave " + relative.getType().name() + " halted getBlocks function. Position: " + relative.getLocation().getX() + " " + relative.getLocation().getY() + " " + relative.getLocation().getZ() + " | Log type:" + lastLog.getType().name() + " | Distance/MaxDistance: " + lastLog.getLocation().distance(relative.getLocation()) + "/" + instance.distanceBetween.get(lastLog.getType()));
                		continue;
                	}
                	
                	if (result.add(relative)) {
                		queue.add(relative);
                	}
                }
            }
        }

        return result;
    }

    private boolean isValidLog(Block log) {
        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                for (int z = -1; z <= 1; z++) {
                    if (x == 0 && y == 0 && z == 0) continue;
                    
                    Block block = log.getRelative(x, y, z);
                    Material type = block.getType();

                    if (type != Material.AIR && !type.name().endsWith("_LOG") && !type.name().endsWith("_LEAVES")
                    		&& !Arrays.stream(instance.natural_blocks).anyMatch(type::equals)
                    		&& !Arrays.stream(instance.foilage).anyMatch(type::equals)
                    		&& !Arrays.stream(instance.flowers).anyMatch(type::equals)) {
                		instance.sendDebugMessage("Block " + type.name() + " failed isValidLog function. Position: " + block.getLocation().getX() + " " + block.getLocation().getY() + " " + block.getLocation().getZ() + " | Log type:" + log.getType().name());
                        return false;
                    }
                }
            }
        }
        return true;
    }
}