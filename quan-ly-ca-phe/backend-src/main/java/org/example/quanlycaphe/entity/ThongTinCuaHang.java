package org.example.quanlycaphe.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ThongTinCuaHang")
public class ThongTinCuaHang {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "tenCuaHang")
    private String tenCuaHang;

    @Column(name = "diaChi")
    private String diaChi;

    @Column(name = "soDienThoai")
    private String soDienThoai;

    private String email;

    @Column(name = "gioMoCua")
    private LocalTime gioMoCua;

    @Column(name = "gioDongCua")
    private LocalTime gioDongCua;
    @Column(name = "logo")
    private String logo;
}
