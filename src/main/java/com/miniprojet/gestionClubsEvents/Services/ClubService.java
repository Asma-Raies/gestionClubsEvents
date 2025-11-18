package com.miniprojet.gestionClubsEvents.Services;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.miniprojet.gestionClubsEvents.DTO.ClubDTO;
import com.miniprojet.gestionClubsEvents.Model.Club;
import com.miniprojet.gestionClubsEvents.Model.Moderateur;
import com.miniprojet.gestionClubsEvents.Model.User;
import com.miniprojet.gestionClubsEvents.Repository.ClubRepository;
import com.miniprojet.gestionClubsEvents.Repository.UserRepository;

import jakarta.transaction.Transactional;
@Service
@Transactional
public class ClubService {

    @Autowired
    private ClubRepository clubRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService; // Pour récupérer l'utilisateur connecté

    // === Ajouter un club (par Super Admin ou Admin) ===
    public ClubDTO addClub(ClubDTO clubDTO) {
        Club club = new Club();
        club.setNom(clubDTO.getNom());
        club.setDescription(clubDTO.getDescription());

        club = clubRepository.save(club);
        return mapToDTO(club);
    }

    // === Supprimer un club (par Super Admin ou Admin) ===
    public void deleteClub(Long id) {
        Club club = clubRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Club non trouvé"));

        // Libérer le modérateur
        if (club.getModerateur() != null) {
            Moderateur mod = club.getModerateur();
            mod.setClub(null);
            userRepository.save(mod);
        }

        clubRepository.delete(club);
    }

    // === Modifier un club (par son Modérateur uniquement) ===
    public ClubDTO updateClub(Long clubId, ClubDTO clubDTO) {
        Club club = clubRepository.findById(clubId)
                .orElseThrow(() -> new RuntimeException("Club non trouvé"));

        User currentUser = userService.getCurrentUser();
        if (!(currentUser instanceof Moderateur) || !club.getModerateur().equals(currentUser)) {
            throw new RuntimeException("Accès refusé : vous n'êtes pas le modérateur de ce club");
        }

        club.setNom(clubDTO.getNom());
        club.setDescription(clubDTO.getDescription());

        club = clubRepository.save(club);
        return mapToDTO(club);
    }

    // === Attribuer un modérateur à un club (par Admin) ===
    public ClubDTO assignModerateur(Long clubId, Long moderateurId) {
        Club club = clubRepository.findById(clubId)
                .orElseThrow(() -> new RuntimeException("Club non trouvé"));

        Moderateur moderateur = userRepository.findById(moderateurId)
                .filter(u -> u instanceof Moderateur)
                .map(u -> (Moderateur) u)
                .orElseThrow(() -> new RuntimeException("Modérateur non trouvé"));

        // Si le club avait déjà un modérateur, le libérer
        if (club.getModerateur() != null) {
            club.getModerateur().setClub(null);
        }

        club.setModerateur(moderateur);
        moderateur.setClub(club);

        club = clubRepository.save(club);
        userRepository.save(moderateur);

        return mapToDTO(club);
    }

    // === Lister tous les clubs ===
    public List<ClubDTO> getAllClubs() {
        return clubRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // === Récupérer un club par ID ===
    public ClubDTO getClubById(Long id) {
        Club club = clubRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Club non trouvé"));
        return mapToDTO(club);
    }

    // === Mapper Entity → DTO ===
    private ClubDTO mapToDTO(Club club) {
        ClubDTO dto = new ClubDTO();
        dto.setId(club.getId());
        dto.setNom(club.getNom());
        dto.setDescription(club.getDescription());

        if (club.getModerateur() != null) {
            dto.setModerateurId(club.getModerateur().getId());
            dto.setModerateurNom(club.getModerateur().getNom() + " " + club.getModerateur().getPrenom());
        }

        return dto;
    }
}