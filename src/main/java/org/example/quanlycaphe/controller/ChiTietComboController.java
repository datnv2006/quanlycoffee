package org.example.quanlycaphe.controller;

import org.example.quanlycaphe.response.ChiTietComboResponse;
import org.example.quanlycaphe.service.ChiTietComboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chi-tiet-combo")
@CrossOrigin(origins = "*")
public class ChiTietComboController {
    @Autowired
    private ChiTietComboService service;
    @GetMapping("hien-thi")
    public List<ChiTietComboResponse> getAll(){
        return service.getAll();
    }
    @GetMapping("comboId")
    public List<ChiTietComboResponse> detail(@RequestParam Integer comboId){
        return service.getByComboId(comboId);
    }
}
