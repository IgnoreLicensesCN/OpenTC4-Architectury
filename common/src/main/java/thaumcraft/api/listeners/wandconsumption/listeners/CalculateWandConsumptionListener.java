package thaumcraft.api.listeners.wandconsumption.listeners;

import org.jetbrains.annotations.NotNull;
import thaumcraft.api.listeners.wandconsumption.ConsumptionModifierCalculationContext;

public abstract class CalculateWandConsumptionListener implements Comparable<CalculateWandConsumptionListener> {
    public final int priority;
    public CalculateWandConsumptionListener(int priority) {
        this.priority = priority;
    }

    public abstract void onCalculation(ConsumptionModifierCalculationContext context);

    @Override
    public int compareTo(@NotNull CalculateWandConsumptionListener o) {
        return Integer.compare(priority, o.priority);
    }
}
