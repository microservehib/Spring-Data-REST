package org.example.spring_data_rest;

import org.example.spring_data_rest.Repository.ClientRepository;
import org.example.spring_data_rest.Repository.CompteRepository;
import org.example.spring_data_rest.entities.Client;
import org.example.spring_data_rest.entities.Compte;
import org.example.spring_data_rest.entities.TypeCompte;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import java.util.Date;

@SpringBootApplication
public class SpringDataRestApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringDataRestApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository,
                            ClientRepository clientRepository,
                            RepositoryRestConfiguration restConfiguration) {

        return args -> {
            // Exposer les IDs dans les JSON
            restConfiguration.exposeIdsFor(Compte.class, Client.class);

            // Créer des clients
            Client c1 = clientRepository.save(new Client(null, "Amal", "amal@gmail.com"));
            Client c2 = clientRepository.save(new Client(null, "Ali", "ali@gmail.com"));

            // Créer des comptes
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, c1));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.COURANT, c1));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, c2));

            // Afficher les comptes en console
            compteRepository.findAll().forEach(System.out::println);
        };
    }
}
