/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.biblio.javafxcrud.model;

/**
 *
 * @author mongk
 */
public class Book {
    private Integer id;
    private String titre;
    private String auteur;
    private String annee;
    
    
    public Book(Integer id, String titre, String auteur, String annee){
        this.id=id;
        this.titre=titre;
        this.auteur=auteur;
        this.annee=annee;
    }
        public Book(String titre, String auteur, String annee){
        this.id=id;
        this.titre=titre;
        this.auteur=auteur;
        this.annee=annee;
    }

    /**
     * @return the id
     */
    public Integer getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * @return the titre
     */
    public String getTitre() {
        return titre;
    }

    /**
     * @param titre the titre to set
     */
    public void setTitre(String titre) {
        this.titre = titre;
    }

    /**
     * @return the auteur
     */
    public String getAuteur() {
        return auteur;
    }

    /**
     * @param auteur the auteur to set
     */
    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    /**
     * @return the annee
     */
    public String getAnnee() {
        return annee;
    }

    /**
     * @param annee the annee to set
     */
    public void setAnnee(String annee) {
        this.annee = annee;
    }
}
