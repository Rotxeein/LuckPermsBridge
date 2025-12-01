package org.luckpermsbridge.luckpermsbridge;

import net.luckperms.api.LuckPerms;
import net.luckperms.api.event.node.NodeAddEvent;
import net.luckperms.api.event.node.NodeRemoveEvent;
import net.luckperms.api.event.node.NodeMutateEvent;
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

        // NODE ADD EVENT
        api.getEventBus().subscribe(this, NodeAddEvent.class, event -> {
            Bukkit.getScheduler().runTask(this, () -> {
                Bukkit.getPluginManager().callEvent(new LuckPermsNodeAddBukkitEvent(event));
            });
        });

        // NODE REMOVE EVENT
        api.getEventBus().subscribe(this, NodeRemoveEvent.class, event -> {
            Bukkit.getScheduler().runTask(this, () -> {
                Bukkit.getPluginManager().callEvent(new LuckPermsNodeRemoveBukkitEvent(event));
            });
        });

        // NODE MUTATE EVENT (opsiyonel)
        api.getEventBus().subscribe(this, NodeMutateEvent.class, event -> {
            Bukkit.getScheduler().runTask(this, () -> {
                Bukkit.getPluginManager().callEvent(new LuckPermsNodeMutateBukkitEvent(event));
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

class LuckPermsNodeRemoveBukkitEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final NodeRemoveEvent luckPermsEvent;

    public LuckPermsNodeRemoveBukkitEvent(NodeRemoveEvent event) {
        this.luckPermsEvent = event;
    }

    public NodeRemoveEvent getLuckPermsEvent() {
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

class LuckPermsNodeMutateBukkitEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final NodeMutateEvent luckPermsEvent;

    public LuckPermsNodeMutateBukkitEvent(NodeMutateEvent event) {
        this.luckPermsEvent = event;
    }

    public NodeMutateEvent getLuckPermsEvent() {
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
