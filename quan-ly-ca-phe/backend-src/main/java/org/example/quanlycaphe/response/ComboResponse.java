package org.example.quanlycaphe.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComboResponse {
    private Integer id;
    private String maCombo;
    private String tenCombo;
    private String moTa;
    private BigDecimal giaCombo;
    private BigDecimal tietKiem;
    private String hinhAnh;
    private Boolean trangThai;

}
