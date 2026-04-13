package org.example.quanlycaphe.repository;

import org.example.quanlycaphe.entity.NguoiDung;
import org.example.quanlycaphe.response.NguoiDungResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface Repo_NguoiDung extends JpaRepository<NguoiDung, Integer> {
    @Query("SELECT new org.example.quanlycaphe.response.NguoiDungResponse(nd.id, nd.tenDangNhap, nd.hoTen, nd.email, nd.soDienThoai, nd.vaiTro, nd.trangThai, nd.ngayTao) FROM NguoiDung nd")
    List<NguoiDungResponse> findAllResponse();

    @Query("SELECT new org.example.quanlycaphe.response.NguoiDungResponse(nd.id, nd.tenDangNhap, nd.hoTen, nd.email, nd.soDienThoai, nd.vaiTro, nd.trangThai, nd.ngayTao) FROM NguoiDung nd WHERE nd.id = :id")
    NguoiDungResponse findResponseById(Integer id);

    @Query("SELECT new org.example.quanlycaphe.response.NguoiDungResponse(nd.id, nd.tenDangNhap, nd.hoTen, nd.email, nd.soDienThoai, nd.vaiTro, nd.trangThai, nd.ngayTao) FROM NguoiDung nd WHERE nd.tenDangNhap = :tenDangNhap")
    Optional<NguoiDungResponse> findResponseByTenDangNhap(String tenDangNhap);

    @Query("SELECT new org.example.quanlycaphe.response.NguoiDungResponse(nd.id, nd.tenDangNhap, nd.hoTen, nd.email, nd.soDienThoai, nd.vaiTro, nd.trangThai, nd.ngayTao) FROM NguoiDung nd WHERE nd.vaiTro = :vaiTro")
    List<NguoiDungResponse> findResponseByVaiTro(String vaiTro);

    Optional<NguoiDung> findByTenDangNhap(String tenDangNhap);
}
