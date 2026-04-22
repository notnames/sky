package com.sky.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "setmeal_dish")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SetmealDish {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "setmeal_id")
    private Long setmealId;

    @Column(name = "dish_id")
    private Long dishId;

    private String name;

    private BigDecimal price;

    private Integer copies;
}