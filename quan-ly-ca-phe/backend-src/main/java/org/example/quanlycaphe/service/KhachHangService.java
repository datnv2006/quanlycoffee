package org.example.quanlycaphe.service;

import org.example.quanlycaphe.entity.KhachHang;
import org.example.quanlycaphe.repository.Repo_KhachHang;
import org.example.quanlycaphe.request.KhachHangRequest;
import org.example.quanlycaphe.response.KhachHangResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class KhachHangService {
    @Autowired
    private Repo_KhachHang khachHangRepository;

    // Lấy tất cả khách hàng
    public List<KhachHangResponse> getAllKhachHang() {
        return khachHangRepository.findAllResponse();
    }

    // Lấy khách hàng theo id
    public KhachHangResponse getKhachHangById(Integer id) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }
        return khachHangRepository.findResponseById(id);
    }

    // Lấy khách hàng theo số điện thoại
    public KhachHangResponse getKhachHangBySoDienThoai(String soDienThoai) {
        if (soDienThoai == null || soDienThoai.trim().isEmpty()) {
            throw new RuntimeException("số điện thoại không được để trống");
        }
        return khachHangRepository.findResponseBySoDienThoai(soDienThoai)
                .orElse(null);
    }

    // Lấy top 10 khách hàng chi tiêu nhiều nhất
    public List<KhachHangResponse> getTop10KhachHangChiTieuCao() {
        return khachHangRepository.findTop10ResponseByOrderByTongChiTieuDesc();
    }

    // Đăng ký khách hàng mới

    public void dangKyKhachHang(KhachHangRequest request) {
        // Kiểm tra số điện thoại đã tồn tại
        if (khachHangRepository.findResponseBySoDienThoai(request.getSoDienThoai()).isPresent()) {
            throw new RuntimeException("Số điện thoại đã được đăng ký");
        }

        // Tạo mã khách hàng tự động
        String maKhachHang = "KH" + System.currentTimeMillis();

        KhachHang khachHang = new KhachHang();
        khachHang.setMaKhachHang(maKhachHang);
        khachHang.setSoDienThoai(request.getSoDienThoai());
        khachHang.setHoTen(request.getHoTen());
        khachHang.setEmail(request.getEmail());
        khachHang.setNgaySinh(request.getNgaySinh());
        khachHang.setTongChiTieu(java.math.BigDecimal.ZERO);
        khachHang.setTongDiemTichLuy(0);
        khachHang.setHangThanhVien("BRONZE");
        khachHang.setNgayDangKy(LocalDateTime.now());

        khachHangRepository.save(khachHang);
    }

    // Cập nhật thông tin khách hàng

    public void capNhatKhachHang(Integer id, KhachHangRequest request) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }

        KhachHang khachHang = khachHangRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khách hàng với id: " + id));

        if (request.getHoTen() != null) {
            khachHang.setHoTen(request.getHoTen());
        }
        if (request.getEmail() != null) {
            khachHang.setEmail(request.getEmail());
        }
        if (request.getNgaySinh() != null) {
            khachHang.setNgaySinh(request.getNgaySinh());
        }

        khachHangRepository.save(khachHang);
    }

    // Cộng điểm tích lũy cho khách hàng

    public void congDiemTichLuy(Integer khachHangId, Integer diem) {
        KhachHang khachHang = khachHangRepository.findById(khachHangId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khách hàng"));

        int diemMoi = khachHang.getTongDiemTichLuy() + diem;
        khachHang.setTongDiemTichLuy(diemMoi);

        // Cập nhật hạng thành viên dựa trên tổng chi tiêu
        java.math.BigDecimal tongChiTieu = khachHang.getTongChiTieu();
        if (tongChiTieu.compareTo(java.math.BigDecimal.valueOf(3000000)) >= 0) {
            khachHang.setHangThanhVien("GOLD");
        } else if (tongChiTieu.compareTo(java.math.BigDecimal.valueOf(1500000)) >= 0) {
            khachHang.setHangThanhVien("SILVER");
        } else {
            khachHang.setHangThanhVien("BRONZE");
        }

        khachHangRepository.save(khachHang);
    }

    // Xóa khách hàng

    public void xoaKhachHang(Integer id) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }

        if (!khachHangRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy khách hàng với id: " + id);
        }

        khachHangRepository.deleteById(id);
    }
}
