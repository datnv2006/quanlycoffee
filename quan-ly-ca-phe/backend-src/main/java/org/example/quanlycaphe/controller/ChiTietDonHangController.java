package org.example.quanlycaphe.controller;

import org.example.quanlycaphe.response.ChiTietDonHangResponse;
import org.example.quanlycaphe.service.ChiTietDonHangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chi-tiet-don-hang")
@CrossOrigin(origins = "*")
public class ChiTietDonHangController {
    @Autowired
    private ChiTietDonHangService service;
    @GetMapping("hien-thi")
    public List<ChiTietDonHangResponse> getAll(){
        return service.getAll();
    }

}
