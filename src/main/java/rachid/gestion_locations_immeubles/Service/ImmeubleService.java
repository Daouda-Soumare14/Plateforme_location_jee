package rachid.gestion_locations_immeubles.Service;

import rachid.gestion_locations_immeubles.Dao.Implements.ImmeubleDAOImpl;
import rachid.gestion_locations_immeubles.Models.Immeuble;

public class ImmeubleService {

    private static final ImmeubleDAOImpl immeubleDaoImp  = new ImmeubleDAOImpl();

    public void addImmeuble(Immeuble immeuble) {
        immeubleDaoImp.save(immeuble);
    }

    public void updateImmeuble(Immeuble immeuble) {
        immeubleDaoImp.update(immeuble);
    }

    public void deleteImmeuble(Immeuble immeuble) {
        Immeuble immeubleToDelete = findById(immeuble.getId());
        if (immeubleToDelete != null) {
            immeubleDaoImp.delete(immeubleToDelete);
        }
    }

    public Immeuble findById(Long id) {
        return immeubleDaoImp.findById(id);
    }

    public Iterable<Immeuble> findAll() {
        return immeubleDaoImp.findAll();
    }


}
