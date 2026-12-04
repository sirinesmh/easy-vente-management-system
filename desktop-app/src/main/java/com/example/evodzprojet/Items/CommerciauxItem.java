package com.example.evodzprojet.Items;

public class CommerciauxItem {
    private String id;
    private String idComm;
    private String nom;
    private String numero;
    private String wilaya;
    private String statut;

    private String dateCreation;

    public CommerciauxItem(String id, String idComm, String nom, String numero, String wilaya, String statut, String dateCreation) {
        this.id = id;
        this.idComm = idComm;
        this.nom = nom;
        this.numero = numero;
        this.wilaya = wilaya;
        this.statut = statut;
        this.dateCreation = dateCreation;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdComm() {
        return idComm;
    }

    public void setIdComm(String idComm) {
        this.idComm = idComm;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getWilaya() {
        return wilaya;
    }

    public void setWilaya(String wilaya) {
        this.wilaya = wilaya;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(String dateCreation) {
        this.dateCreation = dateCreation;
    }
}
