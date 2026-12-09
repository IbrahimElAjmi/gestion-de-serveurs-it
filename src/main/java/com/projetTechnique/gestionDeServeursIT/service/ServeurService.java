package com.projetTechnique.gestionDeServeursIT.service;

import com.projetTechnique.gestionDeServeursIT.exceptions.ArgumentNotValideException;
import com.projetTechnique.gestionDeServeursIT.exceptions.DuplicatedServerException;
import com.projetTechnique.gestionDeServeursIT.exceptions.ServerNotFoundException;
import com.projetTechnique.gestionDeServeursIT.model.Serveur;
import com.projetTechnique.gestionDeServeursIT.repository.ServeurDao;
import org.hibernate.type.SerializationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;


@Service
public class ServeurService  {

    private final ServeurDao repo ;
    public ServeurService(ServeurDao repo) {
        this.repo = repo;
    }

    public List<Serveur> findAll() {
        return repo.findAll();
    }
    public Serveur findById(Long id) {
        return repo.findById(id).orElseThrow(
                () -> new ServerNotFoundException("SERVEUR NOT FOUND")
        );
    }
    public Serveur save(Serveur serveur) {
        if (repo.existsByAdresseIP(serveur.getAdresseIP())) {
            throw new DuplicatedServerException("SERVEUR EXISTS");
        }
        if ((serveur.getRamGo() & (serveur.getRamGo() - 1)) != 0) {
            throw new ArgumentNotValideException("ARGUMENT NOT VALIDE");
        }
        // 1. Instanciation de l'encodeur
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        // 2. Chiffrement du mot de passe admin
        String mdpHache = encoder.encode(serveur.getMotDePasseAdmin());
        // 3. Remplacement dans l'objet serveur
        serveur.setMotDePasseAdmin(mdpHache);
        // 4. Sauvegarde en base de données
        return repo.save(serveur);
    }

    public Serveur update(Long id, Serveur serveur) {
        // On vérifie si le serveur existe avant de mettre à jour
        return repo.findById(id).map(existingServeur -> {
            serveur.setId(id); // On s'assure que l'ID reste le même

            if(repo.existsByAdresseIP(serveur.getAdresseIP())) {
                throw new DuplicatedServerException("SERVEUR EXISTS");
            }
            // On chiffre aussi le mot de passe lors d'une mise à jour
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            serveur.setMotDePasseAdmin(encoder.encode(serveur.getMotDePasseAdmin()));


            return repo.save(serveur);
        }).orElseThrow(()->
                new ServerNotFoundException("SERVEUR NOT FOUND "));
    }




    public void deleteById(Long id) {
        if (!repo.existsById(id)) {
            throw new ServerNotFoundException(
                    "Suppression impossible : le serveur avec l'ID " + id + " n'existe pas.");
        }
        repo.deleteById(id);
    }


   public List<Serveur> findByRamGoGreaterThan(int ram){
        if (ram < 1) {
            throw new ArgumentNotValideException("ARGUMENT NOT VALIDE");
        }
        return  repo.findByRamGoGreaterThan(ram);
   }


   public List<Serveur> findByRamGoLessThan(int ram){
        if (ram < 1) {
            throw new ArgumentNotValideException("ARGUMENT NOT VALIDE");
        }
        return  repo.findByRamGoLessThan(ram);
   }

   public String AuthentificationDeAdmin(String addressIp,String modeDePasseAdmin) {
       Serveur s = repo.findByAdresseIP(addressIp);
       if (s != null) {
           BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
           if ( encoder.matches(modeDePasseAdmin, s.getMotDePasseAdmin())) {
               return "CONNEXION AVEC SUCCESS !!!!";
           }else {
               throw new RuntimeException("MODE PASSE INCORRECT");
           }
       }
        throw new ServerNotFoundException("SERVEUR NOT FOUND");
   }


   public List<Serveur> findByAdresseIPContaining(String adresseIP) {
        return repo.findByAdresseIPContaining(adresseIP);
   }

   public List<Serveur> findAllByOrderByPrixLocationAsc() {
        return repo.findAllByOrderByPrixLocationAsc();
   }
   public List<Serveur> findAllByOrderByPrixLocationDesc() {
        return repo.findAllByOrderByPrixLocationDesc();
   }

   public String calculerRamTotal() {
        return "LA SOMME TOTALE DES RAM : "+repo.generateSumDesRamGo();
   }










}
