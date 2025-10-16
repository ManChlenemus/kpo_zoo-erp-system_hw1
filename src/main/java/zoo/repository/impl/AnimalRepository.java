package zoo.repository.impl;

import org.springframework.stereotype.Repository;
import zoo.models.animals.Animal;
import zoo.repository.interfaces.IRepository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AnimalRepository implements IRepository<Animal> {

    private final List<Animal> animals = new ArrayList<>();

    @Override
    public void save(Animal animal) {
        animals.add(animal);
    }

    @Override
    public List<Animal> findAll() {
        return new ArrayList<>(animals);
    }
}