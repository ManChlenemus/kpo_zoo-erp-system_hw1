package zoo.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import zoo.models.animals.Animal;
import zoo.service.interfaces.IVeterinaryService;

import java.util.Random;

@Service
public class VeterinaryService implements IVeterinaryService {
    private final Random random;

    @Autowired
    public VeterinaryService(Random random) {
        this.random = random;
    }

    @Override
    public boolean checkHealth(Animal animal) {
        boolean isHealhy = random.nextInt(10) != 0;
        animal.setHealthy(isHealhy);
        return isHealhy;
    }
}
