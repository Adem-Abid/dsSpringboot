package com.sesame.ds.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Archive {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_archive;
    private String nom;
    private Date date;
    private int taille;


    @ManyToMany(mappedBy = "archive_service")
    private List<Service> services;

    @OneToOne(mappedBy = "archive_utilisateur")
    private Utilisateur utilisateur;

    @ManyToOne
    private Categorie categorie_archive;

    @ManyToOne
    private Guichet guichet_categorie;

}
