package rachid.gestion_locations_immeubles.Dao.Interfaces;

import rachid.gestion_locations_immeubles.Models.Paiement;

import java.util.List;

public interface IPaiementDAO extends IGenericDAO<Paiement> {
    List<Paiement> findByContratId(Long contratId);
}
