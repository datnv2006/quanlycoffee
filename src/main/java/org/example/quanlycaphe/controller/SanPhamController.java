package org.example.quanlycaphe.controller;

import org.example.quanlycaphe.request.SanPhamRequest;
import org.example.quanlycaphe.response.SanPhamResponse;
import org.example.quanlycaphe.response.SizeSanPhamResponse;
import org.example.quanlycaphe.response.ToppingResponse;
import org.example.quanlycaphe.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/san-pham")
@CrossOrigin(origins = "*")
public class SanPhamController {
    @Autowired
    private SanPhamService service;
    @GetMapping("hien-thi")
    public List<SanPhamResponse> getAll(){
        return service.getAllSanPham();
    }
    @GetMapping("detail")
    public SanPhamResponse getById(@RequestParam Integer id){
        return service.getSanPhamById(id);
    }
    @GetMapping("ma")
    public SanPhamResponse getByMa(@RequestParam String ma){
        return service.getSanPhamByMaSanPham(ma);
    }
    @GetMapping("danh-muc")
    public List<SanPhamResponse> getByDanhMuc(@RequestParam Integer danhMucId){
        return service.getSanPhamByDanhMucId(danhMucId);
    }
    @GetMapping("dang-ban")
    public List<SanPhamResponse> getDangBan(){
        return service.getSanPhamDangBan();
    }
    @GetMapping("gia")
    public List<SanPhamResponse> getByGia(@RequestParam BigDecimal min,
                                          @RequestParam BigDecimal max){
        return service.getSanPhamByGiaGocBetween(min, max);
    }
    @GetMapping("size")
    public List<SizeSanPhamResponse> getSize(@RequestParam Integer id){
        return service.getSizeBySanPhamId(id);
    }
    @GetMapping("topping-goi-y")
    public List<ToppingResponse> getToppingGoiY(){
        return service.getAllToppingGoiY();
    }
    @PostMapping("add")
    public void them(@RequestBody SanPhamRequest req){
        service.themSanPham(req);
    }
    @PutMapping("update")
    public void update(@RequestParam Integer id, @RequestBody SanPhamRequest req){
        service.capNhatSanPham(id, req);
    }
    @DeleteMapping("delete")
    public void xoa(@RequestParam Integer id){
        service.xoaSanPham(id);
    }
}
