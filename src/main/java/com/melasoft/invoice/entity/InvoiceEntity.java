package com.melasoft.invoice.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "invoice")
public class InvoiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nip", nullable = false, length = 10)
    private String nip;

    @Column(name = "p1", nullable = false)
    private String p1;

    @Column(name = "p2", nullable = false, length = 256)
    private String p2;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    public InvoiceEntity() {
        this.createdAt = LocalDateTime.now();
    }

    public InvoiceEntity(String nip, String p1, String p2) {
        this.nip = nip;
        this.p1 = p1;
        this.p2 = p2;
        this.createdAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNip() {
        return nip;
    }

    public void setNip(String nip) {
        this.nip = nip;
    }

    public String getP1() {
        return p1;
    }

    public void setP1(String p1) {
        this.p1 = p1;
    }

    public String getP2() {
        return p2;
    }

    public void setP2(String p2) {
        this.p2 = p2;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "InvoiceEntity{" +
                "id=" + id +
                ", nip='" + nip + '\'' +
                ", p1='" + p1 + '\'' +
                ", p2='" + p2 + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}

