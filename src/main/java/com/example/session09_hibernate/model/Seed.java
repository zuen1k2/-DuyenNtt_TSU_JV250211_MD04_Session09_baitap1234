package com.example.session09_hibernate.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table ( name = "seeds")

public class Seed {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column(name = "seed_id")
    private Long seedId;
    @Column(name = "seed_name",columnDefinition = "varchar(100)",nullable = false,unique = true)
    private String seedName;
    @Column (name = "quantity",nullable = false)
    private int quantity;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn (name = "category_id", referencedColumnName = "catalog_id")
    private Category catalog;

}
