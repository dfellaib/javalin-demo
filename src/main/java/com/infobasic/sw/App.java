package com.infobasic.sw;

import io.javalin.Javalin;

public class App
{
    public static void main( String[] args )
    {
        // Creare ed avviare il server (7070)
        Javalin app = Javalin.create().start(7070);

        // Creiamo una rotta di test (/health)
        app.get("/health", ctx -> ctx.result("I am alive!") );
    }
}
