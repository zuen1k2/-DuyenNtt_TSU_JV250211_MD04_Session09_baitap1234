package com.example.session09_hibernate.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table (name = "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "catalog_id")
    private int catalogId;
    @Column(name = "catalog_name",columnDefinition = "varchar(100)",nullable = false,unique = true)
    private String catalogName;
    @Column (name = "catalog_description",columnDefinition = "text",nullable = false)
    private String description;
    @Column(name = "catalog_status", columnDefinition = "bit default(1)")
    private boolean status;
    @OneToMany(mappedBy = "catalog")
  private List<Seed> seedList;

}
