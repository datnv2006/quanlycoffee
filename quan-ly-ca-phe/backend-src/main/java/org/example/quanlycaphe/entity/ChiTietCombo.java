package org.example.quanlycaphe.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ChiTietCombo")
public class ChiTietCombo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "comboId", nullable = false)
    private Combo combo;

    @ManyToOne
    @JoinColumn(name = "sanPhamId", nullable = false)
    private SanPham sanPham;
   @Column(name = "soLuong")
    private Integer soLuong;
}
