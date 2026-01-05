package works.debounces.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import works.debounces.Veincutter;

public class VeincutterCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
    	if (sender instanceof Player player) {
    		if (!player.hasPermission("veincutter.admin")) {
    			player.sendMessage("No permission.");
    			return true;
    		}
    		
    		if (args.length == 0) {
    			player.sendMessage("/veincutter reload - Reloads configuration");
    			player.sendMessage("/veincutter forcetoggle - Force toggles Veincutter for a player, regardless of permission");
    			player.sendMessage("/veincutter checktoggle - Checks if a player has Veincutter enabled");
    			player.sendMessage("/veincutter debug - Enables debug mode");
    			return true;
    		}
    		
    		Veincutter instance = Veincutter.getInstance();
    		switch (args[0]) {
    		case "reload":
    			player.sendMessage("Reloaded.");
    			break;
    		case "forcetoggle":
    			if (args.length == 2) {
    				Player target = Bukkit.getPlayer(args[1]);
    				
    				if (target == null || !target.isOnline()) {
    	    			player.sendMessage("This player isn't online.");
    					return true;
    				}
    				
    	    		if (instance.affectedPlayers.contains(target)) {
    	    			instance.affectedPlayers.remove(target);
    	    			target.sendMessage("Veincutter will no longer work for you.");
            			player.sendMessage("Veincutter has been toggled off for " + target.getName() + ".");
                    	instance.sendDebugMessage("Player " + target.getName() + " can no longer use Veincutter. Cause: ForceToggle-" + player.getName());
    	    		} else {
    	    			instance.affectedPlayers.add(target);
    	    			target.sendMessage("Veincutter will now work for you.");
            			player.sendMessage("Veincutter has been toggled on for " + target.getName() + ".");
                    	instance.sendDebugMessage("Player " + target.getName() + " can use Veincutter. Cause: ForceToggle-" + player.getName());
    	    		}
    			} else {
        			player.sendMessage("/veincutter forcetoggle [player]");
    			}
    			break;
    		case "checktoggle":
    			if (args.length == 2) {
    				Player target = Bukkit.getPlayer(args[1]);
    				
    				if (target == null || !target.isOnline()) {
    	    			player.sendMessage("This player isn't online.");
    					return true;
    				}

        			player.sendMessage("Veincutter is " + (instance.affectedPlayers.contains(target) ? "on" : "off") + " for " + target.getName() + ".");
    			} else {
        			player.sendMessage("/veincutter checktoggle [player]");
    			}
    			break;
    		case "debug":
    			instance.debugMode = !instance.debugMode;
    			
    			if (instance.debugMode)
    				player.sendMessage("Debug mode has been enabled.");
    			else
    				player.sendMessage("Debug mode has been disabled.");
    			break;
    		}
    	}
        return true;
    }
}