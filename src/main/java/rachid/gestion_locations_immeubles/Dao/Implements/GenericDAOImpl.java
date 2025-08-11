package rachid.gestion_locations_immeubles.Dao.Implements;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import rachid.gestion_locations_immeubles.Dao.Interfaces.IGenericDAO;
import rachid.gestion_locations_immeubles.JpaUtils.JPAUtil;

import java.util.List;

public abstract class GenericDAOImpl<T> implements IGenericDAO<T> {

    private final Class<T> entityClass;

    protected GenericDAOImpl(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    @Override
    public void save(T entity) {
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction entityTransaction = entityManager.getTransaction();
        try {
            entityTransaction.begin();
            entityManager.persist(entity);
            entityTransaction.commit();
            entityManager.close();
        } catch (Exception e) {
            entityTransaction.rollback();
        }
    }

    @Override
    public void update(T entity) {
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction entityTransaction = entityManager.getTransaction();
        try {
            entityTransaction.begin();
            entityManager.merge(entity);
            entityTransaction.commit();
            entityManager.close();
        } catch (Exception e) {
            entityTransaction.rollback();
        }
    }

    @Override
    public void delete(T entity) {
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction entityTransaction = entityManager.getTransaction();
        try {
            entityTransaction.begin();
            entityManager.remove(entity);
            entityTransaction.commit();
            entityManager.close();
        } catch (Exception e) {
            entityTransaction.rollback();
        }
    }

    public T findById(Long id) {
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        return entityManager.find(entityClass, id);
    }

    public List<T> findAll() {
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        return entityManager.createQuery("SELECT e FROM " + entityClass.getSimpleName() + " e", entityClass).getResultList();
    }

}
