package org.example.quanlycaphe.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class LoginResponse {
    private Integer id;
    private String tenDangNhap;
    private String hoTen;
    private String email;
    private String vaiTro;
    private String token;
}
