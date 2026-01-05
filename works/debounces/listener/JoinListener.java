package works.debounces.listener;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import works.debounces.Veincutter;

public class JoinListener implements Listener {

	private Veincutter instance;
	
	public JoinListener(Veincutter instance) {
		this.instance = instance;
	}
	
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        
        if (player.hasPermission("veincutter.use")) {
        	instance.affectedPlayers.add(player);
        	instance.sendDebugMessage("Player " + player.getName() + " can use Veincutter. Cause: JoinWithPermission");
        }
    }
    
    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event) {	
        Player player = event.getPlayer();
        
    	if (instance.affectedPlayers.remove(player))
    		instance.sendDebugMessage("Player " + player.getName() + " can no longer use Veincutter. Cause: LeftWhileAffected");
    }
}