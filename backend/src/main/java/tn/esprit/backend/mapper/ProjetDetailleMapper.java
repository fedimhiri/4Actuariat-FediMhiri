package tn.esprit.backend.mapper;

import tn.esprit.backend.dto.request.ProjetDetailleRequest;
import tn.esprit.backend.dto.response.ProjetDetailleResponse;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

public final class ProjetDetailleMapper {

    private ProjetDetailleMapper() {
    }

    public static ProjetDetaille toNewEntity(ProjetDetailleRequest request) {
        return mapEntity(request, null);
    }

    public static ProjetDetaille toEntity(ProjetDetailleRequest request) {
        return mapEntity(request, request.id());
    }

    private static ProjetDetaille mapEntity(
            ProjetDetailleRequest request, Long id) {

        ProjetDetaille detail = ProjetDetaille.builder()
                .id(id)
                .description(request.description())
                .technologie(request.technologie())
                .coutProvisoire(request.coutProvisoire())
                .dateDebut(request.dateDebut())
                .build();

        if (request.projet() != null) {
            detail.setProjet(
                    Projet.builder()
                            .id(request.projet().id())
                            .build());
        }

        return detail;
    }

    public static ProjetDetailleResponse toResponse(ProjetDetaille detail) {
        if (detail == null) {
            return null;
        }

        return new ProjetDetailleResponse(
                detail.getId(),
                detail.getDescription(),
                detail.getTechnologie(),
                detail.getCoutProvisoire(),
                detail.getDateDebut(),
                ProjetMapper.toResponse(detail.getProjet())
        );
    }
}
