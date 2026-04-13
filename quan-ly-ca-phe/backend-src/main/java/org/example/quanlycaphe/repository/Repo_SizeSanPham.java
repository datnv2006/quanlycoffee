package org.example.quanlycaphe.repository;

import org.example.quanlycaphe.entity.SizeSanPham;
import org.example.quanlycaphe.response.SizeSanPhamResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Repo_SizeSanPham extends JpaRepository<SizeSanPham, Integer> {
    @Query("SELECT new org.example.quanlycaphe.response.SizeSanPhamResponse(" +
            "ss.id, ss.size, ss.tenSize, ss.giaTriGia, " +
            "(COALESCE(ss.sanPham.giaGoc, 0) + COALESCE(ss.giaTriGia, 0))) " +
            "FROM SizeSanPham ss WHERE ss.sanPham.id = :sanPhamId")
    List<SizeSanPhamResponse> findResponseBySanPhamId(@Param("sanPhamId") Integer sanPhamId);

    // Lấy tất cả size
    @Query("SELECT new org.example.quanlycaphe.response.SizeSanPhamResponse(" +
            "ss.id, ss.size, ss.tenSize, ss.giaTriGia, " +
            "(ss.sanPham.giaGoc + ss.giaTriGia)) " +
            "FROM SizeSanPham ss")
    List<SizeSanPhamResponse> findAllResponse();

    // Lấy size theo id
    @Query("SELECT new org.example.quanlycaphe.response.SizeSanPhamResponse(" +
            "ss.id, ss.size, ss.tenSize, ss.giaTriGia, " +
            "(ss.sanPham.giaGoc + ss.giaTriGia)) " +
            "FROM SizeSanPham ss WHERE ss.id = :id")
    SizeSanPhamResponse findResponseById(@Param("id") Integer id);
}
