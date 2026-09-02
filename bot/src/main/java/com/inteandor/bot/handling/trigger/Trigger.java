package com.inteandor.bot.handling.trigger;

import java.util.Objects;

public abstract class Trigger {
    private final String triggerValue;

    public Trigger(String triggerValue) {
        this.triggerValue = triggerValue;
    }

    public String getTriggerValue() {
        return triggerValue;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Trigger trigger = (Trigger) object;
        return Objects.equals(triggerValue, trigger.triggerValue);
    }

    @Override
    public int hashCode() {
        return Objects.hash(triggerValue, this.getClass());
    }
}
