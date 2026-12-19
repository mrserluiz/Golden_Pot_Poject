package br.com.ethercraft.goldenpot.gift;

import java.util.Objects;
import java.util.UUID;

/** Immutable identity and appearance; transitions never select another variant. */
public record GiftRecord(UUID id, UUID recipient, String variant, String furniture,
                         String animationModel, String reward, String title, String lore,
                         State state, boolean debug) {
    public enum State { PREPARED, PLACED, CARRIED, OPENING, CLAIM_PENDING, DELIVERED }
    public GiftRecord {
        Objects.requireNonNull(id); Objects.requireNonNull(recipient); Objects.requireNonNull(state);
        for (String value : new String[]{variant,furniture,animationModel,reward,title,lore})
            if (value == null || value.isBlank()) throw new IllegalArgumentException("Missing gift field");
    }
    public GiftRecord transition(UUID actor, State next) {
        if (!recipient.equals(actor)) throw new SecurityException("Not recipient");
        boolean allowed = switch (state) {
            case PREPARED -> next == State.PLACED;
            case PLACED -> next == State.CARRIED || next == State.OPENING;
            case CARRIED -> next == State.PLACED;
            case OPENING -> next == State.CLAIM_PENDING;
            case CLAIM_PENDING -> next == State.DELIVERED;
            case DELIVERED -> false;
        };
        if (!allowed) throw new IllegalStateException(state + " -> " + next);
        return new GiftRecord(id,recipient,variant,furniture,animationModel,reward,title,lore,next,debug);
    }
}
