package org.example.quanlycaphe.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoucherResponse {
    private Integer id;
    private String maVoucher;
    private String tenVoucher;
    private String moTa;
    private String loaiGiam;        // PHAN_TRAM, SO_TIEN_CO_DINH
    private BigDecimal giaTriGiam;
    private BigDecimal donHangToiThieu;
    private LocalDateTime ngayBatDau;
    private LocalDateTime ngayKetThuc;
    private Integer tongSoLuong;
    private Integer soLuongDaDung;
    private Boolean trangThai;
    private Boolean conHieuLuc;
}
