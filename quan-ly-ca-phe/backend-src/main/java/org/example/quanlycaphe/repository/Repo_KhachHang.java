package org.example.quanlycaphe.repository;

import org.example.quanlycaphe.entity.KhachHang;
import org.example.quanlycaphe.response.KhachHangResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface Repo_KhachHang extends JpaRepository<KhachHang, Integer> {
    @Query("SELECT new org.example.quanlycaphe.response.KhachHangResponse(k.id, k.maKhachHang, k.soDienThoai, k.hoTen, k.email, k.ngaySinh, k.tongChiTieu, k.tongDiemTichLuy, k.hangThanhVien, k.ngayDangKy) FROM KhachHang k")
    List<KhachHangResponse> findAllResponse();

    @Query("SELECT new org.example.quanlycaphe.response.KhachHangResponse(k.id, k.maKhachHang, k.soDienThoai, k.hoTen, k.email, k.ngaySinh, k.tongChiTieu, k.tongDiemTichLuy, k.hangThanhVien, k.ngayDangKy) FROM KhachHang k WHERE k.id = :id")
    KhachHangResponse findResponseById(Integer id);

    @Query("SELECT new org.example.quanlycaphe.response.KhachHangResponse(k.id, k.maKhachHang, k.soDienThoai, k.hoTen, k.email, k.ngaySinh, k.tongChiTieu, k.tongDiemTichLuy, k.hangThanhVien, k.ngayDangKy) FROM KhachHang k WHERE k.soDienThoai = :soDienThoai")
    Optional<KhachHangResponse> findResponseBySoDienThoai(String soDienThoai);

    @Query("SELECT new org.example.quanlycaphe.response.KhachHangResponse(k.id, k.maKhachHang, k.soDienThoai, k.hoTen, k.email, k.ngaySinh, k.tongChiTieu, k.tongDiemTichLuy, k.hangThanhVien, k.ngayDangKy) FROM KhachHang k ORDER BY k.tongChiTieu DESC")
    List<KhachHangResponse> findTop10ResponseByOrderByTongChiTieuDesc();
}
