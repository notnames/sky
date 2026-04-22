package com.sky.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String number;

    private Integer status;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "address_book_id")
    private Long addressBookId;

    @Column(name = "order_time")
    private LocalDateTime orderTime;

    @Column(name = "checkout_time")
    private LocalDateTime checkoutTime;

    @Column(name = "pay_method")
    private Integer payMethod;

    @Column(name = "pay_status")
    private Integer payStatus;

    private BigDecimal amount;

    private String remark;

    private String phone;

    private String address;

    @Column(name = "user_name")
    private String userName;

    private String consignee;

    @Column(name = "cancel_reason")
    private String cancelReason;

    @Column(name = "rejection_reason")
    private String rejectionReason;

    @Column(name = "cancel_time")
    private LocalDateTime cancelTime;

    @Column(name = "estimated_delivery_time")
    private LocalDateTime estimatedDeliveryTime;

    @Column(name = "delivery_status")
    private Integer deliveryStatus;

    @Column(name = "delivery_time")
    private LocalDateTime deliveryTime;

    @Column(name = "pack_amount")
    private Integer packAmount;

    @Column(name = "tableware_number")
    private Integer tablewareNumber;

    @Column(name = "tableware_status")
    private Integer tablewareStatus;

}