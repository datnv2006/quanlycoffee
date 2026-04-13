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
@Table(name = "Topping")
public class Topping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "tenTopping")
    private String tenTopping;

    @Column(name = "giaTopping")
    private BigDecimal giaTopping;
    @Column(name = "trangThai")
    private Boolean trangThai;
}
