package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

/**
 * The type Car entity.
 */
@Getter
@Setter
@Entity
@Table(name = "cars_table")
public class CarEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false, length = 36)
  private String id;

  @NotNull
  private String make;

  @NotNull
  private String model;

  @NotNull
  private String version;

  @NotNull
  @Column(name = "number_of_doors", nullable = false)
  private String numberOfDoors;

  @NotNull
  @Column(name = "gross_price", nullable = false)
  private String grossPrice;

  @NotNull
  @Column(name = "nett_price", nullable = false)
  private String nettPrice;

  @NotNull
  @Column(name = "hp", nullable = false)
  private String hp;

}