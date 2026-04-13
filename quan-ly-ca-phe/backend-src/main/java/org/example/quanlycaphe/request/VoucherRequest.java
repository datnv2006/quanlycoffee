package org.example.quanlycaphe.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VoucherRequest {
    private String maVoucher;
    private String tenVoucher;
    private String moTa;
    private String loaiGiam;
    private BigDecimal giaTriGiam;
    private BigDecimal donHangToiThieu;
    private LocalDateTime ngayBatDau;
    private LocalDateTime ngayKetThuc;
    private Integer tongSoLuong;
    private Boolean trangThai;
}
