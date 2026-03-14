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
        System.out.println("\nTHEM GIAO DICH MOI");
        System.out.println("-".repeat(40));

        double soTien;
        do {
            System.out.print("Nhap so tien (d): ");
            soTien = scanner.nextDouble();
            scanner.nextLine();
            if (!validator.kiemTraSoTien(soTien)) {
                System.out.println("So tien phai lon hon 0!");
            }
        } while (!validator.kiemTraSoTien(soTien));

        menuView.hienThiDanhMuc(DanhMuc.DANH_MUC_MAC_DINH);
        System.out.print("Chon danh muc (1-" + DanhMuc.DANH_MUC_MAC_DINH.size() + "): ");
        int chonDanhMuc = scanner.nextInt();
        scanner.nextLine();

        String danhMuc;
        if (chonDanhMuc >= 1 && chonDanhMuc <= DanhMuc.DANH_MUC_MAC_DINH.size()) {
            danhMuc = DanhMuc.DANH_MUC_MAC_DINH.get(chonDanhMuc - 1).getTenDanhMuc();
        } else {
            System.out.print("Nhap ten danh muc khac: ");
            danhMuc = scanner.nextLine();
        }

        System.out.print("Nhap mo ta: ");
        String moTa = scanner.nextLine();

        System.out.print("Phuong thuc thanh toan (Tien mat/The/Vi dien tu): ");
        String phuongThuc = scanner.nextLine();

        System.out.print("Ghi chu (Enter de bo qua): ");
        String ghiChu = scanner.nextLine();

        GiaoDich gd = new GiaoDich(soTien, danhMuc, moTa, phuongThuc);
        if (!ghiChu.isEmpty()) {
            gd.setGhiChu(ghiChu);
        }

        danhSachGiaoDich.add(gd);
        menuView.inThongBao("Da them giao dich thanh cong!", "success");
    }

    public void xemTatCaGiaoDich() {
        giaoDienView.hienThiDanhSachGiaoDich(danhSachGiaoDich);
    }

    public void xemGiaoDichTheoDanhMuc() {
        if (danhSachGiaoDich.isEmpty()) {
            menuView.inThongBao("Chua co giao dich nao!", "warning");
            return;
        }

        System.out.println("\nCHI TIEU THEO DANH MUC");
        System.out.println("-".repeat(50));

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
                System.out.printf("%-15s: %3d gd | %,.0fd\n",
                        dm.getTenDanhMuc(), dem, tong);
            }
        }
    }

    public void xoaGiaoDich() {
        if (danhSachGiaoDich.isEmpty()) {
            menuView.inThongBao("Chua co giao dich nao!", "warning");
            return;
        }

        xemTatCaGiaoDich();
        System.out.print("\nNhap ID giao dich can xoa (0 de huy): ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (id == 0) {
            menuView.inThongBao("Da huy thao tac.", "info");
            return;
        }

        GiaoDich gdCanXoa = timGiaoDichTheoId(id);
        if (gdCanXoa != null) {
            danhSachGiaoDich.remove(gdCanXoa);
            menuView.inThongBao("Da xoa giao dich ID: " + id, "success");
        } else {
            menuView.inThongBao("Khong tim thay giao dich ID: " + id, "error");
        }
    }

    public void suaGiaoDich() {
        if (danhSachGiaoDich.isEmpty()) {
            menuView.inThongBao("Chua co giao dich nao!", "warning");
            return;
        }

        xemTatCaGiaoDich();
        System.out.print("\nNhap ID giao dich can sua (0 de huy): ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (id == 0) {
            menuView.inThongBao("Da huy thao tac.", "info");
            return;
        }

        GiaoDich gdCanSua = timGiaoDichTheoId(id);
        if (gdCanSua == null) {
            menuView.inThongBao("Khong tim thay giao dich ID: " + id, "error");
            return;
        }

        giaoDienView.hienThiChiTietGiaoDich(gdCanSua);
        System.out.println("\nSUA THONG TIN (Enter de giu nguyen)");

        System.out.print("So tien moi (" + String.format("%,.0fd", gdCanSua.getSoTien()) + "): ");
        String input = scanner.nextLine();
        if (!input.isEmpty()) {
            try {
                double soTienMoi = Double.parseDouble(input);
                if (validator.kiemTraSoTien(soTienMoi)) {
                    gdCanSua.setSoTien(soTienMoi);
                }
            } catch (NumberFormatException e) {
                System.out.println("So tien khong hop le, giu nguyen gia tri cu.");
            }
        }

        System.out.print("Mo ta moi (" + gdCanSua.getMoTa() + "): ");
        input = scanner.nextLine();
        if (!input.isEmpty()) {
            gdCanSua.setMoTa(input);
        }

        menuView.inThongBao("Da cap nhat giao dich!", "success");
    }

    public void timKiemGiaoDich() {
        if (danhSachGiaoDich.isEmpty()) {
            menuView.inThongBao("Chua co giao dich nao!", "warning");
            return;
        }

        System.out.println("\nTIM KIEM GIAO DICH");
        System.out.println("1. Tim theo mo ta");
        System.out.println("2. Tim theo danh muc");
        System.out.println("3. Tim theo khoang tien");
        System.out.print("Chon cach tim: ");
        int luaChon = scanner.nextInt();
        scanner.nextLine();

        List<GiaoDich> ketQua = new ArrayList<>();

        switch (luaChon) {
            case 1:
                System.out.print("Nhap tu khoa: ");
                String tuKhoa = scanner.nextLine().toLowerCase();
                for (GiaoDich gd : danhSachGiaoDich) {
                    if (gd.getMoTa().toLowerCase().contains(tuKhoa)) {
                        ketQua.add(gd);
                    }
                }
                break;
            case 2:
                System.out.print("Nhap ten danh muc: ");
                String danhMuc = scanner.nextLine();
                for (GiaoDich gd : danhSachGiaoDich) {
                    if (gd.getDanhMuc().equalsIgnoreCase(danhMuc)) {
                        ketQua.add(gd);
                    }
                }
                break;
            case 3:
                System.out.print("Nhap so tien tu: ");
                double tu = scanner.nextDouble();
                System.out.print("Nhap so tien den: ");
                double den = scanner.nextDouble();
                scanner.nextLine();
                for (GiaoDich gd : danhSachGiaoDich) {
                    if (gd.getSoTien() >= tu && gd.getSoTien() <= den) {
                        ketQua.add(gd);
                    }
                }
                break;
            default:
                menuView.inThongBao("Lua chon khong hop le!", "error");
                return;
        }

        if (ketQua.isEmpty()) {
            menuView.inThongBao("Khong tim thay ket qua phu hop!", "info");
        } else {
            menuView.inThongBao("Tim thay " + ketQua.size() + " ket qua:", "info");
            giaoDienView.hienThiDanhSachGiaoDich(ketQua);
        }
    }

    public void locGiaoDichTheoNgay() {
        if (danhSachGiaoDich.isEmpty()) {
            menuView.inThongBao("Chua co giao dich nao!", "warning");
            return;
        }

        System.out.println("\nLOC GIAO DICH THEO NGAY");
        System.out.println("1. Hom nay");
        System.out.println("2. 7 ngay gan nhat");
        System.out.println("3. Thang nay");
        System.out.println("4. Tuy chon ngay");
        System.out.print("Chon: ");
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
                System.out.print("Nhap ngay bat dau (dd/MM/yyyy): ");
                ngayBatDau = DateUtils.parseDate(scanner.nextLine());
                System.out.print("Nhap ngay ket thuc (dd/MM/yyyy): ");
                ngayKetThuc = DateUtils.parseDate(scanner.nextLine());
                if (ngayKetThuc != null) {
                    ngayKetThuc = DateUtils.getEndOfDay(ngayKetThuc);
                }
                break;
            default:
                menuView.inThongBao("Lua chon khong hop le!", "error");
                return;
        }

        if (ngayBatDau == null || ngayKetThuc == null) {
            menuView.inThongBao("Ngay khong hop le!", "error");
            return;
        }

        List<GiaoDich> ketQua = new ArrayList<>();
        for (GiaoDich gd : danhSachGiaoDich) {
            Date ngay = gd.getNgayTao();
            if (!ngay.before(ngayBatDau) && !ngay.after(ngayKetThuc)) {
                ketQua.add(gd);
            }
        }

        if (ketQua.isEmpty()) {
            menuView.inThongBao("Khong co giao dich trong khoang thoi gian nay!", "info");
        } else {
            menuView.inThongBao("Co " + ketQua.size() + " giao dich:", "info");
            giaoDienView.hienThiDanhSachGiaoDich(ketQua);
        }
    }

    public void datNganSach() {
        System.out.println("\nDAT NGAN SACH CHO DANH MUC");
        menuView.hienThiDanhMuc(DanhMuc.DANH_MUC_MAC_DINH);

        System.out.print("Chon danh muc (1-" + DanhMuc.DANH_MUC_MAC_DINH.size() + "): ");
        int chon = scanner.nextInt();
        scanner.nextLine();

        if (chon >= 1 && chon <= DanhMuc.DANH_MUC_MAC_DINH.size()) {
            DanhMuc dm = DanhMuc.DANH_MUC_MAC_DINH.get(chon - 1);
            System.out.print("Nhap ngan sach cho " + dm.getTenDanhMuc() + ": ");
            double nganSach = scanner.nextDouble();
            scanner.nextLine();
            dm.setNganSach(nganSach);
            menuView.inThongBao("Da dat ngan sach thanh cong!", "success");
        } else {
            menuView.inThongBao("Lua chon khong hop le!", "error");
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