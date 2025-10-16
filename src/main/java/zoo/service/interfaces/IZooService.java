package zoo.service.interfaces;

import zoo.models.animals.Animal;
import zoo.models.animals.interfaces.IPettable;
import zoo.models.items.Thing;
import zoo.models.items.interfaces.IInventory;

import java.util.List;


public interface IZooService {

    boolean admitAnimal(Animal animal);
    void placeThingOnBalance(Thing thing);
    int calculateTotalFoodRequired();

    List<IPettable> getContactAnimals();
    List<IInventory> getInventoryList();
}