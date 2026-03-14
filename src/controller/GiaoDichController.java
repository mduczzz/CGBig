// controller/GiaoDichController.java
package controller;

import model.GiaoDich;
import model.DanhMuc;
import view.GiaoDienView;
import view.MenuView;
import utils.Validator;
import utils.DateUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Date;

public class GiaoDichController {
    private List<GiaoDich> danhSachGiaoDich;
    private Scanner scanner;
    private GiaoDienView giaoDienView;
    private MenuView menuView;
    private Validator validator;

    public GiaoDichController() {
        this.danhSachGiaoDich = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        this.giaoDienView = new GiaoDienView();
        this.menuView = new MenuView();
        this.validator = new Validator();
    }

    public List<GiaoDich> getDanhSachGiaoDich() {
        return danhSachGiaoDich;
    }

    public void setDanhSachGiaoDich(List<GiaoDich> danhSach) {
        this.danhSachGiaoDich = danhSach;
    }

    public void themGiaoDich() {
        System.out.println("\n➕ THÊM GIAO DỊCH MỚI");
        System.out.println("─".repeat(40));

        // Nhập số tiền
        double soTien;
        do {
            System.out.print("Nhập số tiền (₫): ");
            soTien = scanner.nextDouble();
            scanner.nextLine();
            if (!validator.kiemTraSoTien(soTien)) {
                System.out.println("❌ Số tiền phải lớn hơn 0!");
            }
        } while (!validator.kiemTraSoTien(soTien));

        // Chọn danh mục
        menuView.hienThiDanhMuc(DanhMuc.DANH_MUC_MAC_DINH);
        System.out.print("Chọn danh mục (1-" + DanhMuc.DANH_MUC_MAC_DINH.size() + "): ");
        int chonDanhMuc = scanner.nextInt();
        scanner.nextLine();

        String danhMuc;
        if (chonDanhMuc >= 1 && chonDanhMuc <= DanhMuc.DANH_MUC_MAC_DINH.size()) {
            danhMuc = DanhMuc.DANH_MUC_MAC_DINH.get(chonDanhMuc - 1).getTenDanhMuc();
        } else {
            System.out.print("Nhập tên danh mục khác: ");
            danhMuc = scanner.nextLine();
        }

        // Nhập mô tả
        System.out.print("Nhập mô tả: ");
        String moTa = scanner.nextLine();

        // Nhập phương thức thanh toán
        System.out.print("Phương thức thanh toán (Tiền mặt/Thẻ/Ví điện tử): ");
        String phuongThuc = scanner.nextLine();

        // Nhập ghi chú (không bắt buộc)
        System.out.print("Ghi chú (Enter để bỏ qua): ");
        String ghiChu = scanner.nextLine();

        // Tạo giao dịch mới
        GiaoDich gd = new GiaoDich(soTien, danhMuc, moTa, phuongThuc);
        if (!ghiChu.isEmpty()) {
            gd.setGhiChu(ghiChu);
        }

        danhSachGiaoDich.add(gd);
        menuView.inThongBao("Đã thêm giao dịch thành công!", "success");
    }

    public void xemTatCaGiaoDich() {
        giaoDienView.hienThiDanhSachGiaoDich(danhSachGiaoDich);
    }

    public void xemGiaoDichTheoDanhMuc() {
        if (danhSachGiaoDich.isEmpty()) {
            menuView.inThongBao("Chưa có giao dịch nào!", "warning");
            return;
        }

        System.out.println("\n📊 CHI TIÊU THEO DANH MỤC");
        System.out.println("─".repeat(50));

        // Nhóm và tính tổng theo danh mục
        for (DanhMuc dm : DanhMuc.DANH_MUC_MAC_DINH) {
            double tong = 0;
            int dem = 0;

            for (GiaoDich gd : danhSachGiaoDich) {
                if (gd.getDanhMuc().equalsIgnoreCase(dm.getTenDanhMuc())) {
                    tong += gd.getSoTien();
                    dem++;
                }
            }

            if (tong > 0) {
                System.out.printf("%s %-15s: %3d gd | %,.0f₫\n",
                        dm.getIcon(), dm.getTenDanhMuc(), dem, tong);
            }
        }
    }

