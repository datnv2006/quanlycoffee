package org.example.quanlycaphe.repository;

import org.example.quanlycaphe.entity.ChiTietCombo;
import org.example.quanlycaphe.response.ChiTietComboResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Repo_ChiTietCombo extends JpaRepository<ChiTietCombo,Integer> {
    @Query("SELECT new org.example.quanlycaphe.response.ChiTietComboResponse(ct.id, ct.sanPham.id, ct.sanPham.tenSanPham, ct.soLuong) FROM ChiTietCombo ct")
    List<ChiTietComboResponse> findAllResponse();

    @Query("SELECT new org.example.quanlycaphe.response.ChiTietComboResponse(ct.id, ct.sanPham.id, ct.sanPham.tenSanPham, ct.soLuong) FROM ChiTietCombo ct WHERE ct.combo.id = :comboId")
    List<ChiTietComboResponse> findResponseByComboId(Integer comboId);
}
