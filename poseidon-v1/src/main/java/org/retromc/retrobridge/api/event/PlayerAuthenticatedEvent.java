package org.retromc.retrobridge.api.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;

/**
 * Fired on the main thread when a player transitions to authenticated under the active auth provider.
 * Not fired for the dummy auth fallback.
 * <p>
 * Poseidon V1 variant: V1 has no {@code HandlerList}, so this is a legacy named custom event.
 * Listen for it with {@code @EventHandler(priority = Event.Priority.Normal)} on a listener that implements
 * {@code com.legacyminecraft.poseidon.event.PoseidonCustomListener}. V1 does not deliver custom events to
 * {@code @EventHandler} methods on a plain {@code Listener}.
 */
public class PlayerAuthenticatedEvent extends Event {
    private final Player player;
    private final String providerName;

    public PlayerAuthenticatedEvent(Player player, String providerName) {
        super("PlayerAuthenticatedEvent");
        this.player = player;
        this.providerName = providerName;
    }

    public Player getPlayer() {
        return player;
    }

    public String getProviderName() {
        return providerName;
    }
}
