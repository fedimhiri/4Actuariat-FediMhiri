package tn.esprit.backend.mapper;

import tn.esprit.backend.dto.request.EquipeRequest;
import tn.esprit.backend.dto.response.EquipeResponse;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;

public final class EquipeMapper {

    private EquipeMapper() {
    }

    public static Equipe toNewEntity(EquipeRequest request) {
        return mapEntity(request, null);
    }

    public static Equipe toEntity(EquipeRequest request) {
        return mapEntity(request, request.id());
    }

    private static Equipe mapEntity(
            EquipeRequest request, Long id) {

        Equipe equipe = new Equipe();

        equipe.setId(id);
        equipe.setNom(request.nom());
        equipe.setSpecialite(request.specialite());

        if (request.entreprise() != null) {
            Entreprise entreprise = new Entreprise();
            entreprise.setId(request.entreprise().id());
            equipe.setEntreprise(entreprise);
        }

        return equipe;
    }

    public static EquipeResponse toResponse(Equipe equipe) {

        if (equipe == null) {
            return null;
        }

        return new EquipeResponse(
                equipe.getId(),
                equipe.getNom(),
                equipe.getSpecialite(),
                EntrepriseMapper.toResponse(equipe.getEntreprise())
        );
    }
}
