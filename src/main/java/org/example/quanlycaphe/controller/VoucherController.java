package org.example.quanlycaphe.controller;

import org.example.quanlycaphe.request.VoucherRequest;
import org.example.quanlycaphe.response.VoucherResponse;
import org.example.quanlycaphe.service.VoucherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/voucher")
@CrossOrigin(origins = "*")
public class VoucherController {
    @Autowired
    private VoucherService service;
    @GetMapping("hien-thi")
    public List<VoucherResponse> getAll(){
        return service.getAllVoucher();
    }
    @GetMapping("detail")
    public VoucherResponse getVoucherById(@RequestParam Integer id){
        return service.getVoucherById(id);
    }
    @GetMapping("ma")
    public VoucherResponse getByMaVoucher(@RequestParam String ma){
        return service.getVoucherByMaVoucher(ma);
    }
    @GetMapping("con-hieu-luc")
    public List<VoucherResponse> getVoucherConHieuLuc(){
        return service.getVoucherConHieuLuc();
    }
    @PostMapping("tinh-giam")
    public BigDecimal tinhTienGiam(@RequestParam String ma, @RequestParam BigDecimal tongTien){
        return service.tinhTienGiam(ma, tongTien);
    }
    @PostMapping("add")
    public void add(@RequestBody VoucherRequest req){
        service.themVoucher(req);
    }
    @PutMapping("update")
    public void update(@RequestParam Integer id, @RequestBody VoucherRequest req){
        service.capNhatVoucher(id, req);
    }
    @PostMapping("cong-luot")
    public void congLuotDaDung(@RequestParam Integer id){
        service.congLuotDaDung(id);
    }
    @DeleteMapping("xoa")
    public void xoa(@RequestParam Integer id){
        service.xoaVoucher(id);
    }
}
