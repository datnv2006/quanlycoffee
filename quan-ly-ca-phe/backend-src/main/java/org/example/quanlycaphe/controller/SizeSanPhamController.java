package org.example.quanlycaphe.controller;

import org.example.quanlycaphe.request.SizeSanPhamRequest;
import org.example.quanlycaphe.response.SizeSanPhamResponse;
import org.example.quanlycaphe.service.SizeSanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/size-san-pham")
public class SizeSanPhamController {
    @Autowired
    private SizeSanPhamService service;
    @GetMapping("hien-thi")
    public List<SizeSanPhamResponse> getAll(){
        return service.getAllSize();
    }
    @GetMapping("detail")
    public SizeSanPhamResponse getSizeById(@RequestParam Integer id){
        return service.getSizeById(id);
    }
    @GetMapping("san-pham")
    public List<SizeSanPhamResponse> getSizeSanPhamId(@RequestParam Integer sanPhamId){
        return service.getSizeBySanPhamId(sanPhamId);
    }
    @PostMapping("add")
    public void them(@RequestBody SizeSanPhamRequest req){
        service.themSize(req);
    }
    @DeleteMapping("xoa")
    public void xoa(@RequestParam Integer id){
        service.xoaSize(id);
    }
}
