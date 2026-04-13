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
@Table(name = "ChiTietTopping")
public class ChiTietTopping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "chiTietDonHangId")
    private ChiTietDonHang chiTietDonHang;

    @ManyToOne
    @JoinColumn(name = "toppingId")
    private Topping topping;
    @Column(name = "soLuong")
    private Integer soLuong;
    @Column(name = "giaTopping")
    private BigDecimal giaTopping;
    // Helper: tính thành tiền
    public BigDecimal tinhThanhTien() {
        return giaTopping.multiply(BigDecimal.valueOf(soLuong));
    }
}
