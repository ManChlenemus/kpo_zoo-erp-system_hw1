package zoo.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import zoo.models.animals.Animal;
import zoo.models.animals.impl.Rabbit;
import zoo.models.animals.impl.Tiger;
import zoo.models.items.Thing;
import zoo.models.items.impl.Table;
import zoo.models.items.interfaces.IInventory;
import zoo.repository.impl.AnimalRepository;
import zoo.repository.impl.ThingRepository;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ZooServiceTest {

    @Mock
    private VeterinaryService veterinaryService;
    @Mock
    private AnimalRepository animalRepository;
    @Mock
    private ThingRepository thingRepository;

    @InjectMocks
    private ZooService zooService;

    @Test
    void admitAnimal_shouldSaveAnimal_whenItIsHealthy() {
        Animal tiger = new Tiger("тигар", 15);
        when(veterinaryService.checkHealth(tiger)).thenReturn(true);
        boolean result = zooService.admitAnimal(tiger);
        assertThat(result).isTrue();
        verify(animalRepository, times(1)).save(tiger);
        assertThat(tiger.getInventoryNumber()).isGreaterThanOrEqualTo(100);
    }

    @Test
    void admitAnimal_shouldNotSaveAnimal_whenItIsNotHealthy() {
        Animal tiger = new Tiger("больной тигар", 15);
        when(veterinaryService.checkHealth(tiger)).thenReturn(false);
        boolean result = zooService.admitAnimal(tiger);
        assertThat(result).isFalse();
        verify(animalRepository, never()).save(tiger);
    }

    @Test
    void placeThingOnBalance_shouldSaveThing() {
        Thing table = new Table("просто стол");
        zooService.placeThingOnBalance(table);
        verify(thingRepository, times(1)).save(table);
        assertThat(table.getInventoryNumber()).isGreaterThanOrEqualTo(100);
    }

    @Test
    void calculateTotalFoodRequired_shouldReturnCorrectSum() {
        Animal tiger = new Tiger("тигр", 15);
        Animal rabbit = new Rabbit("кролик", 2, 8);
        when(animalRepository.findAll()).thenReturn(List.of(tiger, rabbit));
        int totalFood = zooService.calculateTotalFoodRequired();
        assertThat(totalFood).isEqualTo(17);
    }

    @Test
    void calculateTotalFoodRequired_shouldReturnZero_whenNoAnimals() {
        when(animalRepository.findAll()).thenReturn(List.of());
        int totalFood = zooService.calculateTotalFoodRequired();
        assertThat(totalFood).isEqualTo(0);
    }

    @Test
    void getContactAnimals_shouldReturnOnlyFriendlyHerbos() {
        Animal tiger = new Tiger("хищник", 10);
        Rabbit friendlyRabbit = new Rabbit("добрый", 2, 9);
        Rabbit shyRabbit = new Rabbit("не совсем добрый", 2, 4);
        when(animalRepository.findAll()).thenReturn(List.of(tiger, friendlyRabbit, shyRabbit));
        var contactAnimals = zooService.getContactAnimals();
        assertThat(contactAnimals)
                .hasSize(1)
                .containsExactly(friendlyRabbit);
    }

    @Test
    void getInventoryList_shouldReturnCombinedListOfAnimalsAndThings() {
        Animal tiger = new Tiger("тигр = animal", 10);
        Thing table = new Table("стол = thing");
        when(animalRepository.findAll()).thenReturn(List.of(tiger));
        when(thingRepository.findAll()).thenReturn(List.of(table));
        List<IInventory> inventoryList = zooService.getInventoryList();
        assertThat(inventoryList)
                .hasSize(2)
                .containsExactlyInAnyOrder(tiger, table);
    }
}