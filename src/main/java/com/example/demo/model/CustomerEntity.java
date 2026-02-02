package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

/**
 * The type Customer entity.
 */
@Getter
@Setter
@Entity
@Table(name = "customers_table")
public class CustomerEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false, length = 36)
  @NotNull
  private String id;

  @NotNull
  private String naam;

  @NotNull
  private String straat;

  @NotNull
  private String huisnummer;

  @NotNull
  private String zipcode;

  @NotNull
  private String email;

  @NotNull
  private String phonenumber;

   @NotNull
  private String place;

}