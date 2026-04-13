package org.example.quanlycaphe.service;

import org.example.quanlycaphe.repository.Repo_ChiTietTopping;
import org.example.quanlycaphe.response.ToppingTrongDonResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChiTietToppingService {
    @Autowired
    private Repo_ChiTietTopping repoChiTietTopping;
    public List<ToppingTrongDonResponse> getAll(){
        return repoChiTietTopping.findAllResponse();
    }
    public List<ToppingTrongDonResponse> getToppingByChiTietDonHangId(Integer chiTietDonHangId){
        if (chiTietDonHangId == null) {
            throw new RuntimeException("chiTietDonHangId không được để trống");
        }
        return repoChiTietTopping.findResponseByChiTietDonHangId(chiTietDonHangId);
    }
}
