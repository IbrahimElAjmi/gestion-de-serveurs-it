package com.projetTechnique.gestionDeServeursIT.model;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.projetTechnique.gestionDeServeursIT.exceptions.ArgumentNotValideException;
import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

@Entity
public class Serveur {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "adresse_ip")
    @Pattern(
            regexp = "^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)(\\.)){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$",
            message = "Adresse IP invalide"
    )
    private String adresseIP;
    @Column(name = "ram_go")
    private int ramGo;

    @Column(name = "prix_location")
    @Positive
    private double prixLocation;


    @Column(name = "mot_de_pass_admin")
    private String motDePassAdmin;

    public Serveur() {}
    public Serveur(Long id, String adresseIP, int ramGo, double prixLocation, String motDePasseAdmin) {
        this.id = id;
        this.adresseIP = adresseIP;
        this.ramGo = ramGo;
        this.prixLocation = prixLocation;
        this.motDePassAdmin = motDePasseAdmin;
    }




    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }


@Column(name="adresse_ip")
    public String getAdresseIP() {
        return adresseIP;
    }
    public void setAdresseIP(String adresseIP) {
        this.adresseIP = adresseIP;
    }

    public int getRamGo() {
        return ramGo;
    }
    public void setRamGo(int ramGo) {
        if ((ramGo & (ramGo - 1)) == 0) {
            this.ramGo = ramGo;
        } else {
            throw new ArgumentNotValideException("ARGUMENT NOT VALIDE");
        }
    }

    public double getPrixLocation() {
        return prixLocation;
    }
    public void setPrixLocation(double prixLocation) {
        this.prixLocation = prixLocation;
    }

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    public String getMotDePasseAdmin() {
        return motDePassAdmin;
    }
    public void setMotDePasseAdmin(String motDePasseAdmin) {
        this.motDePassAdmin = motDePasseAdmin;
    }

}
