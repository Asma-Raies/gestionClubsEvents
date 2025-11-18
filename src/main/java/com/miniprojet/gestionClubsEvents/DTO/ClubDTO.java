package com.miniprojet.gestionClubsEvents.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter 
@Setter
public class ClubDTO {
    private Long id;
    private String nom;
    private String description;
    private Long moderateurId;
    private String moderateurNom;
}