package org.example.quanlycaphe.service;

import org.example.quanlycaphe.entity.Topping;
import org.example.quanlycaphe.repository.Repo_Topping;
import org.example.quanlycaphe.request.ToppingRequest;
import org.example.quanlycaphe.response.ToppingResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ToppingService {
    @Autowired
    private Repo_Topping toppingRepository;

    // Lấy tất cả topping
    public List<ToppingResponse> getAllTopping() {
        return toppingRepository.findAllResponse();
    }

    // Lấy topping theo id
    public ToppingResponse getToppingById(Integer id) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }
        return toppingRepository.findResponseById(id);
    }

    // Lấy topping đang hoạt động (gợi ý)
    public List<ToppingResponse> getToppingGoiY() {
        return toppingRepository.findResponseByTrangThaiTrue();
    }

    // Tìm topping theo tên
    public List<ToppingResponse> timToppingTheoTen(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            throw new RuntimeException("từ khóa không được để trống");
        }
        return toppingRepository.findResponseByTenToppingContaining(keyword);
    }

    // Thêm topping mới

    public void themTopping(ToppingRequest request) {
        if (request.getTenTopping() == null || request.getTenTopping().trim().isEmpty()) {
            throw new RuntimeException("tên topping không được để trống");
        }
        if (request.getGiaTopping() == null || request.getGiaTopping().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("giá topping phải lớn hơn 0");
        }

        Topping topping = new Topping();
        topping.setTenTopping(request.getTenTopping());
        topping.setGiaTopping(request.getGiaTopping());
        topping.setTrangThai(request.getTrangThai() != null ? request.getTrangThai() : true);

        toppingRepository.save(topping);
    }

    // Cập nhật topping

    public void capNhatTopping(Integer id, ToppingRequest request) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }

        Topping topping = toppingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy topping với id: " + id));

        if (request.getTenTopping() != null && !request.getTenTopping().trim().isEmpty()) {
            topping.setTenTopping(request.getTenTopping());
        }
        if (request.getGiaTopping() != null && request.getGiaTopping().compareTo(java.math.BigDecimal.ZERO) > 0) {
            topping.setGiaTopping(request.getGiaTopping());
        }
        if (request.getTrangThai() != null) {
            topping.setTrangThai(request.getTrangThai());
        }

        toppingRepository.save(topping);
    }

    // Xóa topping

    public void xoaTopping(Integer id) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }
        if (!toppingRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy topping với id: " + id);
        }
        toppingRepository.deleteById(id);
    }
}
