package rachid.gestion_locations_immeubles.Dao.Implements;


import jakarta.persistence.EntityManager;
import rachid.gestion_locations_immeubles.Dao.Interfaces.IUtilisateurDAO;
import rachid.gestion_locations_immeubles.JpaUtils.JPAUtil;
import rachid.gestion_locations_immeubles.Models.Utilisateur;

public class UtilisateurDAOImpl extends GenericDAOImpl<Utilisateur> implements IUtilisateurDAO {

    public UtilisateurDAOImpl() {
        super(Utilisateur.class);
    }

    @Override
    public Utilisateur findByEmail(String email) {
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        return entityManager.createQuery("SELECT u FROM Utilisateur u WHERE u.email = :email", Utilisateur.class)
                .setParameter("email", email)
                .getSingleResult();
    }
}
