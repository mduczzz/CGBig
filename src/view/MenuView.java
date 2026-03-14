package view;

import java.util.List;
import model.DanhMuc;

public class MenuView {

    public void hienThiMenuChinh() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("           QUAN LY CHI TIEU CA NHAN");
        System.out.println("=".repeat(60));
        System.out.println("1.  Them giao dich moi");
        System.out.println("2.  Xem tat ca giao dich");
        System.out.println("3.  Xem theo danh muc");
        System.out.println("4.  Xoa giao dich");
        System.out.println("5.  Sua giao dich");
        System.out.println("6.  Thong ke chi tieu");
        System.out.println("7.  Tim kiem giao dich");
        System.out.println("8.  Loc giao dich theo ngay");
        System.out.println("9.  Dat ngan sach");
        System.out.println("10. Quan ly vi tien");
        System.out.println("11. Quan ly muc tieu tiet kiem");
        System.out.println("12. Xuat bao cao");
        System.out.println("0.  Thoat");
        System.out.println("=".repeat(60));
    }

    public void hienThiDanhMuc(List<DanhMuc> danhMucs) {
        System.out.println("\nDANH MUC CO SAN:");
        for (int i = 0; i < danhMucs.size(); i++) {
            System.out.println((i + 1) + ". " + danhMucs.get(i));
        }
    }

    public void inTieuDe(String tieuDe) {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("   " + tieuDe);
        System.out.println("-".repeat(50));
    }

    public void inThongBao(String message, String loai) {
        switch (loai) {
            case "success":
                System.out.println("[OK] " + message);
                break;
            case "error":
                System.out.println("[LOI] " + message);
                break;
            case "warning":
                System.out.println("[CANH BAO] " + message);
                break;
            case "info":
                System.out.println("[INFO] " + message);
                break;
            default:
                System.out.println(message);
        }
    }
}