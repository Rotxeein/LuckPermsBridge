package org.luckpermsbridge.luckpermsbridge;

import net.luckperms.api.LuckPerms;
import net.luckperms.api.event.node.NodeAddEvent;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

public final class LuckPermsBridge extends JavaPlugin {

    @Override
    public void onEnable() {
        LuckPerms api = getServer().getServicesManager().load(LuckPerms.class);
        if (api == null) {
            getLogger().severe("LuckPerms bulunamadı!");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        // LuckPerms event listener'ı kaydet
        api.getEventBus().subscribe(this, NodeAddEvent.class, event -> {
            // Bukkit event'ı tetikle
            Bukkit.getScheduler().runTask(this, () -> {
                Bukkit.getPluginManager().callEvent(new LuckPermsNodeAddBukkitEvent(event));
            });
        });

        getLogger().info("LuckPermsBridge etkinleştirildi.");
    }
}

class LuckPermsNodeAddBukkitEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final NodeAddEvent luckPermsEvent;

    public LuckPermsNodeAddBukkitEvent(NodeAddEvent event) {
        this.luckPermsEvent = event;
    }

    public NodeAddEvent getLuckPermsEvent() {
        return luckPermsEvent;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
