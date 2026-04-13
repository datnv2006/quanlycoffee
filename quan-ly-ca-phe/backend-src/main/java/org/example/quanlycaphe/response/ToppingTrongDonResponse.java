package org.example.quanlycaphe.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ToppingTrongDonResponse {
    private Integer id;
    private String tenTopping;
    private Integer soLuong;
    private BigDecimal giaTopping;
    private BigDecimal thanhTien;
}
