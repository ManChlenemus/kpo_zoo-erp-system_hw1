package zoo.models.items;

import lombok.Getter;
import zoo.models.items.interfaces.IInventory;

@Getter
public abstract class Thing implements IInventory {
    private final String name;
    private int inventoryNumber;

    public Thing(String name) {
        this.name = name;
    }

    @Override
    public void setInventoryNumber(int number) {
        this.inventoryNumber = number;
    }

    @Override
    public String toString() {
        return String.format("%s (inv# %d)", name, inventoryNumber);
    }
}