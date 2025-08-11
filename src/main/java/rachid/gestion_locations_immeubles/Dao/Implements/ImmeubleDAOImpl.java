package rachid.gestion_locations_immeubles.Dao.Implements;

import rachid.gestion_locations_immeubles.Dao.Interfaces.IImmeubleDAO;
import rachid.gestion_locations_immeubles.Models.Immeuble;

public class ImmeubleDAOImpl extends GenericDAOImpl<Immeuble> implements IImmeubleDAO {

    public ImmeubleDAOImpl() {
        super(Immeuble.class);
    }
}
