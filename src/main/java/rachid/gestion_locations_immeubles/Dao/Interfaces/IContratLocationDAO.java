package rachid.gestion_locations_immeubles.Dao.Interfaces;

import rachid.gestion_locations_immeubles.Models.ContratLocation;

import java.util.List;

public interface IContratLocationDAO extends IGenericDAO<ContratLocation> {
    List<ContratLocation> findByLocataireId(Long locataireId);
}