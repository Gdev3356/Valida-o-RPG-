package br.com.fiap.rogueAPI.models;

import br.com.fiap.rogueAPI.exceptions.BusinessException;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "DDD_CHARACTERS")
public class Characters {
    @Column(nullable = false)
    public String name;
    @Column(nullable = false)
    public String email;
    @Column(nullable = false)
    public int age;
    @Column(nullable = false)
    public String Classes;
    @Column(nullable = false)
    public int level;
    @Column(nullable = false)
    public double HP;
    @Column(nullable = false, updatable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    public LocalDate createdAt = LocalDate.now();
    @Id
    @Column(nullable = false)
    public String characterCode;
}
