package org.example.quanlycaphe.service;

import org.example.quanlycaphe.repository.Repo_ChiTietDonHang;
import org.example.quanlycaphe.response.ChiTietDonHangResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChiTietDonHangService {
    @Autowired
    private Repo_ChiTietDonHang repoChiTietDonHang;
    public List<ChiTietDonHangResponse> getAll(){
        return repoChiTietDonHang.findAllResponse();
    }
    public List<ChiTietDonHangResponse> findById(Integer donHangId){
        if(donHangId==null){
            throw new RuntimeException("donHangId không được để trống");
        }
        return repoChiTietDonHang.findResponseByDonHangId(donHangId);
    }
}
