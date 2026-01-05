package works.debounces.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import works.debounces.Veincutter;

public class ToggleVeincutter implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
    	if (sender instanceof Player player) {
    		if (!player.hasPermission("veincutter.use")) {
    			player.sendMessage("No permission.");
    			return true;
    		}

    		Veincutter instance = Veincutter.getInstance();
    		if (instance.affectedPlayers.contains(player)) {
    			instance.affectedPlayers.remove(player);
    			player.sendMessage("Veincutter will no longer work for you.");
            	instance.sendDebugMessage("Player " + player.getName() + " can no longer use Veincutter. Cause: ManualToggle");
    		} else {
    			instance.affectedPlayers.add(player);
    			player.sendMessage("Veincutter will now work for you.");
            	instance.sendDebugMessage("Player " + player.getName() + " can use Veincutter. Cause: ManualToggle");
    		}
    	}
        return true;
    }
}