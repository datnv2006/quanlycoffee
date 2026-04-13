package org.example.quanlycaphe.controller;

import org.example.quanlycaphe.request.KhachHangRequest;
import org.example.quanlycaphe.response.KhachHangResponse;
import org.example.quanlycaphe.service.KhachHangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/khach-hang")

@CrossOrigin(origins = "*")
public class KhachHangController {
    @Autowired
    private KhachHangService service;
    @GetMapping("hien-thi")
    public List<KhachHangResponse> getAll(){
        return service.getAllKhachHang();
    }
    @GetMapping("detail")
    public KhachHangResponse detail(@RequestParam Integer id){
        return service.getKhachHangById(id);
    }
    @GetMapping("sdt")
    public KhachHangResponse getKhachHangSdt(@RequestParam String sdt){
        return service.getKhachHangBySoDienThoai(sdt);
    }
    @GetMapping("top10")
    public List<KhachHangResponse> get10Khachhang(){
        return service.getTop10KhachHangChiTieuCao();
    }
    @PostMapping("dang-ky-moi")
    public void dangKyKhachHang(@RequestBody KhachHangRequest req){
        service.dangKyKhachHang(req);
    }
    @PutMapping("update")
    public void capNhat(@RequestParam Integer id, @RequestBody KhachHangRequest req){
        service.capNhatKhachHang(id, req);
    }
    @PostMapping("cong-diem")
    public void congDiem(@RequestParam Integer id, @RequestParam Integer diem){
        service.congDiemTichLuy(id, diem);
    }
    @DeleteMapping("xoa")
    public void xoa(@RequestParam Integer id){
        service.xoaKhachHang(id);
    }
}
