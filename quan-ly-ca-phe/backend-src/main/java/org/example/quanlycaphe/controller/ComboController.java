package org.example.quanlycaphe.controller;

import org.example.quanlycaphe.response.ComboResponse;
import org.example.quanlycaphe.service.ComboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/combo")
@CrossOrigin(origins = "*")
public class ComboController {
    @Autowired
    private ComboService service;
    @GetMapping("hien-thi")
    public List<ComboResponse> getAll(){
        return service.getAll();
    }
    @GetMapping("detail")
    public ComboResponse detail(@RequestParam Integer id){
        return service.findById(id);
    }
    @GetMapping("ma")
    public ComboResponse findMa(@RequestParam String ma){
        return service.findByMa(ma);
    }
    @GetMapping("dang-hoat-dong")
    public List<ComboResponse> getComboDangHoatDong(){
        return service.getComboTrangThaiTrue();
    }
}
