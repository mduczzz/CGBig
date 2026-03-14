package model;

import java.util.Date;
import java.text.SimpleDateFormat;

public class GiaoDich {
    private int id;
    private double soTien;
    private String danhMuc;
    private String moTa;
    private Date ngayTao;
    private String phuongThucThanhToan;
    private String ghiChu;
    private static int dem = 0;

    public GiaoDich() {
        this.id = ++dem;
        this.ngayTao = new Date();
    }

    public GiaoDich(double soTien, String danhMuc, String moTa, String phuongThucThanhToan) {
        this.id = ++dem;
        this.soTien = soTien;
        this.danhMuc = danhMuc;
        this.moTa = moTa;
        this.phuongThucThanhToan = phuongThucThanhToan;
        this.ngayTao = new Date();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public double getSoTien() { return soTien; }
    public void setSoTien(double soTien) { this.soTien = soTien; }

    public String getDanhMuc() { return danhMuc; }
    public void setDanhMuc(String danhMuc) { this.danhMuc = danhMuc; }

    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }

    public Date getNgayTao() { return ngayTao; }
    public void setNgayTao(Date ngayTao) { this.ngayTao = ngayTao; }

    public String getPhuongThucThanhToan() { return phuongThucThanhToan; }
    public void setPhuongThucThanhToan(String phuongThucThanhToan) {
        this.phuongThucThanhToan = phuongThucThanhToan;
    }

    public String getGhiChu() { return ghiChu; }
    public void setGhiChu(String ghiChu) { this.ghiChu = ghiChu; }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        return String.format("ID: %d | Ngay: %s | So tien: %,.0fd | Danh muc: %s | Mo ta: %s | TT: %s",
                id, sdf.format(ngayTao), soTien, danhMuc, moTa, phuongThucThanhToan);
    }

    public String toFileString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        return id + ";" + soTien + ";" + danhMuc + ";" + moTa + ";"
                + sdf.format(ngayTao) + ";" + phuongThucThanhToan + ";"
                + (ghiChu != null ? ghiChu : "");
    }

    public static GiaoDich fromFileString(String line) {
        String[] parts = line.split(";", -1);
        GiaoDich gd = new GiaoDich();
        gd.setId(Integer.parseInt(parts[0].trim()));
        gd.setSoTien(Double.parseDouble(parts[1].trim()));
        gd.setDanhMuc(parts[2].trim());
        gd.setMoTa(parts[3].trim());
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            gd.setNgayTao(sdf.parse(parts[4].trim()));
        } catch (Exception e) {
            gd.setNgayTao(new Date());
        }
        gd.setPhuongThucThanhToan(parts[5].trim());
        if (parts.length > 6 && !parts[6].trim().isEmpty()) {
            gd.setGhiChu(parts[6].trim());
        }
        return gd;
    }
}