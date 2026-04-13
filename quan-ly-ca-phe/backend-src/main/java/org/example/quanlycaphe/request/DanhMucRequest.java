package org.example.quanlycaphe.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DanhMucRequest {
    private String tenDanhMuc;
    private String moTa;
    private Integer thuTuHienThi;
}
