package com.miniprojet.gestionClubsEvents.DTO;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Set;

@Data
@Getter 
@Setter
public class UserDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String password; // Seulement en création
    private String role;
    private Set<Long> clubIds;
    
    
 
}