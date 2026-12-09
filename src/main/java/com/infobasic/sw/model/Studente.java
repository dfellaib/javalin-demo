package com.infobasic.sw.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Objects;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Studente {

    // anche int andrebbe bene, dipende dal contesto
    private long id;
    private String nome;
    private String cognome;


    @Override
    // https://projectlombok.org/features/EqualsAndHashCode override con Lombok
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Studente studente = (Studente) o;
        return id == studente.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
