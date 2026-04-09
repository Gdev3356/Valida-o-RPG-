package br.com.fiap.rogueAPI.services;

import br.com.fiap.rogueAPI.exceptions.BusinessException;
import br.com.fiap.rogueAPI.exceptions.ResourceNotFoundException;
import br.com.fiap.rogueAPI.models.Characters;
import br.com.fiap.rogueAPI.repositories.CharacterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CharacterService {

    @Autowired
    private CharacterRepository repository;

    private static final int MIN_LETTERS = 3;
    private static final int MAX_LETTERS = 50;

    private static final double MIN_HP = 0;

    private static final int MIN_LEVEL = 1;
    private static final int MAX_LEVEL = 100;

    private static final int MIN_AGE = 12;
    private static final int MAX_AGE = 120;

    public List<Characters> getAllCharacters() {
        return repository.findAll();
    }

    public Characters addCharacter(Characters characters) {

        if (characters.getCreatedAt() != null && characters.getCreatedAt().isAfter(LocalDate.now())) {
            throw new BusinessException(characters.getCreatedAt() + " é uma data inválida!");
        }

        if (characters.getEmail() == null || characters.getEmail().isBlank()) {
            throw new BusinessException("O campo de email não deve estar vazio.");
        }

        if (characters.getName() == null || characters.getName().isBlank()) {
            throw new BusinessException("O campo de nome de personagem não deve estar vazio.");
        }

        if (characters.getName().length() < MIN_LETTERS || characters.getName().length() > MAX_LETTERS) {
            throw new BusinessException(
                    "O nome " + characters.getName() + " não é válido, são apenas permitidos nomes com no mínimo 3 letras e no máximo 50!");
        }

        if (characters.getHP() < MIN_HP) {
            throw new BusinessException(
                    "O valor de " + characters.getHP() + " não é válido, o valor deve ser decimal, no mínimo 0!");
        }

        boolean validEmail = characters.getEmail().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
        boolean validCharacterCode = characters.getCharacterCode().matches("CHAR-\\d{4}");
        boolean validClass = characters.getClasses().matches("(?i)Warrior | Mage | Rogue | Paladir | Archer");

        if (!validEmail) {
            throw new BusinessException(
                    "O email inserido: " + characters.getEmail() + ". Não é um formato válido para registro.");
        }

        if (!validCharacterCode) {
            throw new BusinessException(
                    "O código de personagem: " + characters.getCharacterCode() + "\nNão se encaixa com o formato esperado, exemplo: CHAR-1234");
        }

        if (!validClass) {
            throw new BusinessException(
                    "A classe: " + characters.getClasses() + " não é uma classe válida para registro!\n Selecione entre Warrior, Mage, Rouge, Paladin ou Archer.");
        }

        if (characters.getLevel() < MIN_LEVEL || characters.getLevel() > MAX_LEVEL) {
            throw new BusinessException(
                    "O valor de "+ characters.getLevel() + " é inválido, os valores devem ser inteiros, entre 1 e 100!");
        }

        if (characters.getAge() < MIN_AGE || characters.getAge() > MAX_AGE) {
            throw new BusinessException(
                    "O usuário deve ter no mínimo 12 anos e no máximo 120 " + characters.getAge() + "!");
        }

        return repository.save(characters);
    }

    public Characters getCharacterByCharacterCode(String CharacterCode) {
        return findCharacterByCharacterCode(CharacterCode);
    }

    public void deleteCharacter(String CharacterCode) {
        findCharacterByCharacterCode(CharacterCode);
        repository.deleteById(CharacterCode);
    }

    public Characters updateCharacter(String CharacterCode, Characters newCharacters) {
        findCharacterByCharacterCode(CharacterCode);

        if (newCharacters.getEmail() == null || newCharacters.getEmail().isBlank()) {
            throw new BusinessException("O campo de email não deve estar vazio.");
        }

        if (newCharacters.getName() == null || newCharacters.getName().isBlank()) {
            throw new BusinessException("O campo de nome de personagem não deve estar vazio.");
        }

        if (newCharacters.getName().length() < MIN_LETTERS || newCharacters.getName().length() > MAX_LETTERS) {
            throw new BusinessException(
                    "O nome " + newCharacters.getName() + " não é válido, são apenas permitidos nomes com no mínimo 3 letras e no máximo 50!");
        }

        if (newCharacters.getHP() < MIN_HP) {
            throw new BusinessException(
                    "O valor de " + newCharacters.getHP() + " não é válido, o valor deve ser decimal, no mínimo 0!");
        }

        boolean validEmail = newCharacters.getEmail().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
        boolean validCharacterCode = newCharacters.getCharacterCode().matches("CHAR-\\d{4}");
        boolean validClass = newCharacters.getClasses().matches("(?i)Warrior | Mage | Rogue | Paladir | Archer");

        if (!validEmail) {
            throw new BusinessException(
                    "O email inserido: " + newCharacters.getEmail() + ". Não é um formato válido para registro.");
        }

        if (!validCharacterCode) {
            throw new BusinessException(
                    "O código de personagem: " + newCharacters.getCharacterCode() + "\nNão se encaixa com o formato esperado, exemplo: CHAR-1234");
        }

        if (!validClass) {
            throw new BusinessException(
                    "A classe: " + newCharacters.getClasses() + " não é uma classe válida para registro!\n Selecione entre Warrior, Mage, Rouge, Paladin ou Archer.");
        }

        if (newCharacters.getLevel() < MIN_LEVEL || newCharacters.getLevel() > MAX_LEVEL) {
            throw new BusinessException(
                    "O valor de "+ newCharacters.getLevel() + " é inválido, os valores devem ser inteiros, entre 1 e 100!");
        }

        if (newCharacters.getAge() < MIN_AGE || newCharacters.getAge() > MAX_AGE) {
            throw new BusinessException(
                    "O usuário deve ter no mínimo 12 anos e no máximo 120 " + newCharacters.getAge() + "!");
        }

        newCharacters.setCharacterCode(CharacterCode);
        return repository.save(newCharacters);
    }

    private Characters findCharacterByCharacterCode(String CharacterCode) {
        return repository.findById(CharacterCode)
                .orElseThrow(() -> new ResourceNotFoundException("Personagem", CharacterCode));
    }
}
