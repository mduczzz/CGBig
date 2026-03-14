// view/GiaoDienView.java
package view;

import model.GiaoDich;
import java.util.List;
import java.text.SimpleDateFormat;

public class GiaoDienView {
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public void hienThiMenuChinh() {
        System.out.println("\n" + "═".repeat(70));
        System.out.println("            🏦  QUẢN LÝ CHI TIÊU CÁ NHÂN  🏦");
        System.out.println("═".repeat(70));
        System.out.println("1.  ➕ THÊM GIAO DỊCH         | 2.  📋 XEM DANH SÁCH");
        System.out.println("3.  📊 XEM THEO DANH MỤC     | 4.  🗑️  XÓA GIAO DỊCH");
        System.out.println("5.  ✏️  SỬA GIAO DỊCH         | 6.  📈 THỐNG KÊ");
        System.out.println("7.  🔍 TÌM KIẾM              | 8.  📅 LỌC THEO NGÀY");
        System.out.println("9.  🎯 ĐẶT NGÂN SÁCH          | 10. 💰 QUẢN LÝ VÍ");
        System.out.println("11. 🎯 MỤC TIÊU TIẾT KIỆM     | 12. 📤 XUẤT BÁO CÁO");
        System.out.println("0.  🚪 THOÁT");
        System.out.println("═".repeat(70));
    }

    public void hienThiDanhSachGiaoDich(List<GiaoDich> danhSach) {
        if (danhSach.isEmpty()) {
            System.out.println("\n📭 Chưa có giao dịch nào!");
            return;
        }

        System.out.println("\n" + "━".repeat(90));
        System.out.printf("│ %-4s │ %-18s │ %-12s │ %-15s │ %-20s │\n",
                "ID", "NGÀY GIỜ", "SỐ TIỀN", "DANH MỤC", "MÔ TẢ");
        System.out.println("━".repeat(90));

        for (GiaoDich gd : danhSach) {
            System.out.printf("│ %-4d │ %-18s │ %,-12.0f₫ │ %-15s │ %-20s │\n",
                    gd.getId(),
                    sdf.format(gd.getNgayTao()),
                    gd.getSoTien(),
                    gd.getDanhMuc(),
                    gd.getMoTa().length() > 20 ? gd.getMoTa().substring(0, 17) + "..." : gd.getMoTa()
            );
        }
        System.out.println("━".repeat(90));
        System.out.printf("│ Tổng số: %d giao dịch                                        │\n", danhSach.size());
        System.out.println("━".repeat(90));
    }

    public void hienThiChiTietGiaoDich(GiaoDich gd) {
        System.out.println("\n📄 CHI TIẾT GIAO DỊCH");
        System.out.println("─".repeat(40));
        System.out.println("ID: " + gd.getId());
        System.out.println("Ngày: " + sdf.format(gd.getNgayTao()));
        System.out.println("Số tiền: " + String.format("%,.0f", gd.getSoTien()) + "₫");
        System.out.println("Danh mục: " + gd.getDanhMuc());
        System.out.println("Mô tả: " + gd.getMoTa());
        System.out.println("Phương thức: " + gd.getPhuongThucThanhToan());
        if (gd.getGhiChu() != null && !gd.getGhiChu().isEmpty()) {
            System.out.println("Ghi chú: " + gd.getGhiChu());
        }
        System.out.println("─".repeat(40));
    }
}