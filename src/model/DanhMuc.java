// model/DanhMuc.java
package model;

import java.util.ArrayList;
import java.util.List;

public class DanhMuc {
    private String tenDanhMuc;
    private String moTa;
    private String icon;
    private double nganSach;
    private List<String> cacGiaoDichLienQuan;

    // Danh sách danh mục mặc định
    public static final List<DanhMuc> DANH_MUC_MAC_DINH = new ArrayList<>();

    static {
        DANH_MUC_MAC_DINH.add(new DanhMuc("Ăn uống", "Chi phí cho đồ ăn, nhà hàng", "🍜", 3000000));
        DANH_MUC_MAC_DINH.add(new DanhMuc("Di chuyển", "Xăng xe, taxi, bus", "🚗", 1000000));
        DANH_MUC_MAC_DINH.add(new DanhMuc("Mua sắm", "Quần áo, đồ dùng", "🛍️", 2000000));
        DANH_MUC_MAC_DINH.add(new DanhMuc("Giải trí", "Xem phim, du lịch", "🎮", 1500000));
        DANH_MUC_MAC_DINH.add(new DanhMuc("Hóa đơn", "Điện, nước, internet", "📄", 2000000));
        DANH_MUC_MAC_DINH.add(new DanhMuc("Sức khỏe", "Thuốc men, khám bệnh", "💊", 1000000));
        DANH_MUC_MAC_DINH.add(new DanhMuc("Giáo dục", "Học phí, sách vở", "📚", 2000000));
        DANH_MUC_MAC_DINH.add(new DanhMuc("Khác", "Chi phí khác", "📦", 500000));
    }

    public DanhMuc(String tenDanhMuc, String moTa, String icon, double nganSach) {
        this.tenDanhMuc = tenDanhMuc;
        this.moTa = moTa;
        this.icon = icon;
        this.nganSach = nganSach;
        this.cacGiaoDichLienQuan = new ArrayList<>();
    }

    // Getters và Setters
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
        return icon + " " + tenDanhMuc + " (Ngân sách: " + String.format("%,.0f₫", nganSach) + ")";
    }
}