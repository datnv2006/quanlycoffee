package org.example.quanlycaphe.repository;

import org.example.quanlycaphe.entity.DonHang;
import org.example.quanlycaphe.response.DonHangResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface Repo_DonHang extends JpaRepository<DonHang, Integer> {
    @Query("SELECT new org.example.quanlycaphe.response.DonHangResponse(d.id, d.maDonHang, d.tenKhachHang, d.soDienThoaiKhach, d.tongTien, d.tienGiam, d.thanhTien, d.diemTichDuoc, d.trangThai, d.phuongThucThanhToan, d.loaiDonHang, d.maVoucher, d.ghiChu, d.ngayTao, d.ngayHoanThanh) FROM DonHang d")
    List<DonHangResponse> findAllResponse();

    @Query("SELECT new org.example.quanlycaphe.response.DonHangResponse(d.id, d.maDonHang, d.tenKhachHang, d.soDienThoaiKhach, d.tongTien, d.tienGiam, d.thanhTien, d.diemTichDuoc, d.trangThai, d.phuongThucThanhToan, d.loaiDonHang, d.maVoucher, d.ghiChu, d.ngayTao, d.ngayHoanThanh) FROM DonHang d WHERE d.id = :id")
    DonHangResponse findResponseById(Integer id);

    @Query("SELECT new org.example.quanlycaphe.response.DonHangResponse(d.id, d.maDonHang, d.tenKhachHang, d.soDienThoaiKhach, d.tongTien, d.tienGiam, d.thanhTien, d.diemTichDuoc, d.trangThai, d.phuongThucThanhToan, d.loaiDonHang, d.maVoucher, d.ghiChu, d.ngayTao, d.ngayHoanThanh) FROM DonHang d WHERE d.maDonHang = :maDonHang")
    DonHangResponse findResponseByMaDonHang(String maDonHang);

    @Query("SELECT new org.example.quanlycaphe.response.DonHangResponse(d.id, d.maDonHang, d.tenKhachHang, d.soDienThoaiKhach, d.tongTien, d.tienGiam, d.thanhTien, d.diemTichDuoc, d.trangThai, d.phuongThucThanhToan, d.loaiDonHang, d.maVoucher, d.ghiChu, d.ngayTao, d.ngayHoanThanh) FROM DonHang d WHERE d.khachHang.id = :khachHangId")
    List<DonHangResponse> findResponseByKhachHangId(Integer khachHangId);

    @Query("SELECT new org.example.quanlycaphe.response.DonHangResponse(d.id, d.maDonHang, d.tenKhachHang, d.soDienThoaiKhach, d.tongTien, d.tienGiam, d.thanhTien, d.diemTichDuoc, d.trangThai, d.phuongThucThanhToan, d.loaiDonHang, d.maVoucher, d.ghiChu, d.ngayTao, d.ngayHoanThanh) FROM DonHang d WHERE d.trangThai = :trangThai")
    List<DonHangResponse> findResponseByTrangThai(String trangThai);

    @Query("SELECT new org.example.quanlycaphe.response.DonHangResponse(d.id, d.maDonHang, d.tenKhachHang, d.soDienThoaiKhach, d.tongTien, d.tienGiam, d.thanhTien, d.diemTichDuoc, d.trangThai, d.phuongThucThanhToan, d.loaiDonHang, d.maVoucher, d.ghiChu, d.ngayTao, d.ngayHoanThanh) FROM DonHang d WHERE d.ngayTao BETWEEN :start AND :end")
    List<DonHangResponse> findResponseByNgayTaoBetween(LocalDateTime start, LocalDateTime end);
}
