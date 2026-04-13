package org.example.quanlycaphe.service;

import org.example.quanlycaphe.repository.Repo_DonHang;
import org.example.quanlycaphe.response.DonHangResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonHangService {
    @Autowired
    private Repo_DonHang repoDonHang;
    public List<DonHangResponse> getAll(){
        return repoDonHang.findAllResponse();
    }
    public DonHangResponse findById(Integer id){
        return repoDonHang.findResponseById(id);
    }
    public DonHangResponse findByMa(String ma){
        return repoDonHang.findResponseByMaDonHang(ma);
    }
    public List<DonHangResponse> getDonHangByTrangThai(String trangThai){
        return repoDonHang.findResponseByTrangThai(trangThai);
    }
}
