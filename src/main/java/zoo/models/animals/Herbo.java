package zoo.models.animals;

import lombok.Getter;
import zoo.models.animals.interfaces.IPettable;

@Getter
public abstract class Herbo extends Animal implements IPettable {
    private final int kindness;

    protected Herbo(String name, int foodAmount, int kindness) {
        super(name, foodAmount);
        if (kindness < 1 || kindness > 10) {
            throw new IllegalArgumentException("Kindness level must be between 1 and 10.");
        }
        this.kindness = kindness;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" [kindness: %d/10]", kindness);
    }
}
