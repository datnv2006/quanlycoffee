package org.example.quanlycaphe.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ThongTinCuaHangResponse {
    private Integer id;
    private String tenCuaHang;
    private String diaChi;
    private String soDienThoai;
    private String email;
    private LocalTime gioMoCua;
    private LocalTime gioDongCua;
    private String logo;
}
