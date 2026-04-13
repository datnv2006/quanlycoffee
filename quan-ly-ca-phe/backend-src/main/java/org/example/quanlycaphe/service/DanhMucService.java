package org.example.quanlycaphe.service;

import org.example.quanlycaphe.entity.DanhMucSanPham;
import org.example.quanlycaphe.repository.Repo_DanhMuc;
import org.example.quanlycaphe.request.DanhGiaRequest;
import org.example.quanlycaphe.request.DanhMucRequest;
import org.example.quanlycaphe.response.DanhGiaResponse;
import org.example.quanlycaphe.response.DanhMucSanPhamResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DanhMucService {
    @Autowired
    private Repo_DanhMuc repoDanhMuc;
    public List<DanhMucSanPhamResponse> getAllDanhMuc() {
        return repoDanhMuc.findAllResponse();
    }
    public DanhMucSanPhamResponse findById(Integer id){
        return repoDanhMuc.findResponseById(id);
    }
    public List<DanhMucSanPhamResponse> getAllDanhMucOrderByThuTu(){
        return repoDanhMuc.findAllOrderByThuTuHienThi();
    }
    public void them(DanhMucRequest req){
        if (req.getTenDanhMuc() == null || req.getTenDanhMuc().trim().isEmpty()) {
            throw new RuntimeException("tên danh mục không được để trống");
        }

        DanhMucSanPham danhMuc = new DanhMucSanPham();
        danhMuc.setTenDanhMuc(req.getTenDanhMuc());
        danhMuc.setMoTa(req.getMoTa());
        danhMuc.setThuTuHienThi(req.getThuTuHienThi() != null ? req.getThuTuHienThi() : 0);

        repoDanhMuc.save(danhMuc);
    }
    public void capNhatDanhMuc(Integer id, DanhMucRequest request) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }

        DanhMucSanPham danhMuc = repoDanhMuc.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục với id: " + id));

        if (request.getTenDanhMuc() != null && !request.getTenDanhMuc().trim().isEmpty()) {
            danhMuc.setTenDanhMuc(request.getTenDanhMuc());
        }
        if (request.getMoTa() != null) {
            danhMuc.setMoTa(request.getMoTa());
        }
        if (request.getThuTuHienThi() != null) {
            danhMuc.setThuTuHienThi(request.getThuTuHienThi());
        }

        repoDanhMuc.save(danhMuc);
    }
    public void xoaDanhMuc(Integer id) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }

        if (!repoDanhMuc.existsById(id)) {
            throw new RuntimeException("Không tìm thấy danh mục với id: " + id);
        }

        repoDanhMuc.deleteById(id);
    }
}
