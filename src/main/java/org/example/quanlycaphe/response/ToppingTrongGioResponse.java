package org.example.quanlycaphe.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ToppingTrongGioResponse {
    private Integer toppingId;
    private String tenTopping;
    private Integer soLuong;
    private BigDecimal giaTopping;
}
