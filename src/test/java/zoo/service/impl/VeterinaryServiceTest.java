package zoo.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import zoo.models.animals.Animal;
import zoo.models.animals.impl.Tiger;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VeterinaryServiceTest {

    @Mock
    private Random random;

    @InjectMocks
    private VeterinaryService veterinaryService;

    @Test
    void checkHealth_shouldReturnTrueAndSetHealthy_whenRandomIsPositive() {
        Animal tiger = new Tiger("Тестовый Тигр", 10);
        when(random.nextInt(10)).thenReturn(5);

        boolean isHealthy = veterinaryService.checkHealth(tiger);

        assertTrue(isHealthy, "Метод должен был вернуть true");
        assertTrue(tiger.isHealthy(), "У животного должен был установиться флаг isHealthy = true");
    }

    @Test
    void checkHealth_shouldReturnFalseAndSetNotHealthy_whenRandomIsZero() {
        Animal tiger = new Tiger("Больной Тигр", 10);
        when(random.nextInt(10)).thenReturn(0);

        boolean isHealthy = veterinaryService.checkHealth(tiger);

        assertFalse(isHealthy, "Метод должен был вернуть false");
        assertFalse(tiger.isHealthy(), "У животного должен был установиться флаг isHealthy = false");
    }
}