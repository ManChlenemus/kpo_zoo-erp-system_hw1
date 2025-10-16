package zoo.service.interfaces;

import zoo.models.animals.Animal;

public interface IVeterinaryService {

    boolean checkHealth(Animal animal);
}