package rachid.gestion_locations_immeubles.Dao.Interfaces;

import rachid.gestion_locations_immeubles.Models.UniteLocation;

import java.util.List;

public interface IUniteLocationDAO extends IGenericDAO<UniteLocation> {
    List<UniteLocation> findByImmeubleId(Long immeubleId);
}
