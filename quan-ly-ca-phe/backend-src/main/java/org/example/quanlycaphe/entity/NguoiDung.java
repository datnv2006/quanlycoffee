package org.example.quanlycaphe.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "NguoiDung")
public class NguoiDung {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "tenDangNhap")
    private String tenDangNhap;

    @Column(name = "matKhau")
    private String matKhau;

    @Column(name = "hoTen")
    private String hoTen;

    @Column(name = "email")
    private String email;
    @Column(name = "soDienThoai")
    private String soDienThoai;

    @Column(name = "vaiTro")
    private String vaiTro;  // QUAN_TRI, QUAN_LY, PHA_CHE, THU_NGAN
    @Column(name = "trangThai")
    private Boolean trangThai;
    @Column(name = "ngayTao")
    private LocalDateTime ngayTao;
}
