package com.miniprojet.gestionClubsEvents.Controllers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.miniprojet.gestionClubsEvents.DTO.ClubDTO;
import com.miniprojet.gestionClubsEvents.Services.ClubService;

import java.util.List;

@RestController
@RequestMapping("/api/clubs")
public class ClubController {

    @Autowired
    private ClubService clubService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ClubDTO> addClub(@RequestBody ClubDTO clubDTO) {
        return ResponseEntity.ok(clubService.addClub(clubDTO));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteClub(@PathVariable Long id) {
        clubService.deleteClub(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClubDTO> updateClub(@PathVariable Long id, @RequestBody ClubDTO clubDTO) {
        return ResponseEntity.ok(clubService.updateClub(id, clubDTO));
    }

    @PostMapping("/{clubId}/moderateur/{modId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ClubDTO> assignModerateur(@PathVariable Long clubId, @PathVariable Long modId) {
        return ResponseEntity.ok(clubService.assignModerateur(clubId, modId));
    }

    @GetMapping
    public ResponseEntity<List<ClubDTO>> getAllClubs() {
        return ResponseEntity.ok(clubService.getAllClubs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClubDTO> getClub(@PathVariable Long id) {
        return ResponseEntity.ok(clubService.getClubById(id));
    }
}