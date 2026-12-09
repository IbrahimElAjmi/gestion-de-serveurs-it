package com.projetTechnique.gestionDeServeursIT.repository;

import org.springframework.data.jpa.repository.Query;
import com.projetTechnique.gestionDeServeursIT.model.Serveur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;



@Repository
public interface ServeurDao extends JpaRepository<Serveur, Long> {

    public List<Serveur> findByRamGoGreaterThan(int ram);
    public List<Serveur> findByRamGoLessThan(int ram);
    public Serveur findByAdresseIP(String adresseIP);
    public List<Serveur> findByAdresseIPContaining(String adresseIP);
    public List<Serveur> findAllByOrderByPrixLocationAsc();
    public List<Serveur> findAllByOrderByPrixLocationDesc();
    //JPQL
    @Query("Select SUM(s.ramGo) from Serveur s")
    public int generateSumDesRamGo();
    public Boolean existsByAdresseIP(String adresseIP);


}
