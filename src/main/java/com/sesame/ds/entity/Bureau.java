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
public class Bureau {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_bureau;
    private String nom;

    @OneToMany
    private List<Guichet> guichets;
}