    public void xoaGiaoDich() {
        if (danhSachGiaoDich.isEmpty()) {
            menuView.inThongBao("Chưa có giao dịch nào!", "warning");
            return;
        }

        xemTatCaGiaoDich();
        System.out.print("\nNhập ID giao dịch cần xóa (0 để hủy): ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (id == 0) {
            menuView.inThongBao("Đã hủy thao tác xóa!", "info");
            return;
        }

        GiaoDich gdCanXoa = timGiaoDichTheoId(id);
        if (gdCanXoa != null) {
            danhSachGiaoDich.remove(gdCanXoa);
            menuView.inThongBao("Đã xóa giao dịch ID: " + id, "success");
        } else {
            menuView.inThongBao("Không tìm thấy giao dịch ID: " + id, "error");
        }
    }

    public void suaGiaoDich() {
        if (danhSachGiaoDich.isEmpty()) {
            menuView.inThongBao("Chưa có giao dịch nào!", "warning");
            return;
        }

        xemTatCaGiaoDich();
        System.out.print("\nNhập ID giao dịch cần sửa (0 để hủy): ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (id == 0) {
            menuView.inThongBao("Đã hủy thao tác sửa!", "info");
            return;
        }

        GiaoDich gdCanSua = timGiaoDichTheoId(id);
        if (gdCanSua == null) {
            menuView.inThongBao("Không tìm thấy giao dịch ID: " + id, "error");
            return;
        }

        giaoDienView.hienThiChiTietGiaoDich(gdCanSua);
        System.out.println("\n✏️  SỬA THÔNG TIN (Enter để giữ nguyên)");

        // Sửa số tiền
        System.out.print("Số tiền mới (" + String.format("%,.0f", gdCanSua.getSoTien()) + "₫): ");
        String input = scanner.nextLine();
        if (!input.isEmpty()) {
            double soTienMoi = Double.parseDouble(input);
            if (validator.kiemTraSoTien(soTienMoi)) {
                gdCanSua.setSoTien(soTienMoi);
            }
        }

        // Sửa mô tả
        System.out.print("Mô tả mới (" + gdCanSua.getMoTa() + "): ");
        input = scanner.nextLine();
        if (!input.isEmpty()) {
            gdCanSua.setMoTa(input);
        }

        menuView.inThongBao("Đã cập nhật giao dịch!", "success");
    }

    public void timKiemGiaoDich() {
        if (danhSachGiaoDich.isEmpty()) {
            menuView.inThongBao("Chưa có giao dịch nào!", "warning");
            return;
        }

        System.out.println("\n🔍 TÌM KIẾM GIAO DỊCH");
        System.out.println("1. Tìm theo mô tả");
        System.out.println("2. Tìm theo danh mục");
        System.out.println("3. Tìm theo khoảng tiền");
        System.out.print("Chọn cách tìm: ");
        int luaChon = scanner.nextInt();
        scanner.nextLine();

        List<GiaoDich> ketQua = new ArrayList<>();

        switch (luaChon) {
            case 1:
                System.out.print("Nhập từ khóa: ");
                String tuKhoa = scanner.nextLine().toLowerCase();
                for (GiaoDich gd : danhSachGiaoDich) {
                    if (gd.getMoTa().toLowerCase().contains(tuKhoa)) {
                        ketQua.add(gd);
                    }
                }
                break;

            case 2:
                System.out.print("Nhập tên danh mục: ");
                String danhMuc = scanner.nextLine();
                for (GiaoDich gd : danhSachGiaoDich) {
                    if (gd.getDanhMuc().equalsIgnoreCase(danhMuc)) {
                        ketQua.add(gd);
                    }
                }
                break;

            case 3:
                System.out.print("Nhập số tiền từ: ");
                double tu = scanner.nextDouble();
                System.out.print("Nhập số tiền đến: ");
                double den = scanner.nextDouble();
                scanner.nextLine();

                for (GiaoDich gd : danhSachGiaoDich) {
                    if (gd.getSoTien() >= tu && gd.getSoTien() <= den) {
                        ketQua.add(gd);
                    }
                }
                break;

            default:
                menuView.inThongBao("Lựa chọn không hợp lệ!", "error");
                return;
        }

        if (ketQua.isEmpty()) {
            menuView.inThongBao("Không tìm thấy kết quả phù hợp!", "info");
        } else {
            menuView.inThongBao("Tìm thấy " + ketQua.size() + " kết quả:", "info");
            giaoDienView.hienThiDanhSachGiaoDich(ketQua);
        }
    }

