package br.com.fiap.rogueAPI.controllers;

import br.com.fiap.rogueAPI.models.Characters;
import br.com.fiap.rogueAPI.services.CharacterService;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;

import java.util.List;

@RestController
@RequestMapping("characters")
public class CharacterController {
    @Autowired
    private CharacterService service;

    private final Logger log = LoggerFactory.getLogger(getClass());

    @GetMapping
    public ResponseEntity<List<Characters>> listAll() {
        return ResponseEntity.ok(service.getAllCharacters());
    }

    @PostMapping
    public ResponseEntity<Characters> createTask(@RequestBody Characters characters){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.addCharacter(characters));
    }

    @GetMapping("{CharacterCode}")
    public ResponseEntity<Characters> getCharacterbyCharacterCode(@PathVariable String CharacterCode){
        log.info("Obtendo dados do personagem {}", CharacterCode);
        return ResponseEntity.ok(service.getCharacterByCharacterCode(CharacterCode));
    }

    @DeleteMapping("{CharacterCode}")
    public ResponseEntity<Void> deleteCharacter(@PathVariable String CharacterCode){
        log.info("Deletando personagem com código {}", CharacterCode );
        service.deleteCharacter(CharacterCode);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("{CharacterCode}")
    public ResponseEntity<Characters> updateCharacter(@PathVariable String CharacterCode, @RequestBody Characters characters){
        log.info("Atualizando tarefa com código {} com os dados {}", CharacterCode, characters);
        return ResponseEntity.ok( service.updateCharacter(CharacterCode, characters) );
    }
}
