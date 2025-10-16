package zoo.models.animals;

import lombok.Getter;
import lombok.Setter;
import zoo.models.animals.interfaces.IAlive;
import zoo.models.items.interfaces.IInventory;

@Getter
public abstract class Animal implements IAlive, IInventory {
    private final String name;
    private final int foodAmount;
    private int inventoryNumber;
    @Setter
    private boolean isHealthy;

    protected Animal(String name, int foodAmount) {
        this.name = name;
        this.foodAmount = foodAmount;
        isHealthy = false;
    }

    @Override
    public void setInventoryNumber(int number) {
        this.inventoryNumber = number;
    }

    @Override
    public String toString() {
        return String.format("%s (inv# %d, food: %dkg/day, healthy: %b)",
                name, inventoryNumber, foodAmount, isHealthy);
    }
}