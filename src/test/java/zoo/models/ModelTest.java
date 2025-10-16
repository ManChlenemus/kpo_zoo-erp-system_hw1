package zoo.models;

import org.junit.jupiter.api.Test;
import zoo.models.animals.impl.Monkey;
import zoo.models.animals.impl.Rabbit;
import zoo.models.animals.impl.Tiger;
import zoo.models.animals.impl.Wolf;
import zoo.models.items.impl.Computer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ModelTest {

    @Test
    void animalConstructor_shouldSetPropertiesCorrectly() {
        String name = "тигр";
        int foodAmount = 15;
        Tiger tiger = new Tiger(name, foodAmount);

        assertThat(tiger.getName()).isEqualTo(name);
        assertThat(tiger.getFoodAmount()).isEqualTo(foodAmount);
        assertThat(tiger.isHealthy()).isFalse();
    }

    @Test
    void herboConstructor_shouldSetKindnessCorrectly() {
        String name = "макака";
        int foodAmount = 5;
        int kindness = 7;
        Monkey monkey = new Monkey(name, foodAmount, kindness);

        assertThat(monkey.getName()).isEqualTo(name);
        assertThat(monkey.getFoodAmount()).isEqualTo(foodAmount);
        assertThat(monkey.getKindness()).isEqualTo(kindness);
    }

    @Test
    void herboConstructor_shouldThrowException_forInvalidKindness() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Rabbit("Слишком злой", 2, 0);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Rabbit("Слишком добрый", 2, 11);
        });
    }

    @Test
    void thingConstructor_shouldSetNameCorrectly() {
        String name = "MacBook Pro";
        Computer computer = new Computer(name);
        assertThat(computer.getName()).isEqualTo(name);
    }

    @Test
    void setters_shouldChangeState() {
        Wolf wolf = new Wolf("волк", 20);
        wolf.setHealthy(true);
        wolf.setInventoryNumber(101);

        assertThat(wolf.isHealthy()).isTrue();
        assertThat(wolf.getInventoryNumber()).isEqualTo(101);
    }

    @Test
    void toString_shouldReturnCorrectlyFormattedString() {
        Computer computer = new Computer("махентохен");
        computer.setInventoryNumber(901);
        String expectedComputerString = "махентохен (inv# 901)";
        assertThat(computer.toString()).isEqualTo(expectedComputerString);

        Tiger tiger = new Tiger("тигр", 15);
        tiger.setInventoryNumber(101);
        tiger.setHealthy(true);
        String expectedTigerString = "тигр (inv# 101, food: 15kg/day, healthy: true)";
        assertThat(tiger.toString()).isEqualTo(expectedTigerString);

        Rabbit rabbit = new Rabbit("рэбит", 2, 9);
        rabbit.setInventoryNumber(202);
        rabbit.setHealthy(false);
        String expectedRabbitString = "рэбит (inv# 202, food: 2kg/day, healthy: false) [kindness: 9/10]";
        assertThat(rabbit.toString()).isEqualTo(expectedRabbitString);
    }
}