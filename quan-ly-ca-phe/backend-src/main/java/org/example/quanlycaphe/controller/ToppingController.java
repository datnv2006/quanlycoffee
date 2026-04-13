package org.example.quanlycaphe.controller;

import jakarta.persistence.Id;
import org.example.quanlycaphe.request.ToppingRequest;
import org.example.quanlycaphe.response.ToppingResponse;
import org.example.quanlycaphe.service.ToppingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/topping")
@CrossOrigin(origins = "*")
public class ToppingController {
    @Autowired
    private ToppingService service;
    @GetMapping("hien-thi")
    public List<ToppingResponse> getAll(){
        return service.getAllTopping();
    }
    @GetMapping("detail")
    public ToppingResponse detail(@RequestParam Integer id){
        return service.getToppingById(id);
    }
    @GetMapping("goi-y")
    public List<ToppingResponse> getToppongGoiY(){
        return service.getToppingGoiY();
    }
    @GetMapping("tim-kiem")
    public List<ToppingResponse> timKiem(@RequestParam String keyword){
        return service.timToppingTheoTen(keyword);
    }
    @PostMapping("add")
    public void add(@RequestBody ToppingRequest req){
        service.themTopping(req);
    }
    @PutMapping("update")
    public void update(@RequestParam Integer id,@RequestBody ToppingRequest req){
        service.capNhatTopping(id, req);
    }
    @DeleteMapping("delete")
    public void xoa(@RequestParam Integer id){
        service.xoaTopping(id);
    }

}
