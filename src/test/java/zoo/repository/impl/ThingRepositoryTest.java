package zoo.repository.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import zoo.models.items.Thing;
import zoo.models.items.impl.Computer;
import zoo.models.items.impl.Table;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ThingRepositoryTest {

    private ThingRepository thingRepository;

    @BeforeEach
    void setUp() {
        thingRepository = new ThingRepository();
    }

    @Test
    void save_shouldAddThingToList() {
        Thing computer = new Computer("Test Computer");
        thingRepository.save(computer);
        List<Thing> things = thingRepository.findAll();

        assertThat(things).hasSize(1);
        assertThat(things.get(0)).isEqualTo(computer);
    }

    @Test
    void findAll_shouldReturnAllSavedThings() {
        Thing computer = new Computer("MacBook");
        Thing table = new Table("Oak Table");
        thingRepository.save(computer);
        thingRepository.save(table);
        List<Thing> things = thingRepository.findAll();

        assertThat(things)
                .hasSize(2)
                .containsExactlyInAnyOrder(computer, table);
    }

    @Test
    void findAll_shouldReturnEmptyList_whenNoThingsSaved() {
        List<Thing> things = thingRepository.findAll();

        assertThat(things).isEmpty();
    }

    @Test
    void findAll_shouldReturnCopyOfList_notTheOriginal() {
        Thing computer = new Computer("iMac");
        thingRepository.save(computer);
        List<Thing> things = thingRepository.findAll();
        things.clear();

        assertThat(thingRepository.findAll()).hasSize(1);
    }
}