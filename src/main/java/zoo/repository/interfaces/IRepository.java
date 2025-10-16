package zoo.repository.interfaces;

import java.util.List;

public interface IRepository<T> {
    void save(T entity);
    List<T> findAll();
}