    public void locGiaoDichTheoNgay() {
        if (danhSachGiaoDich.isEmpty()) {
            menuView.inThongBao("Chưa có giao dịch nào!", "warning");
            return;
        }

        System.out.println("\n📅 LỌC GIAO DỊCH THEO NGÀY");
        System.out.println("1. Hôm nay");
        System.out.println("2. 7 ngày gần nhất");
        System.out.println("3. Tháng này");
        System.out.println("4. Tùy chọn ngày");
        System.out.print("Chọn: ");
        int luaChon = scanner.nextInt();
        scanner.nextLine();

        Date ngayBatDau = null;
        Date ngayKetThuc = null;

        switch (luaChon) {
            case 1:
                ngayBatDau = DateUtils.getStartOfDay(new Date());
                ngayKetThuc = DateUtils.getEndOfDay(new Date());
                break;
            case 2:
                ngayKetThuc = new Date();
                ngayBatDau = DateUtils.subtractDays(ngayKetThuc, 7);
                break;
            case 3:
                ngayBatDau = DateUtils.getFirstDayOfMonth(new Date());
                ngayKetThuc = DateUtils.getLastDayOfMonth(new Date());
                break;
            case 4:
                System.out.print("Nhập ngày bắt đầu (dd/MM/yyyy): ");
                String ngayBD = scanner.nextLine();
                System.out.print("Nhập ngày kết thúc (dd/MM/yyyy): ");
                String ngayKT = scanner.nextLine();

                ngayBatDau = DateUtils.parseDate(ngayBD);
                ngayKetThuc = DateUtils.parseDate(ngayKT);
                if (ngayKetThuc != null) {
                    ngayKetThuc = DateUtils.getEndOfDay(ngayKetThuc);
                }
                break;
            default:
                menuView.inThongBao("Lựa chọn không hợp lệ!", "error");
                return;
        }

        if (ngayBatDau == null || ngayKetThuc == null) {
            menuView.inThongBao("Ngày không hợp lệ!", "error");
            return;
        }

        List<GiaoDich> ketQua = new ArrayList<>();
        for (GiaoDich gd : danhSachGiaoDich) {
            if (gd.getNgayTao().after(ngayBatDau) && gd.getNgayTao().before(ngayKetThuc)) {
                ketQua.add(gd);
            }
        }

        if (ketQua.isEmpty()) {
            menuView.inThongBao("Không có giao dịch trong khoảng thời gian này!", "info");
        } else {
            menuView.inThongBao("Có " + ketQua.size() + " giao dịch:", "info");
            giaoDienView.hienThiDanhSachGiaoDich(ketQua);
        }
    }

    public void datNganSach() {
        System.out.println("\n🎯 ĐẶT NGÂN SÁCH CHO DANH MỤC");
        menuView.hienThiDanhMuc(DanhMuc.DANH_MUC_MAC_DINH);

        System.out.print("Chọn danh mục (1-" + DanhMuc.DANH_MUC_MAC_DINH.size() + "): ");
        int chon = scanner.nextInt();
        scanner.nextLine();

        if (chon >= 1 && chon <= DanhMuc.DANH_MUC_MAC_DINH.size()) {
            DanhMuc dm = DanhMuc.DANH_MUC_MAC_DINH.get(chon - 1);
            System.out.print("Nhập ngân sách cho " + dm.getTenDanhMuc() + ": ");
            double nganSach = scanner.nextDouble();
            scanner.nextLine();

            dm.setNganSach(nganSach);
            menuView.inThongBao("Đã đặt ngân sách thành công!", "success");
        }
    }

    private GiaoDich timGiaoDichTheoId(int id) {
        for (GiaoDich gd : danhSachGiaoDich) {
            if (gd.getId() == id) {
                return gd;
            }
        }
        return null;
    }
}