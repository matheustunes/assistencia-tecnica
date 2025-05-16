package model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class FormaPagamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    @NotBlank
    private String nome;

    // Getters e Setters
}