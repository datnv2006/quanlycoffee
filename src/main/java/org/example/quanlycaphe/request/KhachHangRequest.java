package org.example.quanlycaphe.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KhachHangRequest {
    private String soDienThoai;
    private String hoTen;
    private String email;
    private LocalDate ngaySinh;
}
