// model/NguoiDung.java
package model;

import java.util.ArrayList;
import java.util.List;

public class NguoiDung {
    private String ten;
    private String email;
    private String matKhau;
    private double thuNhapHangThang;
    private double soDuHienTai;
    private List<ViTien> danhSachVi;
    private List<MucTieuTietKiem> mucTieuTietKiem;

    public NguoiDung(String ten, String email, String matKhau, double thuNhapHangThang) {
        this.ten = ten;
        this.email = email;
        this.matKhau = matKhau;
        this.thuNhapHangThang = thuNhapHangThang;
        this.soDuHienTai = thuNhapHangThang;
        this.danhSachVi = new ArrayList<>();
        this.mucTieuTietKiem = new ArrayList<>();

        // Tạo ví mặc định
        danhSachVi.add(new ViTien("Ví chính", "Tiền mặt", thuNhapHangThang));
    }

    // Getters và Setters
    public String getTen() { return ten; }
    public void setTen(String ten) { this.ten = ten; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMatKhau() { return matKhau; }
    public void setMatKhau(String matKhau) { this.matKhau = matKhau; }

    public double getThuNhapHangThang() { return thuNhapHangThang; }
    public void setThuNhapHangThang(double thuNhapHangThang) {
        this.thuNhapHangThang = thuNhapHangThang;
    }

    public double getSoDuHienTai() { return soDuHienTai; }
    public void setSoDuHienTai(double soDuHienTai) { this.soDuHienTai = soDuHienTai; }

    public List<ViTien> getDanhSachVi() { return danhSachVi; }
    public List<MucTieuTietKiem> getMucTieuTietKiem() { return mucTieuTietKiem; }

    public void themViTien(ViTien vi) {
        danhSachVi.add(vi);
    }

    public void themMucTieu(MucTieuTietKiem mucTieu) {
        mucTieuTietKiem.add(mucTieu);
    }

    // Lớp con cho mục tiêu tiết kiệm
    public static class MucTieuTietKiem {
        private String tenMucTieu;
        private double soTienCan;
        private double soTienDaCo;
        private String hanHoanThanh;

        public MucTieuTietKiem(String tenMucTieu, double soTienCan, String hanHoanThanh) {
            this.tenMucTieu = tenMucTieu;
            this.soTienCan = soTienCan;
            this.soTienDaCo = 0;
            this.hanHoanThanh = hanHoanThanh;
        }

        // Getters và Setters
        public String getTenMucTieu() { return tenMucTieu; }
        public double getSoTienCan() { return soTienCan; }
        public double getSoTienDaCo() { return soTienDaCo; }
        public void setSoTienDaCo(double soTienDaCo) { this.soTienDaCo = soTienDaCo; }
        public String getHanHoanThanh() { return hanHoanThanh; }

        public double getPhanTramHoanThanh() {
            return (soTienDaCo / soTienCan) * 100;
        }
    }
}