package org.example.quanlycaphe.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Combo")
public class Combo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "maCombo", unique = true, nullable = false)
    private String maCombo;

    @Column(name = "tenCombo", nullable = false)
    private String tenCombo;

    private String moTa;

    @Column(name = "giaCombo", nullable = false)
    private BigDecimal giaCombo;
   @Column(name = "tietKiem")
    private BigDecimal tietKiem;
    @Column(name = "hinhAnh")
    private String hinhAnh;
    @Column(name = "trangThai")
    private Boolean trangThai;
}
