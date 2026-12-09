package com.infobasic.sw.controller;

import com.infobasic.sw.model.Studente;
import io.javalin.Javalin;
import io.javalin.http.Context; //occhio agli import corretti

import java.util.ArrayList;

// Controller lega la richiesta HTTP invocando il Service corrispondente e scrive la rispsota
public class StudenteController {

    public void registraRotte(Javalin app){
        // negli endpoints devo mettere il nome dell'entità (Studente) e i metodi
        // http discriminano quale metodo invocare

        // this::trovaTuttiStudenti invoco in maniera funzionale il metodo statico
        app.get("/studenti", this::trovaTuttiStudenti);
        /*app.get("/studenti/{id}");
        app.post("/studenti");
        app.put("/studenti");
        app.delete("/studenti/{id}");*/
    }

    public void trovaTuttiStudenti(Context cxt){
        cxt.json(new ArrayList<Studente>());
    }

}
