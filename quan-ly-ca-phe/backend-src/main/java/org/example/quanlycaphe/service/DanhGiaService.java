package org.example.quanlycaphe.service;

import org.example.quanlycaphe.entity.DanhGia;
import org.example.quanlycaphe.entity.KhachHang;
import org.example.quanlycaphe.entity.SanPham;
import org.example.quanlycaphe.repository.Repo_DanhGia;
import org.example.quanlycaphe.repository.Repo_KhachHang;
import org.example.quanlycaphe.repository.Repo_SanPham;
import org.example.quanlycaphe.request.DanhGiaRequest;
import org.example.quanlycaphe.response.DanhGiaResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DanhGiaService {
    @Autowired
    private Repo_DanhGia repoDanhGia;
    @Autowired
    private Repo_SanPham sanPhamRepository;

    @Autowired
    private Repo_KhachHang khachHangRepository;
    public List<DanhGiaResponse> getAll(){
        return repoDanhGia.findAllResponse();
    }
    public DanhGiaResponse findById(Integer id){
        return repoDanhGia.findResponseById(id);
    }
    public List<DanhGiaResponse> getDanhSachSanPhamId(Integer sanPhamId){
        return repoDanhGia.findResponseBySanPhamId(sanPhamId);
    }
   public List<DanhGiaResponse> getTop5DanhGiaMoiNhat(){
        return repoDanhGia.findTop5ResponseByOrderByNgayTaoDesc();
   }
   public void them(DanhGiaRequest req){
       if (req.getSanPhamId() == null) {
           throw new RuntimeException("sanPhamId không được để trống");
       }
       if (req.getSoSao() == null || req.getSoSao() < 1 || req.getSoSao() > 5) {
           throw new RuntimeException("số sao phải từ 1 đến 5");
       }

       // Lấy sản phẩm
       SanPham sanPham = sanPhamRepository.findById(req.getSanPhamId())
               .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm với id: " + req.getSanPhamId()));

       // Tạo đánh giá mới
       DanhGia danhGia = new DanhGia();
       danhGia.setSanPham(sanPham);
       danhGia.setSoSao(req.getSoSao());
       danhGia.setBinhLuan(req.getBinhLuan());
       danhGia.setHinhAnh(req.getHinhAnh());
       danhGia.setNgayTao(LocalDateTime.now());

       // Xử lý khách hàng
       if (req.getKhachHangId() != null) {
           KhachHang khachHang = khachHangRepository.findById(req.getKhachHangId())
                   .orElse(null);
           danhGia.setKhachHang(khachHang);
           if (khachHang != null) {
               danhGia.setTenKhachHang(khachHang.getHoTen());
           }
       } else if (req.getTenKhachHang() != null) {
           danhGia.setTenKhachHang(req.getTenKhachHang());
       } else {
           danhGia.setTenKhachHang("Khách hàng");
       }

       // Lưu vào database
       repoDanhGia.save(danhGia);
   }
    public void xoaDanhGia(Integer id) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }

        if (!repoDanhGia.existsById(id)) {
            throw new RuntimeException("Không tìm thấy đánh giá với id: " + id);
        }

        repoDanhGia.deleteById(id);
    }
    public Double tinhTrungBinhSao(Integer sanPhamId) {
        if (sanPhamId == null) {
            throw new RuntimeException("sanPhamId không được để trống");
        }

        List<DanhGiaResponse> danhGias = repoDanhGia.findResponseBySanPhamId(sanPhamId);

        if (danhGias.isEmpty()) {
            return 0.0;
        }

        double tongSao = danhGias.stream().mapToInt(DanhGiaResponse::getSoSao).sum();
        return tongSao / danhGias.size();
    }
}
