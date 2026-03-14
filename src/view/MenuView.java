// view/MenuView.java
package view;

import java.util.List;
import model.DanhMuc;

public class MenuView {

    public void hienThiMenuChinh() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("           🏦 QUẢN LÝ CHI TIÊU CÁ NHÂN 🏦");
        System.out.println("=".repeat(60));
        System.out.println("1.  ➕ Thêm giao dịch mới");
        System.out.println("2.  📋 Xem tất cả giao dịch");
        System.out.println("3.  📊 Xem theo danh mục");
        System.out.println("4.  🗑️  Xóa giao dịch");
        System.out.println("5.  ✏️  Sửa giao dịch");
        System.out.println("6.  📈 Thống kê chi tiêu");
        System.out.println("7.  🔍 Tìm kiếm giao dịch");
        System.out.println("8.  📅 Lọc giao dịch theo ngày");
        System.out.println("9.  🎯 Đặt ngân sách");
        System.out.println("10. 💰 Quản lý ví tiền");
        System.out.println("11. 📝 Quản lý mục tiêu tiết kiệm");
        System.out.println("12. 📤 Xuất báo cáo");
        System.out.println("0.  🚪 Thoát");
        System.out.println("=".repeat(60));
    }

    public void hienThiDanhMuc(List<DanhMuc> danhMucs) {
        System.out.println("\n📌 DANH MỤC CÓ SẴN:");
        for (int i = 0; i < danhMucs.size(); i++) {
            System.out.println((i + 1) + ". " + danhMucs.get(i));
        }
    }

    public void inTieuDe(String tieuDe) {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("   " + tieuDe);
        System.out.println("─".repeat(50));
    }

    public void inThongBao(String message, String loai) {
        switch (loai) {
            case "success":
                System.out.println("✅ " + message);
                break;
            case "error":
                System.out.println("❌ " + message);
                break;
            case "warning":
                System.out.println("⚠️  " + message);
                break;
            case "info":
                System.out.println("ℹ️  " + message);
                break;
            default:
                System.out.println(message);
        }
    }
}