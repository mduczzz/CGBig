package model;

import java.util.ArrayList;
import java.util.List;

public class DanhMuc {
    private String tenDanhMuc;
    private String moTa;
    private String icon;
    private double nganSach;
    private List<String> cacGiaoDichLienQuan;

    public static final List<DanhMuc> DANH_MUC_MAC_DINH = new ArrayList<>();

    static {
        DANH_MUC_MAC_DINH.add(new DanhMuc("An uong",    "Chi phi cho do an, nha hang", "🍜", 3000000));
        DANH_MUC_MAC_DINH.add(new DanhMuc("Di chuyen",  "Xang xe, taxi, bus",          "🚗", 1000000));
        DANH_MUC_MAC_DINH.add(new DanhMuc("Mua sam",    "Quan ao, do dung",            "🛍️", 2000000));
        DANH_MUC_MAC_DINH.add(new DanhMuc("Giai tri",   "Xem phim, du lich",           "🎮", 1500000));
        DANH_MUC_MAC_DINH.add(new DanhMuc("Hoa don",    "Dien, nuoc, internet",        "📄", 2000000));
        DANH_MUC_MAC_DINH.add(new DanhMuc("Suc khoe",   "Thuoc men, kham benh",        "💊", 1000000));
        DANH_MUC_MAC_DINH.add(new DanhMuc("Giao duc",   "Hoc phi, sach vo",            "📚", 2000000));
        DANH_MUC_MAC_DINH.add(new DanhMuc("Khac",       "Chi phi khac",                "📦",  500000));
    }

    public DanhMuc(String tenDanhMuc, String moTa, String icon, double nganSach) {
        this.tenDanhMuc = tenDanhMuc;
        this.moTa = moTa;
        this.icon = icon;
        this.nganSach = nganSach;
        this.cacGiaoDichLienQuan = new ArrayList<>();
    }

    public String getTenDanhMuc() { return tenDanhMuc; }
    public void setTenDanhMuc(String tenDanhMuc) { this.tenDanhMuc = tenDanhMuc; }

    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public double getNganSach() { return nganSach; }
    public void setNganSach(double nganSach) { this.nganSach = nganSach; }

    public List<String> getCacGiaoDichLienQuan() { return cacGiaoDichLienQuan; }

    public void themGiaoDich(String giaoDichId) {
        cacGiaoDichLienQuan.add(giaoDichId);
    }

    @Override
    public String toString() {
        return icon + " " + tenDanhMuc + " (Ngan sach: " + String.format("%,.0fd", nganSach) + ")";
    }
}