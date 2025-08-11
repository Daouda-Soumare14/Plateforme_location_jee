package rachid.gestion_locations_immeubles.Dao.Implements;

import jakarta.persistence.EntityManager;
import rachid.gestion_locations_immeubles.Dao.Interfaces.ILocataireDAO;
import rachid.gestion_locations_immeubles.JpaUtils.JPAUtil;
import rachid.gestion_locations_immeubles.Models.Locataire;

public class LocataireDAOImpl extends GenericDAOImpl<Locataire> implements ILocataireDAO {

    public LocataireDAOImpl() {
        super(Locataire.class);
    }

    @Override
    public Locataire findByEmail(String email) {
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        return entityManager.createQuery("SELECT l FROM Locataire l WHERE l.email = :email", Locataire.class)
                .setParameter("email", email)
                .getSingleResult();
    }
}
