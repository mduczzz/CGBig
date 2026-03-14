// model/ViTien.java
package model;

public class ViTien {
    private String tenVi;
    private String loaiVi; // Tiền mặt, Thẻ, Ví điện tử
    private double soDu;
    private String ghiChu;

    public ViTien(String tenVi, String loaiVi, double soDuBanDau) {
        this.tenVi = tenVi;
        this.loaiVi = loaiVi;
        this.soDu = soDuBanDau;
    }

    // Getters và Setters
    public String getTenVi() { return tenVi; }
    public void setTenVi(String tenVi) { this.tenVi = tenVi; }

    public String getLoaiVi() { return loaiVi; }
    public void setLoaiVi(String loaiVi) { this.loaiVi = loaiVi; }

    public double getSoDu() { return soDu; }
    public void setSoDu(double soDu) { this.soDu = soDu; }

    public String getGhiChu() { return ghiChu; }
    public void setGhiChu(String ghiChu) { this.ghiChu = ghiChu; }

    public void napTien(double soTien) {
        this.soDu += soTien;
    }

    public boolean rutTien(double soTien) {
        if (soTien <= soDu) {
            this.soDu -= soTien;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - Số dư: %,.0f₫", tenVi, loaiVi, soDu);
    }
}