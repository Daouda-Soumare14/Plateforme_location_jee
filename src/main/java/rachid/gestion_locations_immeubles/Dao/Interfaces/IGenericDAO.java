package rachid.gestion_locations_immeubles.Dao.Interfaces;

import java.util.List;

public interface IGenericDAO<T> {
    void save(T entity);
    void update(T entity);
    void delete(T entity);
    T findById(Long id);
    List<T> findAll();
}

