package org.example.quanlycaphe.repository;

import org.example.quanlycaphe.entity.Combo;
import org.example.quanlycaphe.response.ComboResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Repo_ComBo extends JpaRepository<Combo, Integer> {
    @Query("SELECT new org.example.quanlycaphe.response.ComboResponse(c.id, c.maCombo, c.tenCombo, c.moTa, c.giaCombo, c.tietKiem, c.hinhAnh, c.trangThai) FROM Combo c")
    List<ComboResponse> findAllResponse();

    @Query("SELECT new org.example.quanlycaphe.response.ComboResponse(c.id, c.maCombo, c.tenCombo, c.moTa, c.giaCombo, c.tietKiem, c.hinhAnh, c.trangThai) FROM Combo c WHERE c.id = :id")
    ComboResponse findResponseById(Integer id);

    @Query("SELECT new org.example.quanlycaphe.response.ComboResponse(c.id, c.maCombo, c.tenCombo, c.moTa, c.giaCombo, c.tietKiem, c.hinhAnh, c.trangThai) FROM Combo c WHERE c.maCombo = :maCombo")
    ComboResponse findResponseByMaCombo(String maCombo);

    @Query("SELECT new org.example.quanlycaphe.response.ComboResponse(c.id, c.maCombo, c.tenCombo, c.moTa, c.giaCombo, c.tietKiem, c.hinhAnh, c.trangThai) FROM Combo c WHERE c.trangThai = true")
    List<ComboResponse> findResponseByTrangThaiTrue();
}
