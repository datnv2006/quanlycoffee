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
@Table(name = "NguyenLieu")
public class NguyenLieu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "maNguyenLieu", unique = true, nullable = false)
    private String maNguyenLieu;

    @Column(name = "tenNguyenLieu", nullable = false)
    private String tenNguyenLieu;

    @Column(name = "donViTinh", nullable = false)
    private String donViTinh;
   @Column(name = "giaNhap")
    private BigDecimal giaNhap;

    @Column(name = "tonKhoToiThieu", nullable = false)
    private BigDecimal tonKhoToiThieu;

    @Column(name = "tonKhoToiDa")
    private BigDecimal tonKhoToiDa;
}
