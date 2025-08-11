package rachid.gestion_locations_immeubles.Dao.Interfaces;

import rachid.gestion_locations_immeubles.Models.Locataire;

public interface ILocataireDAO extends IGenericDAO<Locataire> {
    Locataire findByEmail(String email);
}