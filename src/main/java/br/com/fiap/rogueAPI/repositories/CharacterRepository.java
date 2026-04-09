package br.com.fiap.rogueAPI.repositories;

import br.com.fiap.rogueAPI.models.Characters;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CharacterRepository extends JpaRepository<Characters, String> {
    String countByCharacterCode(String CharacterCode);
    boolean existsByEmail(String email);
}