package com.Alex.WineCellar.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "wines")
public class Wine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotBlank(message = "Name is required")
    private String name;
    @Min(value = 1900, message = "Vintage must be => 1900")
    private int vintage;
    @NotNull(message = "Type is required")
    @Enumerated(EnumType.STRING)
    private WineType type;
    @DecimalMin(value = "0.0", inclusive = true, message = "ABV must be >= 0")
    @DecimalMax(value = "100.0", inclusive = true, message = "ABV must be <= 100")
    private double abv;
    @NotBlank(message = "Region is required")
    private String region;
    @Min(value = 0, message = "Quantity must be >= 0")
    private int quantity;

    public Wine() {}
    public Wine(Integer id, String name, int vintage, WineType type,
                double abv, String region, int quantity) {
        this.id = id;
        this.name = name;
        this.vintage = vintage;
        this.type = type;
        this.abv = abv;
        this.region = region;
        this.quantity = quantity;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getVintage() {
        return vintage;
    }

    public void setVintage(int vintage) {
        this.vintage = vintage;
    }

    public WineType getType() {
        return type;
    }

    public void setType(WineType type) {
        this.type = type;
    }

    public double getAbv() {
        return abv;
    }

    public void setAbv(double abv) {
        this.abv = abv;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }




    }

