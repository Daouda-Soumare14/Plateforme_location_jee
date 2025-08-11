package rachid.gestion_locations_immeubles.Dao.Implements;

import jakarta.persistence.EntityManager;
import rachid.gestion_locations_immeubles.Dao.Interfaces.IPaiementDAO;
import rachid.gestion_locations_immeubles.JpaUtils.JPAUtil;
import rachid.gestion_locations_immeubles.Models.Paiement;

import java.util.List;

public class PaiementDAOImpl extends GenericDAOImpl<Paiement> implements IPaiementDAO {

    public PaiementDAOImpl() {
        super(Paiement.class);
    }

    @Override
    public List<Paiement> findByContratId(Long contratId) {
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        return entityManager.createQuery("SELECT p FROM Paiement p WHERE p.contrat.id = :contratId", Paiement.class)
                .setParameter("contratId", contratId)
                .getResultList();
    }
}
