package org.example.quanlycaphe.controller;

import org.example.quanlycaphe.request.DanhGiaRequest;
import org.example.quanlycaphe.request.DanhMucRequest;
import org.example.quanlycaphe.response.DanhGiaResponse;
import org.example.quanlycaphe.service.DanhGiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/danh-gia")
@CrossOrigin(origins = "*")
public class DanhGiaController {
    @Autowired
    private DanhGiaService service;
    @GetMapping("hien-thi")
    public List<DanhGiaResponse> getAll(){
        return service.getAll();
    }
    @GetMapping("detail")
    public DanhGiaResponse detail(@RequestParam Integer id){
        return service.findById(id);
    }
    @GetMapping("san-pham")
    public List<DanhGiaResponse> getDanhGiaId(@RequestParam Integer id){
        return service.getDanhSachSanPhamId(id);
    }
    @GetMapping("top5")
    public List<DanhGiaResponse> getDanhGiaTop5(){
        return service.getTop5DanhGiaMoiNhat();
    }
    @PostMapping("add")
    public void add(@RequestBody DanhGiaRequest req){
        service.them(req);
    }
    @DeleteMapping("xoa")
    public void xoa(@RequestParam Integer id){
        service.xoaDanhGia(id);
    }
    @GetMapping("trung-binh-sao")
    public Double tinhTBSao(@RequestParam Integer sanPhamId){
        return service.tinhTrungBinhSao(sanPhamId);
    }
}
