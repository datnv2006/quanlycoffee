package org.example.quanlycaphe.repository;

import org.example.quanlycaphe.entity.ThongTinCuaHang;
import org.example.quanlycaphe.response.ThongTinCuaHangResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ThongTInCuaHangRespository extends JpaRepository<ThongTinCuaHang, Integer> {
    @Query("SELECT new org.example.quanlycaphe.response.ThongTinCuaHangResponse(t.id, t.tenCuaHang, t.diaChi, t.soDienThoai, t.email, t.gioMoCua, t.gioDongCua, t.logo) FROM ThongTinCuaHang t")
    List<ThongTinCuaHangResponse> findAllResponse();

    @Query("SELECT new org.example.quanlycaphe.response.ThongTinCuaHangResponse(t.id, t.tenCuaHang, t.diaChi, t.soDienThoai, t.email, t.gioMoCua, t.gioDongCua, t.logo) FROM ThongTinCuaHang t WHERE t.id = :id")
    ThongTinCuaHangResponse findResponseById(Integer id);
}
