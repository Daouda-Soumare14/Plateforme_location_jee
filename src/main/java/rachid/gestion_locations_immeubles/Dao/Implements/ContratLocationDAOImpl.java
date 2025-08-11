package rachid.gestion_locations_immeubles.Dao.Implements;

import jakarta.persistence.EntityManager;
import rachid.gestion_locations_immeubles.Dao.Interfaces.IContratLocationDAO;
import rachid.gestion_locations_immeubles.JpaUtils.JPAUtil;
import rachid.gestion_locations_immeubles.Models.ContratLocation;

import java.util.List;

public class ContratLocationDAOImpl extends GenericDAOImpl<ContratLocation> implements IContratLocationDAO {

    public ContratLocationDAOImpl() {
        super(ContratLocation.class);
    }

    @Override
    public List<ContratLocation> findByLocataireId(Long locataireId) {
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        return entityManager.createQuery("SELECT c FROM ContratLocation c WHERE c.locataire.id = :locataireId", ContratLocation.class)
                .setParameter("locataireId", locataireId)
                .getResultList();
    }
}
