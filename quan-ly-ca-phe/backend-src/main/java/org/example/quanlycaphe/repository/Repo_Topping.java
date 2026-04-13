package org.example.quanlycaphe.repository;

import org.example.quanlycaphe.entity.Topping;
import org.example.quanlycaphe.response.ToppingResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Repo_Topping extends JpaRepository<Topping, Integer> {
    @Query("SELECT new org.example.quanlycaphe.response.ToppingResponse(t.id, t.tenTopping, t.giaTopping, t.trangThai) FROM Topping t")
    List<ToppingResponse> findAllResponse();

    @Query("SELECT new org.example.quanlycaphe.response.ToppingResponse(t.id, t.tenTopping, t.giaTopping, t.trangThai) FROM Topping t WHERE t.id = :id")
    ToppingResponse findResponseById(Integer id);

    @Query("SELECT new org.example.quanlycaphe.response.ToppingResponse(t.id, t.tenTopping, t.giaTopping, t.trangThai) FROM Topping t WHERE t.trangThai = true")
    List<ToppingResponse> findResponseByTrangThaiTrue();

    @Query("SELECT new org.example.quanlycaphe.response.ToppingResponse(t.id, t.tenTopping, t.giaTopping, t.trangThai) FROM Topping t WHERE t.tenTopping LIKE %:keyword%")
    List<ToppingResponse> findResponseByTenToppingContaining(String keyword);
}
