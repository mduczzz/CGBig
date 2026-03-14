
import view.GiaoDienView;
import controller.GiaoDichController;
import controller.FileController;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static GiaoDienView giaoDienView = new GiaoDienView();
    private static GiaoDichController giaoDichController = new GiaoDichController();
    private static FileController fileController = new FileController();

    public static void main(String[] args) {
        // Tải dữ liệu từ file khi khởi động
        giaoDichController.setDanhSachGiaoDich(fileController.docDuLieuTuFile());

        int luaChon;
        do {
            giaoDienView.hienThiMenuChinh();
            System.out.print("🔹 Nhập lựa chọn: ");
            luaChon = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            xuLyLuaChon(luaChon);

        } while (luaChon != 0);

        // Lưu dữ liệu khi thoát
        fileController.ghiDuLieuRaFile(giaoDichController.getDanhSachGiaoDich());
        System.out.println("👋 Tạm biệt! Hẹn gặp lại!");
        scanner.close();
    }

    private static void xuLyLuaChon(int luaChon) {
        switch (luaChon) {
            case 1:
                giaoDichController.themGiaoDich();
                break;
            case 2:
                giaoDichController.xemTatCaGiaoDich();
                break;
            case 3:
                giaoDichController.xemGiaoDichTheoDanhMuc();
                break;
            case 4:
                giaoDichController.xoaGiaoDich();
                break;
            case 5:
                giaoDichController.suaGiaoDich();
                break;
            case 6:
                ThongKeController thongKeController = new ThongKeController(giaoDichController.getDanhSachGiaoDich());
                thongKeController.hienThiThongKe();
                break;
            case 7:
                giaoDichController.timKiemGiaoDich();
                break;
            case 8:
                giaoDichController.locGiaoDichTheoNgay();
                break;
            case 9:
                giaoDichController.datNganSach();
                break;
            case 0:
                // Thoát
                break;
            default:
                System.out.println("❌ Lựa chọn không hợp lệ!");
        }
    }
}