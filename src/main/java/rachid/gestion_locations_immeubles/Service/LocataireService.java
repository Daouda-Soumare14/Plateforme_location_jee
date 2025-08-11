package rachid.gestion_locations_immeubles.Service;

import rachid.gestion_locations_immeubles.Dao.Implements.LocataireDAOImpl;
import rachid.gestion_locations_immeubles.Models.Locataire;

public class LocataireService {

    private static final LocataireDAOImpl locataireDaoImp = new LocataireDAOImpl();

    public void addLocataire(Locataire locataire) {
        locataireDaoImp.save(locataire);
    }

    public void updateLocataire(Locataire locataire) {
        locataireDaoImp.update(locataire);
    }

    public void deleteLocataire(Locataire locataire) {
        Locataire locataireToDelete = findById(locataire.getId());
        if (locataireToDelete != null) {
            locataireDaoImp.delete(locataireToDelete);
        }
    }

    public Locataire findById(Long id) {
        return locataireDaoImp.findById(id);
    }

    public Iterable<Locataire> findAll() {
        return locataireDaoImp.findAll();
    }
}
