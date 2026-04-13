package org.example.quanlycaphe.service;

import org.example.quanlycaphe.entity.Voucher;
import org.example.quanlycaphe.repository.Repo_Voucher;
import org.example.quanlycaphe.request.VoucherRequest;
import org.example.quanlycaphe.response.VoucherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class VoucherService {
    @Autowired
    private Repo_Voucher voucherRepository;


    public List<VoucherResponse> getAllVoucher() {
        return voucherRepository.findAllResponse();
    }


    public VoucherResponse getVoucherById(Integer id) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }
        return voucherRepository.findResponseById(id);
    }


    public VoucherResponse getVoucherByMaVoucher(String maVoucher) {
        if (maVoucher == null || maVoucher.trim().isEmpty()) {
            throw new RuntimeException("mã voucher không được để trống");
        }
        return voucherRepository.findResponseByMaVoucher(maVoucher);
    }


    public List<VoucherResponse> getVoucherConHieuLuc() {
        return voucherRepository.findVoucherConHieuLuc();
    }


    public BigDecimal tinhTienGiam(String maVoucher, BigDecimal tongTien) {
        VoucherResponse voucher = getVoucherByMaVoucher(maVoucher);
        if (voucher == null) {
            throw new RuntimeException("Voucher không tồn tại");
        }

        if (!voucher.getConHieuLuc()) {
            throw new RuntimeException("Voucher đã hết hạn hoặc không còn hiệu lực");
        }

        if (tongTien.compareTo(voucher.getDonHangToiThieu()) < 0) {
            throw new RuntimeException("Đơn hàng chưa đạt giá trị tối thiểu: " + voucher.getDonHangToiThieu() + "đ");
        }

        BigDecimal tienGiam = BigDecimal.ZERO;
        if ("PHAN_TRAM".equals(voucher.getLoaiGiam())) {
            tienGiam = tongTien.multiply(voucher.getGiaTriGiam().divide(BigDecimal.valueOf(100)));
        } else {
            tienGiam = voucher.getGiaTriGiam();
        }
        if (tienGiam.compareTo(tongTien) > 0) {
            tienGiam = tongTien;
        }

        return tienGiam;
    }


    public void themVoucher(VoucherRequest request) {
        if (request.getMaVoucher() == null || request.getMaVoucher().trim().isEmpty()) {
            throw new RuntimeException("mã voucher không được để trống");
        }
        if (request.getTenVoucher() == null || request.getTenVoucher().trim().isEmpty()) {
            throw new RuntimeException("tên voucher không được để trống");
        }
        if (request.getGiaTriGiam() == null || request.getGiaTriGiam().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("giá trị giảm phải lớn hơn 0");
        }
        if (voucherRepository.findResponseByMaVoucher(request.getMaVoucher()) != null) {
            throw new RuntimeException("Mã voucher đã tồn tại");
        }

        Voucher voucher = new Voucher();
        voucher.setMaVoucher(request.getMaVoucher());
        voucher.setTenVoucher(request.getTenVoucher());
        voucher.setMoTa(request.getMoTa());
        voucher.setLoaiGiam(request.getLoaiGiam());
        voucher.setGiaTriGiam(request.getGiaTriGiam());
        voucher.setDonHangToiThieu(request.getDonHangToiThieu() != null ? request.getDonHangToiThieu() : BigDecimal.ZERO);
        voucher.setNgayBatDau(request.getNgayBatDau());
        voucher.setNgayKetThuc(request.getNgayKetThuc());
        voucher.setTongSoLuong(request.getTongSoLuong() != null ? request.getTongSoLuong() : 0);
        voucher.setSoLuongDaDung(0);
        voucher.setTrangThai(request.getTrangThai() != null ? request.getTrangThai() : true);

        voucherRepository.save(voucher);
    }
    public void capNhatVoucher(Integer id, VoucherRequest request) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }

        Voucher voucher = voucherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy voucher với id: " + id));

        if (request.getTenVoucher() != null && !request.getTenVoucher().trim().isEmpty()) {
            voucher.setTenVoucher(request.getTenVoucher());
        }
        if (request.getMoTa() != null) {
            voucher.setMoTa(request.getMoTa());
        }
        if (request.getGiaTriGiam() != null && request.getGiaTriGiam().compareTo(BigDecimal.ZERO) > 0) {
            voucher.setGiaTriGiam(request.getGiaTriGiam());
        }
        if (request.getDonHangToiThieu() != null) {
            voucher.setDonHangToiThieu(request.getDonHangToiThieu());
        }
        if (request.getNgayBatDau() != null) {
            voucher.setNgayBatDau(request.getNgayBatDau());
        }
        if (request.getNgayKetThuc() != null) {
            voucher.setNgayKetThuc(request.getNgayKetThuc());
        }
        if (request.getTrangThai() != null) {
            voucher.setTrangThai(request.getTrangThai());
        }

        voucherRepository.save(voucher);
    }
    public void congLuotDaDung(Integer id) {
        Voucher voucher = voucherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy voucher với id: " + id));

        voucher.setSoLuongDaDung(voucher.getSoLuongDaDung() + 1);
        voucherRepository.save(voucher);
    }
    public void xoaVoucher(Integer id) {
        if (id == null) {
            throw new RuntimeException("id không được để trống");
        }
        if (!voucherRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy voucher với id: " + id);
        }
        voucherRepository.deleteById(id);
    }
}
