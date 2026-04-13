package org.example.quanlycaphe.repository;

import org.example.quanlycaphe.entity.Voucher;
import org.example.quanlycaphe.response.VoucherResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Repo_Voucher extends JpaRepository<Voucher, Integer> {
    @Query("SELECT new org.example.quanlycaphe.response.VoucherResponse(v.id, v.maVoucher, v.tenVoucher, v.moTa, v.loaiGiam, v.giaTriGiam, v.donHangToiThieu, v.ngayBatDau, v.ngayKetThuc, v.tongSoLuong, v.soLuongDaDung, v.trangThai, (CURRENT_TIMESTAMP BETWEEN v.ngayBatDau AND v.ngayKetThuc AND v.trangThai = true)) FROM Voucher v")
    List<VoucherResponse> findAllResponse();

    @Query("SELECT new org.example.quanlycaphe.response.VoucherResponse(v.id, v.maVoucher, v.tenVoucher, v.moTa, v.loaiGiam, v.giaTriGiam, v.donHangToiThieu, v.ngayBatDau, v.ngayKetThuc, v.tongSoLuong, v.soLuongDaDung, v.trangThai, (CURRENT_TIMESTAMP BETWEEN v.ngayBatDau AND v.ngayKetThuc AND v.trangThai = true)) FROM Voucher v WHERE v.id = :id")
    VoucherResponse findResponseById(Integer id);

    @Query("SELECT new org.example.quanlycaphe.response.VoucherResponse(v.id, v.maVoucher, v.tenVoucher, v.moTa, v.loaiGiam, v.giaTriGiam, v.donHangToiThieu, v.ngayBatDau, v.ngayKetThuc, v.tongSoLuong, v.soLuongDaDung, v.trangThai, (CURRENT_TIMESTAMP BETWEEN v.ngayBatDau AND v.ngayKetThuc AND v.trangThai = true)) FROM Voucher v WHERE v.maVoucher = :maVoucher")
    VoucherResponse findResponseByMaVoucher(String maVoucher);

    @Query("SELECT new org.example.quanlycaphe.response.VoucherResponse(v.id, v.maVoucher, v.tenVoucher, v.moTa, v.loaiGiam, v.giaTriGiam, v.donHangToiThieu, v.ngayBatDau, v.ngayKetThuc, v.tongSoLuong, v.soLuongDaDung, v.trangThai, (CURRENT_TIMESTAMP BETWEEN v.ngayBatDau AND v.ngayKetThuc AND v.trangThai = true)) FROM Voucher v WHERE v.trangThai = true AND v.ngayBatDau <= CURRENT_TIMESTAMP AND v.ngayKetThuc >= CURRENT_TIMESTAMP")
    List<VoucherResponse> findVoucherConHieuLuc();
}
