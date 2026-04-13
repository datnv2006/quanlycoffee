package org.example.quanlycaphe.controller;

import org.example.quanlycaphe.request.DanhMucRequest;
import org.example.quanlycaphe.response.DanhMucSanPhamResponse;
import org.example.quanlycaphe.service.DanhMucService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/danh-muc")
@CrossOrigin(origins = "*")
public class DanhMucController {
    @Autowired
    private DanhMucService service;
    @GetMapping("hien-thi")
    public List<DanhMucSanPhamResponse> getAll(){
        return service.getAllDanhMuc();
    }
    @GetMapping("detail")
    public DanhMucSanPhamResponse detail(@RequestParam Integer id){
        return service.findById(id);
    }
    @GetMapping("sap-xep")
    public List<DanhMucSanPhamResponse> sapXep(){
        return service.getAllDanhMucOrderByThuTu();
    }
    @PostMapping("add")
    public void them(@RequestBody DanhMucRequest req){
        service.them(req);
    }
    @PutMapping("update")
    public void update(@RequestParam Integer id, @RequestBody DanhMucRequest req){
        service.capNhatDanhMuc(id, req);
    }
    @DeleteMapping("xoa")
    public void xoa(@RequestParam Integer id){

    }
}
