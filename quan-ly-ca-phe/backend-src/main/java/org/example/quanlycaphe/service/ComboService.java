package org.example.quanlycaphe.service;

import org.example.quanlycaphe.repository.Repo_ComBo;
import org.example.quanlycaphe.response.ComboResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComboService {
    @Autowired
    private Repo_ComBo repoComBo;
    public List<ComboResponse> getAll(){
        return repoComBo.findAllResponse();
    }
    public ComboResponse findById(Integer id){
        return repoComBo.findResponseById(id);
    }
    public ComboResponse findByMa(String ma){
        return repoComBo.findResponseByMaCombo(ma);
    }
    public List<ComboResponse> getComboTrangThaiTrue(){
        return repoComBo.findResponseByTrangThaiTrue();
    }
}
