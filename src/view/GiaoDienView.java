package view;

import model.GiaoDich;
import java.util.List;
import java.text.SimpleDateFormat;

public class GiaoDienView {
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public void hienThiMenuChinh() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("               QUAN LY CHI TIEU CA NHAN");
        System.out.println("=".repeat(70));
        System.out.println("1.  THEM GIAO DICH         | 2.  XEM DANH SACH");
        System.out.println("3.  XEM THEO DANH MUC      | 4.  XOA GIAO DICH");
        System.out.println("5.  SUA GIAO DICH          | 6.  THONG KE");
        System.out.println("7.  TIM KIEM               | 8.  LOC THEO NGAY");
        System.out.println("9.  DAT NGAN SACH          | 10. QUAN LY VI");
        System.out.println("11. MUC TIEU TIET KIEM     | 12. XUAT BAO CAO");
        System.out.println("0.  THOAT");
        System.out.println("=".repeat(70));
    }

    public void hienThiDanhSachGiaoDich(List<GiaoDich> danhSach) {
        if (danhSach.isEmpty()) {
            System.out.println("\nChua co giao dich nao!");
            return;
        }

        System.out.println("\n" + "-".repeat(90));
        System.out.printf("| %-4s | %-18s | %-12s | %-15s | %-20s |\n",
                "ID", "NGAY GIO", "SO TIEN", "DANH MUC", "MO TA");
        System.out.println("-".repeat(90));

        for (GiaoDich gd : danhSach) {
            String moTaHienThi = gd.getMoTa().length() > 20
                    ? gd.getMoTa().substring(0, 17) + "..."
                    : gd.getMoTa();
            System.out.printf("| %-4d | %-18s | %,-12.0fd | %-15s | %-20s |\n",
                    gd.getId(),
                    sdf.format(gd.getNgayTao()),
                    gd.getSoTien(),
                    gd.getDanhMuc(),
                    moTaHienThi);
        }
        System.out.println("-".repeat(90));
        System.out.printf("| Tong so: %d giao dich\n", danhSach.size());
        System.out.println("-".repeat(90));
    }

    public void hienThiChiTietGiaoDich(GiaoDich gd) {
        System.out.println("\nCHI TIET GIAO DICH");
        System.out.println("-".repeat(40));
        System.out.println("ID        : " + gd.getId());
        System.out.println("Ngay      : " + sdf.format(gd.getNgayTao()));
        System.out.println("So tien   : " + String.format("%,.0fd", gd.getSoTien()));
        System.out.println("Danh muc  : " + gd.getDanhMuc());
        System.out.println("Mo ta     : " + gd.getMoTa());
        System.out.println("Phuong thuc: " + gd.getPhuongThucThanhToan());
        if (gd.getGhiChu() != null && !gd.getGhiChu().isEmpty()) {
            System.out.println("Ghi chu   : " + gd.getGhiChu());
        }
        System.out.println("-".repeat(40));
    }
}