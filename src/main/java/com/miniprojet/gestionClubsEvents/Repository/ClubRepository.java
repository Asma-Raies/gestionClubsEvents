package com.miniprojet.gestionClubsEvents.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.miniprojet.gestionClubsEvents.Model.Club;

public interface ClubRepository extends JpaRepository<Club, Long> {
}