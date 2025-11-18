package com.sesame.ds.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Guichet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_guichet;
    private String nom;


    @OneToMany(mappedBy = "guichet_categorie")
    private List<Archive> archives;

}
