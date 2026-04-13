package org.example.quanlycaphe.repository;

import org.example.quanlycaphe.entity.ChiTietDonHang;
import org.example.quanlycaphe.response.ChiTietDonHangResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Repo_ChiTietDonHang extends JpaRepository<ChiTietDonHang, Integer> {
    @Query("SELECT new org.example.quanlycaphe.response.ChiTietDonHangResponse(ct.id, ct.sanPham.id, ct.sanPham.tenSanPham, ct.sizeSanPham.size, ct.sizeSanPham.tenSize, ct.soLuong, ct.giaBan, (ct.soLuong * ct.giaBan), ct.ghiChu) FROM ChiTietDonHang ct")
    List<ChiTietDonHangResponse> findAllResponse();

    @Query("SELECT new org.example.quanlycaphe.response.ChiTietDonHangResponse(ct.id, ct.sanPham.id, ct.sanPham.tenSanPham, ct.sizeSanPham.size, ct.sizeSanPham.tenSize, ct.soLuong, ct.giaBan, (ct.soLuong * ct.giaBan), ct.ghiChu) FROM ChiTietDonHang ct WHERE ct.donHang.id = :donHangId")
    List<ChiTietDonHangResponse> findResponseByDonHangId(Integer donHangId);
}
