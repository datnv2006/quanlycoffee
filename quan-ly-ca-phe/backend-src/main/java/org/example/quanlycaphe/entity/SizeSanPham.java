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
@Table(name = "SizeSanPham")
public class SizeSanPham {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "sanPhamId", nullable = false)
    private SanPham sanPham;

    @Column(name = "size")
    private String size;  // 'S', 'M', 'L', 'XL'

    @Column(name = "tenSize", nullable = false)
    private String tenSize;  // 'Nhỏ', 'Vừa', 'Lớn'

    @Column(name = "giaTriGia", nullable = false)
    private BigDecimal giaTriGia;

}
