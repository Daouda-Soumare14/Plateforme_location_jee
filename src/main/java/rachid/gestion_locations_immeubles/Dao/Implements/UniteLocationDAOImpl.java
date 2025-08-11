package rachid.gestion_locations_immeubles.Dao.Implements;

import jakarta.persistence.EntityManager;
import rachid.gestion_locations_immeubles.Dao.Interfaces.IUniteLocationDAO;
import rachid.gestion_locations_immeubles.JpaUtils.JPAUtil;
import rachid.gestion_locations_immeubles.Models.UniteLocation;

import java.util.List;

public class UniteLocationDAOImpl extends GenericDAOImpl<UniteLocation> implements IUniteLocationDAO {

    public UniteLocationDAOImpl() {
        super(UniteLocation.class);
    }


    @Override
    public List<UniteLocation> findByImmeubleId(Long immeubleId) {
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        return entityManager.createQuery("SELECT u FROM UniteLocation u WHERE u.immeuble.id = :immeubleId", UniteLocation.class)
                .setParameter("immeubleId", immeubleId)
                .getResultList();
    }
}
