package zoo.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import zoo.models.animals.Animal;
import zoo.models.animals.interfaces.IPettable;
import zoo.models.items.Thing;
import zoo.models.items.interfaces.IInventory;
import zoo.repository.impl.AnimalRepository;
import zoo.repository.impl.ThingRepository;
import zoo.service.impl.VeterinaryService;
import zoo.service.interfaces.IZooService;
import java.util.concurrent.atomic.AtomicInteger;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ZooService implements IZooService {
    private final AtomicInteger inventoryCounter = new AtomicInteger(100);

    private final VeterinaryService veterinaryService;
    private final AnimalRepository animalRepository;
    private final ThingRepository thingRepository;

    @Autowired
    public ZooService(VeterinaryService veterinaryService, AnimalRepository animalRepository, ThingRepository thingRepository) {
        this.veterinaryService = veterinaryService;
        this.animalRepository = animalRepository;
        this.thingRepository = thingRepository;
    }


    @Override
    public boolean admitAnimal(Animal animal) {
        System.out.println("Проверка здоровья для: " + animal.getName());
        boolean isHealthy = veterinaryService.checkHealth(animal);

        if (isHealthy) {
            int newInventoryNumber = inventoryCounter.getAndIncrement();
            animal.setInventoryNumber(newInventoryNumber);
            System.out.println(animal.getName() + " здоров и принят в зоопарк  (инв. номер "
                    + animal.getInventoryNumber() + ")");
            animalRepository.save(animal);
            return true;
        } else {
            System.out.println(animal.getName() + " не прошел медосмотр и не может быть принят.");
            return false;
        }
    }

    @Override
    public void placeThingOnBalance(Thing thing) {
        int newInventoryNumber = inventoryCounter.getAndIncrement();
        thing.setInventoryNumber(newInventoryNumber);
        System.out.println("Предмет '" + thing.getName() + "' (инв. номер " + newInventoryNumber + ") поставлен на баланс.");
        thingRepository.save(thing);
    }

    @Override
    public int calculateTotalFoodRequired() {
        return animalRepository.findAll().stream()
                .mapToInt(Animal::getFoodAmount)
                .sum();
    }

    @Override
    public List<IPettable> getContactAnimals() {
        return animalRepository.findAll().stream()
                .filter(animal -> animal instanceof IPettable)
                .map(animal -> (IPettable) animal)
                .filter(pettable -> pettable.getKindness() > 5)
                .collect(Collectors.toList());
    }

    @Override
    public List<IInventory> getInventoryList() {
        List<Animal> animals = animalRepository.findAll();
        List<Thing> things = thingRepository.findAll();

        List<IInventory> inventoryList = new ArrayList<>();
        inventoryList.addAll(animals);
        inventoryList.addAll(things);

        return inventoryList;
    }
}
