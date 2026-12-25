package tn.esprit.backend.mapper;

import tn.esprit.backend.dto.request.EntrepriseRequest;
import tn.esprit.backend.dto.response.EntrepriseResponse;
import tn.esprit.backend.entity.Entreprise;

public final class EntrepriseMapper {

    private EntrepriseMapper() {
    }

    public static Entreprise toNewEntity(EntrepriseRequest request) {
        return mapEntity(request, null);
    }

    public static Entreprise toEntity(EntrepriseRequest request) {
        return mapEntity(request, request.id());
    }

    private static Entreprise mapEntity(
            EntrepriseRequest request, Long id) {

        Entreprise entreprise = new Entreprise();

        entreprise.setId(id);
        entreprise.setNom(request.nom());
        entreprise.setAdresse(request.adresse());

        return entreprise;
    }

    public static EntrepriseResponse toResponse(Entreprise entreprise) {

        if (entreprise == null) {
            return null;
        }

        return new EntrepriseResponse(
                entreprise.getId(),
                entreprise.getNom(),
                entreprise.getAdresse()
        );
    }
}
