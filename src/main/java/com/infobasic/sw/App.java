package com.infobasic.sw;

import com.infobasic.sw.controller.StudenteController;
import com.infobasic.sw.service.StudenteService;
import io.javalin.Javalin;

public class App
{
    public static void main( String[] args )
    {
        // Creare ed avviare il server (7070)
        Javalin app = Javalin.create().start(7070);

        // Creiamo una rotta di test (/health)
        app.get("/health", ctx -> ctx.result("I am alive!") );


        // Dove faccio il new di StudenteService? In app oppure in Controller
        // Metto in App per separazione responsabilità tra classi
        StudenteService studenteService = new StudenteService();
        StudenteController studenteController = new StudenteController(studenteService);
        studenteController.registraRotte(app);
    }
}
