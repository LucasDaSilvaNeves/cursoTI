package com.example.courses.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Course {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Título é obrigatório")
    private String title;

    @NotBlank(message = "Descrição é obrigatória")
    @Column(length = 2000)
    private String description;

    @Min(value = 1, message = "Carga horária mínima é 1")
    private int hours;

    @DecimalMin(value = "0.0", inclusive = true, message = "Valor deve ser positivo")
    private double price;

    // getters e setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getHours() { return hours; }
    public void setHours(int hours) { this.hours = hours; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
