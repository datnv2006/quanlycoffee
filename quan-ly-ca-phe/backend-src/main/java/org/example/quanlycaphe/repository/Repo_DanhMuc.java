package org.example.quanlycaphe.repository;

import org.example.quanlycaphe.entity.DanhMucSanPham;
import org.example.quanlycaphe.response.DanhMucSanPhamResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Repo_DanhMuc extends JpaRepository<DanhMucSanPham, Integer> {
    @Query("SELECT new org.example.quanlycaphe.response.DanhMucSanPhamResponse(d.id, d.tenDanhMuc, d.moTa, d.thuTuHienThi) FROM DanhMucSanPham d")
    List<DanhMucSanPhamResponse> findAllResponse();

    @Query("SELECT new org.example.quanlycaphe.response.DanhMucSanPhamResponse(d.id, d.tenDanhMuc, d.moTa, d.thuTuHienThi) FROM DanhMucSanPham d WHERE d.id = :id")
    DanhMucSanPhamResponse findResponseById(Integer id);

    @Query("SELECT new org.example.quanlycaphe.response.DanhMucSanPhamResponse(d.id, d.tenDanhMuc, d.moTa, d.thuTuHienThi) FROM DanhMucSanPham d ORDER BY d.thuTuHienThi ASC")
    List<DanhMucSanPhamResponse> findAllOrderByThuTuHienThi();
}
