package zoo.repository.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import zoo.models.animals.Animal;
import zoo.models.animals.impl.Tiger;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class AnimalRepositoryTest {

    private AnimalRepository animalRepository;

    @BeforeEach
    void setUp() {
        animalRepository = new AnimalRepository();
    }

    @Test
    void save_shouldAddAnimalToList() {
        Animal tiger = new Tiger("тигр", 10);
        animalRepository.save(tiger);
        List<Animal> animals = animalRepository.findAll();
        assertThat(animals).hasSize(1);
        assertThat(animals.getFirst()).isEqualTo(tiger);
    }

    @Test
    void findAll_shouldReturnAllSavedAnimals() {
        Animal tiger1 = new Tiger("тигр 1", 10);
        Animal tiger2 = new Tiger("тигр 2", 12);
        animalRepository.save(tiger1);
        animalRepository.save(tiger2);
        List<Animal> animals = animalRepository.findAll();
        assertThat(animals)
                .hasSize(2)
                .containsExactlyInAnyOrder(tiger1, tiger2);
    }

    @Test
    void findAll_shouldReturnEmptyList_whenNoAnimalsSaved() {
        List<Animal> animals = animalRepository.findAll();
        assertThat(animals).isEmpty();
    }

    @Test
    void findAll_shouldReturnCopyOfList_notTheOriginal() {
        Animal tiger = new Tiger("тигр 3", 10);
        animalRepository.save(tiger);
        List<Animal> animals = animalRepository.findAll();
        animals.clear();
        assertThat(animalRepository.findAll()).hasSize(1);
    }
}