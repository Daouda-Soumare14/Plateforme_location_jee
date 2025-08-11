package rachid.gestion_locations_immeubles.Dao.Interfaces;

import rachid.gestion_locations_immeubles.Models.Utilisateur;

public interface IUtilisateurDAO extends IGenericDAO<Utilisateur> {
    Utilisateur findByEmail(String email);
}

// ajoute register


// ajoute login


// ajoute logout