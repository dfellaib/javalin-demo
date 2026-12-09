package com.infobasic.sw;

import com.infobasic.sw.controller.StudenteController;
import io.javalin.Javalin;

public class App
{
    public static void main( String[] args )
    {
        // Creare ed avviare il server (7070)
        Javalin app = Javalin.create().start(7070);

        // Creiamo una rotta di test (/health)
        app.get("/health", ctx -> ctx.result("I am alive!") );

        StudenteController studenteController = new StudenteController();
        studenteController.registraRotte(app);
    }
}
