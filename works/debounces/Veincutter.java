package works.debounces;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import works.debounces.commands.*;
import works.debounces.listener.*;

public class Veincutter extends JavaPlugin {

	private static Veincutter instance;
	
	public Material[] natural_blocks = {
			Material.GRASS_BLOCK, Material.SNOW_BLOCK, Material.PODZOL, Material.DIRT, Material.RED_MUSHROOM_BLOCK, Material.MUSHROOM_STEM, Material.WATER, Material.LAVA, Material.SNOW
	};
	
	public Material[] foilage = {
			Material.SHORT_GRASS, Material.TALL_GRASS, Material.FERN, Material.LARGE_FERN, Material.DEAD_BUSH,
			Material.MOSS_BLOCK, Material.MOSS_CARPET, Material.SEAGRASS, Material.TALL_SEAGRASS, Material.KELP,
			Material.KELP_PLANT, Material.HANGING_ROOTS, Material.VINE, Material.CAVE_VINES, Material.CAVE_VINES_PLANT,
			Material.TWISTING_VINES, Material.TWISTING_VINES_PLANT, Material.WEEPING_VINES,
			Material.WEEPING_VINES_PLANT, Material.RED_MUSHROOM
	};
	
	public Material[] flowers = {
			Material.DANDELION, Material.POPPY, Material.BLUE_ORCHID, Material.ALLIUM, Material.AZURE_BLUET,
			Material.RED_TULIP, Material.ORANGE_TULIP, Material.WHITE_TULIP, Material.PINK_TULIP, Material.OXEYE_DAISY,
			Material.CORNFLOWER, Material.LILY_OF_THE_VALLEY, Material.WITHER_ROSE, Material.TORCHFLOWER,
			Material.OPEN_EYEBLOSSOM, Material.CLOSED_EYEBLOSSOM, Material.SUNFLOWER, Material.LILAC,
			Material.ROSE_BUSH, Material.PEONY, Material.PITCHER_PLANT
	};
	
	public HashMap<Material, Integer> distanceBetween;
	public List<Player> affectedPlayers;
	public boolean debugMode;
	
    @Override
    public void onEnable() {
    	instance = this;
    	
    	debugMode = false;
    	distanceBetween = new HashMap<>();
    	distanceBetween.put(Material.OAK_LOG, 4);
    	distanceBetween.put(Material.BIRCH_LOG, 3);
    	distanceBetween.put(Material.SPRUCE_LOG, 7);
    	distanceBetween.put(Material.JUNGLE_LOG, 7);
    	distanceBetween.put(Material.ACACIA_LOG, 8);
    	distanceBetween.put(Material.DARK_OAK_LOG, 6);
    	distanceBetween.put(Material.MANGROVE_LOG, 5);
    	distanceBetween.put(Material.CHERRY_LOG, 7);
    	distanceBetween.put(Material.PALE_OAK_LOG, 4);
    	
    	affectedPlayers = new ArrayList<>();
    	
    	this.getCommand("toggleveincutter").setExecutor(new ToggleVeincutter());
    	this.getCommand("veincutter").setExecutor(new VeincutterCommand());
        getServer().getPluginManager().registerEvents(new BreakListener(this), this);
        getServer().getPluginManager().registerEvents(new JoinListener(this), this);
    }
    
    public static Veincutter getInstance() {
    	return instance;
    }
    
    public void sendDebugMessage(String message) {
    	if (!debugMode)
    		return;
    	
    	Logger.getLogger("Veincutter").log(Level.INFO, message);
    	for (Player player : Bukkit.getOnlinePlayers()) {
    		if (player.hasPermission("veincutter.admin")) {
    			player.sendMessage("[Veincutter Debug] " + message);
    		}
    	}
    }
    
}
