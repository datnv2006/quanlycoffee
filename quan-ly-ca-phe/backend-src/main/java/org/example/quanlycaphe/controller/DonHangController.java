package org.example.quanlycaphe.controller;

import org.example.quanlycaphe.response.DonHangResponse;
import org.example.quanlycaphe.service.DonHangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/don-hang")
@CrossOrigin(origins = "*")
public class DonHangController {
    @Autowired
    private DonHangService service;
    @GetMapping("hien-thi")
    public List<DonHangResponse> getAll(){
        return service.getAll();
    }
    @GetMapping("detail")
    public DonHangResponse detail(@RequestParam Integer id){
        return service.findById(id);
    }
    @GetMapping("ma")
    public DonHangResponse getMaDonHang(@RequestParam String ma){
        return service.findByMa(ma);
    }
    @GetMapping("trang-thai")
    public List<DonHangResponse> getDonHangByTrangThai(@RequestParam String trangThai){
        return service.getDonHangByTrangThai(trangThai);
    }
}
