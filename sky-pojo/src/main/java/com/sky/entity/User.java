package com.sky.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "user")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "openid")
    private String openid;

    private String name;

    private String phone;

    private String sex;

    @Column(name = "id_number")
    private String idNumber;

    private String avatar;

    @Column(name = "create_time")
    private LocalDateTime createTime;


    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
    }

}