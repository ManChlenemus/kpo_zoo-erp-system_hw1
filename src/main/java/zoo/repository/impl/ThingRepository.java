package zoo.repository.impl;

import org.springframework.stereotype.Repository;
import zoo.models.items.Thing;
import zoo.repository.interfaces.IRepository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ThingRepository implements IRepository<Thing> {

    private final List<Thing> items = new ArrayList<>();

    @Override
    public void save(Thing item) {
        items.add(item);
    }

    @Override
    public List<Thing> findAll() {
        return new ArrayList<>(items);
    }
}