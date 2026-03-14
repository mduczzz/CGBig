// controller/ThongKeController.java
package controller;

import model.GiaoDich;
import model.DanhMuc;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class ThongKeController {
    private List<GiaoDich> danhSachGiaoDich;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public ThongKeController(List<GiaoDich> danhSachGiaoDich) {
        this.danhSachGiaoDich = danhSachGiaoDich;
    }

    public void hienThiThongKe() {
        if (danhSachGiaoDich.isEmpty()) {
            System.out.println("\n📊 Chưa có dữ liệu để thống kê!");
            return;
        }

        System.out.println("\n" + "📈 THỐNG KÊ CHI TIÊU".center(60));
        System.out.println("═".repeat(60));

        // Thống kê tổng quan
        thongKeTongQuan();

        // Thống kê theo danh mục
        thongKeTheoDanhMuc();

        // Thống kê theo tháng
        thongKeTheoThang();

        // So sánh với ngân sách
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

        System.out.println("\n📊 TỔNG QUAN:");
        System.out.printf("  • Tổng số giao dịch: %d\n", danhSachGiaoDich.size());
        System.out.printf("  • Tổng chi tiêu: %,.0f₫\n", tongChiTieu);
        System.out.printf("  • Trung bình/giao dịch: %,.0f₫\n", tongChiTieu / danhSachGiaoDich.size());

        if (gdCaoNhat != null) {
            System.out.printf("  • Chi tiêu cao nhất: %,.0f₫ (%s)\n",
                    caoNhat, gdCaoNhat.getMoTa());
        }

        if (gdThapNhat != null && thapNhat != Double.MAX_VALUE) {
            System.out.printf("  • Chi tiêu thấp nhất: %,.0f₫ (%s)\n",
                    thapNhat, gdThapNhat.getMoTa());
        }
    }

    private void thongKeTheoDanhMuc() {
        System.out.println("\n📊 THEO DANH MỤC:");

        Map<String, Double> tongTheoDanhMuc = new HashMap<>();
        Map<String, Integer> demTheoDanhMuc = new HashMap<>();

        for (GiaoDich gd : danhSachGiaoDich) {
            String danhMuc = gd.getDanhMuc();
            tongTheoDanhMuc.put(danhMuc,
                    tongTheoDanhMuc.getOrDefault(danhMuc, 0.0) + gd.getSoTien());
            demTheoDanhMuc.put(danhMuc,
                    demTheoDanhMuc.getOrDefault(danhMuc, 0) + 1);
        }

        for (Map.Entry<String, Double> entry : tongTheoDanhMuc.entrySet()) {
            String danhMuc = entry.getKey();
            double tong = entry.getValue();
            int dem = demTheoDanhMuc.get(danhMuc);

            System.out.printf("  • %-15s: %3d gd | %,.0f₫ | TB: %,.0f₫\n",
                    danhMuc, dem, tong, tong / dem);
        }
    }

    private void thongKeTheoThang() {
        System.out.println("\n📊 THEO THÁNG:");

        Map<String, Double> tongTheoThang = new HashMap<>();
        Calendar cal = Calendar.getInstance();

        for (GiaoDich gd : danhSachGiaoDich) {
            cal.setTime(gd.getNgayTao());
            String thang = String.format("%02d/%d", cal.get(Calendar.MONTH) + 1, cal.get(Calendar.YEAR));

            tongTheoThang.put(thang,
                    tongTheoThang.getOrDefault(thang, 0.0) + gd.getSoTien());
        }

        for (Map.Entry<String, Double> entry : tongTheoThang.entrySet()) {
            System.out.printf("  • Tháng %s: %,.0f₫\n", entry.getKey(), entry.getValue());
        }
    }

    private void soSanhNganSach() {
        System.out.println("\n📊 SO SÁNH VỚI NGÂN SÁCH:");

        Map<String, Double> chiTieuTheoDanhMuc = new HashMap<>();
        for (GiaoDich gd : danhSachGiaoDich) {
            chiTieuTheoDanhMuc.put(gd.getDanhMuc(),
                    chiTieuTheoDanhMuc.getOrDefault(gd.getDanhMuc(), 0.0) + gd.getSoTien());
        }

        for (DanhMuc dm : DanhMuc.DANH_MUC_MAC_DINH) {
            double daChi = chiTieuTheoDanhMuc.getOrDefault(dm.getTenDanhMuc(), 0.0);
            double nganSach = dm.getNganSach();
            double phanTram = (daChi / nganSach) * 100;

            String trangThai;
            if (phanTram < 50) {
                trangThai = "✅ Tốt";
            } else if (phanTram < 80) {
                trangThai = "⚠️ Ổn";
            } else if (phanTram < 100) {
                trangThai = "⚠️ Gần hết";
            } else {
                trangThai = "❌ Vượt";
            }

            System.out.printf("  • %s %-15s: %,.0f₫ / %,.0f₫ (%.1f%%) %s\n",
                    dm.getIcon(), dm.getTenDanhMuc(), daChi, nganSach, phanTram, trangThai);
        }
    }
}