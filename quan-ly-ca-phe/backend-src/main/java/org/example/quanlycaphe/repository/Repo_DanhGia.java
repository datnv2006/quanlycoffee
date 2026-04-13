package org.example.quanlycaphe.repository;

import org.example.quanlycaphe.entity.DanhGia;
import org.example.quanlycaphe.response.DanhGiaResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Repo_DanhGia extends JpaRepository<DanhGia, Integer> {
    @Query("SELECT new org.example.quanlycaphe.response.DanhGiaResponse(d.id, d.sanPham.id, d.sanPham.tenSanPham, d.tenKhachHang, d.soSao, d.binhLuan, d.hinhAnh, d.ngayTao) FROM DanhGia d")
    List<DanhGiaResponse> findAllResponse();

    @Query("SELECT new org.example.quanlycaphe.response.DanhGiaResponse(d.id, d.sanPham.id, d.sanPham.tenSanPham, d.tenKhachHang, d.soSao, d.binhLuan, d.hinhAnh, d.ngayTao) FROM DanhGia d WHERE d.id = :id")
    DanhGiaResponse findResponseById(Integer id);

    @Query("SELECT new org.example.quanlycaphe.response.DanhGiaResponse(d.id, d.sanPham.id, d.sanPham.tenSanPham, d.tenKhachHang, d.soSao, d.binhLuan, d.hinhAnh, d.ngayTao) FROM DanhGia d WHERE d.sanPham.id = :sanPhamId")
    List<DanhGiaResponse> findResponseBySanPhamId(Integer sanPhamId);

    @Query("SELECT new org.example.quanlycaphe.response.DanhGiaResponse(d.id, d.sanPham.id, d.sanPham.tenSanPham, d.tenKhachHang, d.soSao, d.binhLuan, d.hinhAnh, d.ngayTao) FROM DanhGia d ORDER BY d.ngayTao DESC")
    List<DanhGiaResponse> findTop5ResponseByOrderByNgayTaoDesc();
}
