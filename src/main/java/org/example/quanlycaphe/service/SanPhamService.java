package org.example.quanlycaphe.service;

import org.example.quanlycaphe.entity.DanhMucSanPham;
import org.example.quanlycaphe.entity.SanPham;
import org.example.quanlycaphe.repository.*;
import org.example.quanlycaphe.request.SanPhamRequest;
import org.example.quanlycaphe.response.SanPhamResponse;
import org.example.quanlycaphe.response.SizeSanPhamResponse;
import org.example.quanlycaphe.response.ToppingResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class SanPhamService {
    @Autowired
    private Repo_SanPham sanPhamRepository;

    @Autowired
    private Repo_DanhMuc danhMucRepository;

    @Autowired
    private Repo_SizeSanPham sizeSanPhamRepository;

    @Autowired
    private Repo_Topping toppingRepository;

    // Lấy tất cả sản phẩm
    public List<SanPhamResponse> getAllSanPham() {
        return sanPhamRepository.findAllResponse();
    }

    // Lấy sản phẩm theo id
    public SanPhamResponse getSanPhamById(Integer id) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }
        return sanPhamRepository.findResponseById(id);
    }

    // Lấy sản phẩm theo mã sản phẩm
    public SanPhamResponse getSanPhamByMaSanPham(String maSanPham) {
        if (maSanPham == null || maSanPham.trim().isEmpty()) {
            throw new RuntimeException("mã sản phẩm không được để trống");
        }
        return sanPhamRepository.findResponseByMaSanPham(maSanPham);
    }

    // Lấy sản phẩm theo tên (chứa từ khóa)
    public List<SanPhamResponse> getSanPhamByTenSanPhamContaining(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            throw new RuntimeException("từ khóa không được để trống");
        }
        return sanPhamRepository.findResponseByTenSanPhamContaining(keyword);
    }

    // Lấy sản phẩm theo danh mục
    public List<SanPhamResponse> getSanPhamByDanhMucId(Integer danhMucId) {
        if (danhMucId == null) {
            throw new RuntimeException("danh mục id không được để trống");
        }
        return sanPhamRepository.findResponseByDanhMucId(danhMucId);
    }

    // Lấy sản phẩm đang bán
    public List<SanPhamResponse> getSanPhamDangBan() {
        return sanPhamRepository.findResponseByTrangThaiTrue();
    }

    // Lấy sản phẩm theo khoảng giá
    public List<SanPhamResponse> getSanPhamByGiaGocBetween(BigDecimal min, BigDecimal max) {
        if (min == null || max == null) {
            throw new RuntimeException("giá min và max không được để trống");
        }
        if (min.compareTo(max) > 0) {
            throw new RuntimeException("giá min không được lớn hơn giá max");
        }
        return sanPhamRepository.findResponseByGiaGocBetween(min, max);
    }

    // Lấy size của sản phẩm (gọi riêng)
    public List<SizeSanPhamResponse> getSizeBySanPhamId(Integer sanPhamId) {
        if (sanPhamId == null) {
            throw new RuntimeException("sanPhamId không được để trống");
        }
        return sizeSanPhamRepository.findResponseBySanPhamId(sanPhamId);
    }

    // Lấy tất cả topping gợi ý
    public List<ToppingResponse> getAllToppingGoiY() {
        return toppingRepository.findResponseByTrangThaiTrue();
    }

    // Thêm sản phẩm mới
    public void themSanPham(SanPhamRequest request) {
        if (request.getMaSanPham() == null || request.getMaSanPham().trim().isEmpty()) {
            throw new RuntimeException("mã sản phẩm không được để trống");
        }
        if (request.getTenSanPham() == null || request.getTenSanPham().trim().isEmpty()) {
            throw new RuntimeException("tên sản phẩm không được để trống");
        }
        if (request.getGiaGoc() == null || request.getGiaGoc().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("giá sản phẩm phải lớn hơn 0");
        }

        // Kiểm tra mã sản phẩm đã tồn tại
        if (sanPhamRepository.findResponseByMaSanPham(request.getMaSanPham()) != null) {
            throw new RuntimeException("Mã sản phẩm đã tồn tại");
        }

        SanPham sanPham = new SanPham();
        sanPham.setMaSanPham(request.getMaSanPham());
        sanPham.setTenSanPham(request.getTenSanPham());
        sanPham.setMoTa(request.getMoTa());
        sanPham.setGiaGoc(request.getGiaGoc());
        sanPham.setHinhAnh(request.getHinhAnh());
        sanPham.setThoiGianPhaChe(request.getThoiGianPhaChe() != null ? request.getThoiGianPhaChe() : 5);
        sanPham.setTrangThai(request.getTrangThai() != null ? request.getTrangThai() : true);

        // Gán danh mục
        if (request.getDanhMucId() != null) {
            DanhMucSanPham danhMuc = danhMucRepository.findById(request.getDanhMucId())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục với id: " + request.getDanhMucId()));
            sanPham.setDanhMuc(danhMuc);
        }

        sanPhamRepository.save(sanPham);
    }

    // Cập nhật sản phẩm

    public void capNhatSanPham(Integer id, SanPhamRequest request) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }

        SanPham sanPham = sanPhamRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm với id: " + id));

        if (request.getTenSanPham() != null && !request.getTenSanPham().trim().isEmpty()) {
            sanPham.setTenSanPham(request.getTenSanPham());
        }
        if (request.getMoTa() != null) {
            sanPham.setMoTa(request.getMoTa());
        }
        if (request.getGiaGoc() != null && request.getGiaGoc().compareTo(BigDecimal.ZERO) > 0) {
            sanPham.setGiaGoc(request.getGiaGoc());
        }
        if (request.getHinhAnh() != null) {
            sanPham.setHinhAnh(request.getHinhAnh());
        }
        if (request.getThoiGianPhaChe() != null) {
            sanPham.setThoiGianPhaChe(request.getThoiGianPhaChe());
        }
        if (request.getTrangThai() != null) {
            sanPham.setTrangThai(request.getTrangThai());
        }
        if (request.getDanhMucId() != null) {
            DanhMucSanPham danhMuc = danhMucRepository.findById(request.getDanhMucId())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục với id: " + request.getDanhMucId()));
            sanPham.setDanhMuc(danhMuc);
        }

        sanPhamRepository.save(sanPham);
    }

    // Xóa sản phẩm
    public void xoaSanPham(Integer id) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }

        if (!sanPhamRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy sản phẩm với id: " + id);
        }

        sanPhamRepository.deleteById(id);
    }
}
