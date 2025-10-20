package org.sid.tp_spring_data_rest;

import org.sid.tp_spring_data_rest.enums.Genre;
import org.sid.tp_spring_data_rest.model.Centre;
import org.sid.tp_spring_data_rest.model.Etudiant;
import org.sid.tp_spring_data_rest.repository.CentreRepository;
import org.sid.tp_spring_data_rest.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TpSpringDataRestApplication implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(TpSpringDataRestApplication .class, args);
    }
    @Autowired
    EtudiantRepository etudiantRepository;
    @Autowired
    CentreRepository centreRepository;

    @Override
    public void run(String... args) throws Exception {
        Centre c1 = Centre.builder()
                .nomCentre("Centre Casablanca")
                .adresse("Bd Zerktouni, Casablanca")
                .build();
        centreRepository.save(c1);

        Etudiant et1 = Etudiant.builder()
                .nom("Adnani")
                .prenom("Morad")
                .genre(Genre.Homme)
                .centre(c1)
                .build();
        etudiantRepository.save(et1);
    }

}