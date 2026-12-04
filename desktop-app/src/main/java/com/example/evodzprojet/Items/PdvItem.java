package com.example.evodzprojet.Items;

public class PdvItem {
    private String id;
    private String idPdv;

    private String nom;
    private String numero;
    private String wilaya;
    private String commune;
    private String statut;

    private String journees;

    private CommerciauxItem commercialPdv;

    private String statutPaiement;

    private String longitude;

    private String latitude;


    public PdvItem(String id, String idPdv, String nom, String numero, String wilaya, String commune, String statut, String journees, CommerciauxItem commercialPdv, String statutPaiement, String longitude, String latitude) {
        this.id = id;
        this.idPdv = idPdv;
        this.nom = nom;
        this.numero = numero;
        this.wilaya = wilaya;
        this.commune = commune;
        this.statut = statut;
        this.journees = journees;
        this.commercialPdv = commercialPdv;
        this.statutPaiement = statutPaiement;
        this.longitude = longitude;
        this.latitude = latitude;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdPdv() {
        return idPdv;
    }

    public void setIdPdv(String idPdv) {
        this.idPdv = idPdv;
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

    public String getCommune() {
        return commune;
    }

    public void setCommune(String commune) {
        this.commune = commune;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getJournees() {
        return journees;
    }

    public void setJournees(String journees) {
        this.journees = journees;
    }

    public CommerciauxItem getCommercialPdv() {
        return commercialPdv;
    }

    public void setCommercialPdv(CommerciauxItem commercialPdv) {
        this.commercialPdv = commercialPdv;
    }

    public String getStatutPaiement() {
        return statutPaiement;
    }

    public void setStatutPaiement(String statutPaiement) {
        this.statutPaiement = statutPaiement;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }
}
