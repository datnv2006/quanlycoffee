package org.example.quanlycaphe.repository;

import org.example.quanlycaphe.entity.ChiTietTopping;
import org.example.quanlycaphe.response.ToppingTrongDonResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Repo_ChiTietTopping extends JpaRepository<ChiTietTopping, Integer> {
    @Query("SELECT new org.example.quanlycaphe.response.ToppingTrongDonResponse(ct.id, ct.topping.tenTopping, ct.soLuong, ct.giaTopping, (ct.soLuong * ct.giaTopping)) FROM ChiTietTopping ct")
    List<ToppingTrongDonResponse> findAllResponse();

    @Query("SELECT new org.example.quanlycaphe.response.ToppingTrongDonResponse(ct.id, ct.topping.tenTopping, ct.soLuong, ct.giaTopping, (ct.soLuong * ct.giaTopping)) FROM ChiTietTopping ct WHERE ct.chiTietDonHang.id = :chiTietDonHangId")
    List<ToppingTrongDonResponse> findResponseByChiTietDonHangId(Integer chiTietDonHangId);

}
