package org.example.quanlycaphe.controller;

import org.example.quanlycaphe.request.LoginRequest;
import org.example.quanlycaphe.request.NguoiDungRequest;
import org.example.quanlycaphe.response.LoginResponse;
import org.example.quanlycaphe.response.NguoiDungResponse;
import org.example.quanlycaphe.service.NguoiDungService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/nguoi-dung")

@CrossOrigin(origins = "*")
public class NguoiDungController {
    @Autowired
    private NguoiDungService service;
    @GetMapping("hien-thi")
    public List<NguoiDungResponse> getAll(){
        return service.getAllNguoiDung();
    }
    @GetMapping("detail")
    public NguoiDungResponse detail(@RequestParam Integer id){
        return service.getNguoiDungById(id);
    }
    @GetMapping("username")
    public NguoiDungResponse getNguoiDungTenDangNhap(@RequestParam String tenDangNhap){
        return service.getNguoiDungByTenDangNhap(tenDangNhap);
    }
    @GetMapping("vai-tro")
    public List<NguoiDungResponse> getNguoiDungVaiTro(@RequestParam String vaiTro){
        return service.getNguoiDungByVaiTro(vaiTro);
    }
    @PostMapping("login")
    public LoginResponse login(@RequestBody LoginRequest req){
        return service.login(req);
    }
    @PostMapping("add")
    public void add(@RequestBody NguoiDungRequest req){
        service.themNguoiDung(req);
    }
    @PutMapping("update")
    public void update(@RequestParam Integer id, @RequestBody NguoiDungRequest req){
        service.capNhatNguoiDung(id, req);
    }
    @PatchMapping("khoa-mo")
    public void khoaMoTaiKhoan(@RequestParam Integer id, @RequestParam Boolean trangThai){
        service.khoaMoTaiKhoan(id, trangThai);
    }
    @DeleteMapping("xoa")
    public void xoa(@RequestParam Integer id){
        service.xoaNguoiDung(id);
    }
}
