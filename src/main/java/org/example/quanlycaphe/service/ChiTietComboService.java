package org.example.quanlycaphe.service;

import org.example.quanlycaphe.repository.Repo_ChiTietCombo;
import org.example.quanlycaphe.repository.Repo_ComBo;
import org.example.quanlycaphe.response.ChiTietComboResponse;
import org.example.quanlycaphe.response.ComboResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChiTietComboService {
    @Autowired
    private Repo_ChiTietCombo repo;
    public List<ChiTietComboResponse> getAll(){

        return repo.findAllResponse();
    }
    public List<ChiTietComboResponse> getByComboId(Integer comboId) {
        if (comboId == null) {
            throw new RuntimeException("comboId không được để trống");
        }
        return repo.findResponseByComboId(comboId);
    }

}
