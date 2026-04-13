package org.example.quanlycaphe.service;

import org.example.quanlycaphe.entity.SanPham;
import org.example.quanlycaphe.entity.SizeSanPham;
import org.example.quanlycaphe.repository.Repo_SanPham;
import org.example.quanlycaphe.repository.Repo_SizeSanPham;
import org.example.quanlycaphe.request.SizeSanPhamRequest;
import org.example.quanlycaphe.response.SizeSanPhamResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SizeSanPhamService {
    @Autowired
    private Repo_SizeSanPham sizeSanPhamRepository;

    @Autowired
    private Repo_SanPham sanPhamRepository;

    // Lấy tất cả size
    public List<SizeSanPhamResponse> getAllSize() {
        return sizeSanPhamRepository.findAllResponse();
    }

    // Lấy size theo id
    public SizeSanPhamResponse getSizeById(Integer id) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }
        return sizeSanPhamRepository.findResponseById(id);
    }

    // Lấy size theo sản phẩm
    public List<SizeSanPhamResponse> getSizeBySanPhamId(Integer sanPhamId) {
        if (sanPhamId == null) {
            throw new RuntimeException("sanPhamId không được để trống");
        }
        return sizeSanPhamRepository.findResponseBySanPhamId(sanPhamId);
    }

    // Thêm size mới

    public void themSize(SizeSanPhamRequest request) {
        if (request.getSanPhamId() == null) {
            throw new RuntimeException("sanPhamId không được để trống");
        }
        if (request.getSize() == null || request.getSize().trim().isEmpty()) {
            throw new RuntimeException("size không được để trống");
        }
        if (request.getGiaTriGia() == null) {
            throw new RuntimeException("giá trị giá không được để trống");
        }

        SanPham sanPham = sanPhamRepository.findById(request.getSanPhamId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm với id: " + request.getSanPhamId()));

        SizeSanPham size = new SizeSanPham();
        size.setSanPham(sanPham);
        size.setSize(request.getSize());
        size.setTenSize(request.getTenSize());
        size.setGiaTriGia(request.getGiaTriGia());

        sizeSanPhamRepository.save(size);
    }

    // Xóa size

    public void xoaSize(Integer id) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }
        if (!sizeSanPhamRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy size với id: " + id);
        }
        sizeSanPhamRepository.deleteById(id);
    }
}
