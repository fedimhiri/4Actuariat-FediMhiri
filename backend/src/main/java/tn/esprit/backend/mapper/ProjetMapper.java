package tn.esprit.backend.mapper;

import tn.esprit.backend.dto.request.ProjetRequest;
import tn.esprit.backend.dto.response.ProjetResponse;
import tn.esprit.backend.entity.Projet;

public final class ProjetMapper {

    private ProjetMapper() {
    }

    public static Projet toNewEntity(ProjetRequest request) {
        return Projet.builder()
                .sujet(request.sujet())
                .build();
    }

    public static Projet toEntity(ProjetRequest request) {
        return Projet.builder()
                .id(request.id())
                .sujet(request.sujet())
                .build();
    }

    public static ProjetResponse toResponse(Projet projet) {
        if (projet == null) {
            return null;
        }

        return new ProjetResponse(
                projet.getId(),
                projet.getSujet()
        );
    }
}
