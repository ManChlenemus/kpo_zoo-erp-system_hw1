package zoo.models.animals;

public abstract class Predator extends Animal {
    protected Predator(String name, int foodAmount) {
        super(name, foodAmount);
    }
}