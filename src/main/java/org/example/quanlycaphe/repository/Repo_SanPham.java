package org.example.quanlycaphe.repository;

import org.example.quanlycaphe.entity.SanPham;
import org.example.quanlycaphe.response.SanPhamResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface Repo_SanPham extends JpaRepository<SanPham, Integer> {
    @Query("SELECT new org.example.quanlycaphe.response.SanPhamResponse(s.id, s.maSanPham, s.tenSanPham, s.moTa, s.giaGoc, s.danhMuc.tenDanhMuc, s.hinhAnh, s.thoiGianPhaChe, s.trangThai) FROM SanPham s")
    List<SanPhamResponse> findAllResponse();

    @Query("SELECT new org.example.quanlycaphe.response.SanPhamResponse(s.id, s.maSanPham, s.tenSanPham, s.moTa, s.giaGoc, s.danhMuc.tenDanhMuc, s.hinhAnh, s.thoiGianPhaChe, s.trangThai) FROM SanPham s WHERE s.id = :id")
    SanPhamResponse findResponseById(Integer id);

    @Query("SELECT new org.example.quanlycaphe.response.SanPhamResponse(s.id, s.maSanPham, s.tenSanPham, s.moTa, s.giaGoc, s.danhMuc.tenDanhMuc, s.hinhAnh, s.thoiGianPhaChe, s.trangThai) FROM SanPham s WHERE s.maSanPham = :maSanPham")
    SanPhamResponse findResponseByMaSanPham(String maSanPham);

    @Query("SELECT new org.example.quanlycaphe.response.SanPhamResponse(s.id, s.maSanPham, s.tenSanPham, s.moTa, s.giaGoc, s.danhMuc.tenDanhMuc, s.hinhAnh, s.thoiGianPhaChe, s.trangThai) FROM SanPham s WHERE s.tenSanPham LIKE %:keyword%")
    List<SanPhamResponse> findResponseByTenSanPhamContaining(@Param("keyword") String keyword);

    @Query("SELECT new org.example.quanlycaphe.response.SanPhamResponse(s.id, s.maSanPham, s.tenSanPham, s.moTa, s.giaGoc, s.danhMuc.tenDanhMuc, s.hinhAnh, s.thoiGianPhaChe, s.trangThai) FROM SanPham s WHERE s.danhMuc.id = :danhMucId")
    List<SanPhamResponse> findResponseByDanhMucId(Integer danhMucId);

    @Query("SELECT new org.example.quanlycaphe.response.SanPhamResponse(s.id, s.maSanPham, s.tenSanPham, s.moTa, s.giaGoc, s.danhMuc.tenDanhMuc, s.hinhAnh, s.thoiGianPhaChe, s.trangThai) FROM SanPham s WHERE s.trangThai = true")
    List<SanPhamResponse> findResponseByTrangThaiTrue();

    @Query("SELECT new org.example.quanlycaphe.response.SanPhamResponse(s.id, s.maSanPham, s.tenSanPham, s.moTa, s.giaGoc, s.danhMuc.tenDanhMuc, s.hinhAnh, s.thoiGianPhaChe, s.trangThai) FROM SanPham s WHERE s.giaGoc BETWEEN :min AND :max")
    List<SanPhamResponse> findResponseByGiaGocBetween(@Param("min") BigDecimal min, @Param("max") BigDecimal max);
}
