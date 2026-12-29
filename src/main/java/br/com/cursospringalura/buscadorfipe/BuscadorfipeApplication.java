package br.com.cursospringalura.buscadorfipe;


import br.com.cursospringalura.buscadorfipe.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class BuscadorfipeApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(BuscadorfipeApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Principal principal = new Principal();
        principal.exibeMenu();
    }
}

