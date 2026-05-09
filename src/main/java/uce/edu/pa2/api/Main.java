package uce.edu.pa2.api;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication{

        @Inject
        private RegistrarService registrarService;

        @Override
        public int run(String... args) throws Exception {
            Usuario user1 = new Usuario("Kevin Chicaiza", "kchicaiza@gmail.com");
            Usuario user2 = new Usuario("Ronald Guaman", "rguaman@gmail.com");
            Usuario user3 = new Usuario("Angie Sanchez", "asanchez@gmail.com");
            Usuario user4 = new Usuario("Layla Naranjo", "lnaranjo@gmail.com");

            Evento eventoCritico = new Evento("C");
            Evento eventoNormal = new Evento("N");

            registrarService.registrarEvento(user1, eventoNormal);
            System.out.println("==============================");
            registrarService.registrarEvento(user2, eventoCritico);
            System.out.println("==============================");
            registrarService.registrarEvento(user3, eventoCritico);
            System.out.println("===============================");
            registrarService.registrarEvento(user4, eventoNormal);
            return 0;
        }
        
    }


}
