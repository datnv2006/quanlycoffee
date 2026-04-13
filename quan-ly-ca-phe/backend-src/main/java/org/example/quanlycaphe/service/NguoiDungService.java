package org.example.quanlycaphe.service;

import org.example.quanlycaphe.entity.NguoiDung;
import org.example.quanlycaphe.repository.Repo_NguoiDung;
import org.example.quanlycaphe.request.LoginRequest;
import org.example.quanlycaphe.request.NguoiDungRequest;
import org.example.quanlycaphe.response.LoginResponse;
import org.example.quanlycaphe.response.NguoiDungResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NguoiDungService {
    @Autowired
    private Repo_NguoiDung nguoiDungRepository;

    // Lấy tất cả người dùng
    public List<NguoiDungResponse> getAllNguoiDung() {
        return nguoiDungRepository.findAllResponse();
    }

    // Lấy người dùng theo id
    public NguoiDungResponse getNguoiDungById(Integer id) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }
        return nguoiDungRepository.findResponseById(id);
    }

    // Lấy người dùng theo tên đăng nhập
    public NguoiDungResponse getNguoiDungByTenDangNhap(String tenDangNhap) {
        if (tenDangNhap == null || tenDangNhap.trim().isEmpty()) {
            throw new RuntimeException("tên đăng nhập không được để trống");
        }
        return nguoiDungRepository.findResponseByTenDangNhap(tenDangNhap)
                .orElse(null);
    }

    // Lấy người dùng theo vai trò
    public List<NguoiDungResponse> getNguoiDungByVaiTro(String vaiTro) {
        if (vaiTro == null || vaiTro.trim().isEmpty()) {
            throw new RuntimeException("vai trò không được để trống");
        }
        return nguoiDungRepository.findResponseByVaiTro(vaiTro);
    }

    // Đăng nhập
    public LoginResponse login(LoginRequest request) {
        if (request.getTenDangNhap() == null || request.getMatKhau() == null) {
            throw new RuntimeException("tên đăng nhập và mật khẩu không được để trống");
        }

        NguoiDung nguoiDung = nguoiDungRepository.findByTenDangNhap(request.getTenDangNhap()).orElseThrow(()-> new RuntimeException("Sai tên đăng nhập hoặc mật khẩu"));
        if (!nguoiDung.getMatKhau().equals(request.getMatKhau())) {
            throw new RuntimeException("Sai tên đăng nhập hoặc mật khẩu");
        }

        if (!nguoiDung.getTrangThai()) {
            throw new RuntimeException("Tài khoản đã bị khóa");
        }

        LoginResponse response = new LoginResponse();
        response.setId(nguoiDung.getId());
        response.setTenDangNhap(nguoiDung.getTenDangNhap());
        response.setHoTen(nguoiDung.getHoTen());
        response.setEmail(nguoiDung.getEmail());
        response.setVaiTro(nguoiDung.getVaiTro());
        response.setToken("fake-jwt-token-" + System.currentTimeMillis());

        return response;
    }

    // Thêm người dùng mới

    public void themNguoiDung(NguoiDungRequest request) {
        // Kiểm tra tên đăng nhập đã tồn tại
        if (nguoiDungRepository.findResponseByTenDangNhap(request.getTenDangNhap()).isPresent()) {
            throw new RuntimeException("Tên đăng nhập đã tồn tại");
        }

        NguoiDung nguoiDung = new NguoiDung();
        nguoiDung.setTenDangNhap(request.getTenDangNhap());
        nguoiDung.setMatKhau(request.getMatKhau());
        nguoiDung.setHoTen(request.getHoTen());
        nguoiDung.setEmail(request.getEmail());
        nguoiDung.setSoDienThoai(request.getSoDienThoai());
        nguoiDung.setVaiTro(request.getVaiTro());
        nguoiDung.setTrangThai(true);
        nguoiDung.setNgayTao(LocalDateTime.now());

        nguoiDungRepository.save(nguoiDung);
    }

    // Cập nhật người dùng
    public void capNhatNguoiDung(Integer id, NguoiDungRequest request) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }

        NguoiDung nguoiDung = nguoiDungRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng với id: " + id));

        if (request.getHoTen() != null) {
            nguoiDung.setHoTen(request.getHoTen());
        }
        if (request.getEmail() != null) {
            nguoiDung.setEmail(request.getEmail());
        }
        if (request.getSoDienThoai() != null) {
            nguoiDung.setSoDienThoai(request.getSoDienThoai());
        }
        if (request.getVaiTro() != null) {
            nguoiDung.setVaiTro(request.getVaiTro());
        }
        if (request.getMatKhau() != null && !request.getMatKhau().isEmpty()) {
            nguoiDung.setMatKhau(request.getMatKhau());
        }

        nguoiDungRepository.save(nguoiDung);
    }

    // Khóa/mở khóa tài khoản

    public void khoaMoTaiKhoan(Integer id, Boolean trangThai) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }

        NguoiDung nguoiDung = nguoiDungRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng với id: " + id));

        nguoiDung.setTrangThai(trangThai);
        nguoiDungRepository.save(nguoiDung);
    }

    // Xóa người dùng

    public void xoaNguoiDung(Integer id) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }

        if (!nguoiDungRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy người dùng với id: " + id);
        }

        nguoiDungRepository.deleteById(id);
    }
}
