package controller;

import model.GiaoDich;
import model.DanhMuc;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Calendar;

public class ThongKeController {
    private List<GiaoDich> danhSachGiaoDich;

    public ThongKeController(List<GiaoDich> danhSachGiaoDich) {
        this.danhSachGiaoDich = danhSachGiaoDich;
    }

    public void hienThiThongKe() {
        if (danhSachGiaoDich.isEmpty()) {
            System.out.println("\nChua co du lieu de thong ke!");
            return;
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("               THONG KE CHI TIEU");
        System.out.println("=".repeat(60));

        thongKeTongQuan();
        thongKeTheoDanhMuc();
        thongKeTheoThang();
        soSanhNganSach();
    }

    private void thongKeTongQuan() {
        double tongChiTieu = 0;
        double caoNhat = 0;
        double thapNhat = Double.MAX_VALUE;
        GiaoDich gdCaoNhat = null;
        GiaoDich gdThapNhat = null;

        for (GiaoDich gd : danhSachGiaoDich) {
            double soTien = gd.getSoTien();
            tongChiTieu += soTien;

            if (soTien > caoNhat) {
                caoNhat = soTien;
                gdCaoNhat = gd;
            }
            if (soTien < thapNhat) {
                thapNhat = soTien;
                gdThapNhat = gd;
            }
        }

        System.out.println("\nTONG QUAN:");
        System.out.printf("  Tong so giao dich    : %d\n", danhSachGiaoDich.size());
        System.out.printf("  Tong chi tieu        : %,.0fd\n", tongChiTieu);
        System.out.printf("  Trung binh/giao dich : %,.0fd\n", tongChiTieu / danhSachGiaoDich.size());

        if (gdCaoNhat != null) {
            System.out.printf("  Chi tieu cao nhat    : %,.0fd (%s)\n", caoNhat, gdCaoNhat.getMoTa());
        }
        if (gdThapNhat != null && thapNhat != Double.MAX_VALUE) {
            System.out.printf("  Chi tieu thap nhat   : %,.0fd (%s)\n", thapNhat, gdThapNhat.getMoTa());
        }
    }

    private void thongKeTheoDanhMuc() {
        System.out.println("\nTHEO DANH MUC:");

        Map<String, Double> tongTheoDanhMuc = new HashMap<>();
        Map<String, Integer> demTheoDanhMuc = new HashMap<>();

        for (GiaoDich gd : danhSachGiaoDich) {
            String dm = gd.getDanhMuc();
            tongTheoDanhMuc.put(dm, tongTheoDanhMuc.getOrDefault(dm, 0.0) + gd.getSoTien());
            demTheoDanhMuc.put(dm, demTheoDanhMuc.getOrDefault(dm, 0) + 1);
        }

        for (Map.Entry<String, Double> entry : tongTheoDanhMuc.entrySet()) {
            String dm = entry.getKey();
            double tong = entry.getValue();
            int dem = demTheoDanhMuc.get(dm);
            System.out.printf("  %-15s: %3d gd | %,.0fd | TB: %,.0fd\n",
                    dm, dem, tong, tong / dem);
        }
    }

    private void thongKeTheoThang() {
        System.out.println("\nTHEO THANG:");

        Map<String, Double> tongTheoThang = new HashMap<>();
        Calendar cal = Calendar.getInstance();

        for (GiaoDich gd : danhSachGiaoDich) {
            cal.setTime(gd.getNgayTao());
            String thang = String.format("%02d/%d",
                    cal.get(Calendar.MONTH) + 1,
                    cal.get(Calendar.YEAR));
            tongTheoThang.put(thang, tongTheoThang.getOrDefault(thang, 0.0) + gd.getSoTien());
        }

        for (Map.Entry<String, Double> entry : tongTheoThang.entrySet()) {
            System.out.printf("  Thang %s: %,.0fd\n", entry.getKey(), entry.getValue());
        }
    }

    private void soSanhNganSach() {
        System.out.println("\nSO SANH VOI NGAN SACH:");

        Map<String, Double> chiTieuTheoDanhMuc = new HashMap<>();
        for (GiaoDich gd : danhSachGiaoDich) {
            chiTieuTheoDanhMuc.put(gd.getDanhMuc(),
                    chiTieuTheoDanhMuc.getOrDefault(gd.getDanhMuc(), 0.0) + gd.getSoTien());
        }

        for (DanhMuc dm : DanhMuc.DANH_MUC_MAC_DINH) {
            double daChi   = chiTieuTheoDanhMuc.getOrDefault(dm.getTenDanhMuc(), 0.0);
            double nganSach = dm.getNganSach();

            if (nganSach <= 0) continue;

            double phanTram = (daChi / nganSach) * 100;

            String trangThai;
            if (phanTram < 50) {
                trangThai = "Tot";
            } else if (phanTram < 80) {
                trangThai = "On";
            } else if (phanTram < 100) {
                trangThai = "Gan het";
            } else {
                trangThai = "Vuot ngan sach";
            }

            System.out.printf("  %-15s: %,.0fd / %,.0fd (%.1f%%) - %s\n",
                    dm.getTenDanhMuc(), daChi, nganSach, phanTram, trangThai);
        }
    }
}