package com.infobasic.sw.service;

import com.infobasic.sw.model.Studente;

import java.util.ArrayList;
import java.util.List;

// Classe di Business: dove ho la logica del mio applicativo
public class StudenteService {

    private final List<Studente> studenti = new ArrayList<>();
    private int prossimoId = 1; // mi serve nella POST quando vado a creare

    public StudenteService() {
        studenti.add(new Studente(1, "Test Nome 1", "Test Nome 1"));
        studenti.add(new Studente(2, "Test Nome 2", "Test Cognome 2"));
    }

    public List<Studente> trovaTuttiStudenti() {
        return studenti;
    }

}
