package controller;

import model.GiaoDich;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileController {
    private static final String FILE_NAME = "data/giao_dich.txt";

    public void ghiDuLieuRaFile(List<GiaoDich> danhSach) {
        try {
            File directory = new File("data");
            if (!directory.exists()) {
                directory.mkdirs();
            }

            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));
            for (GiaoDich gd : danhSach) {
                bw.write(gd.toFileString());
                bw.newLine();
            }
            bw.close();

            System.out.println("Da luu du lieu vao file.");
        } catch (IOException e) {
            System.out.println("Loi khi ghi file: " + e.getMessage());
        }
    }

    public List<GiaoDich> docDuLieuTuFile() {
        List<GiaoDich> danhSach = new ArrayList<>();

        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                return danhSach;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    GiaoDich gd = GiaoDich.fromFileString(line);
                    danhSach.add(gd);
                }
            }
            br.close();

            System.out.println("Da tai " + danhSach.size() + " giao dich tu file.");
        } catch (IOException e) {
            System.out.println("Loi khi doc file: " + e.getMessage());
        }

        return danhSach;
    }

    public void xuatBaoCao(List<GiaoDich> danhSach) {
        String tenFile = "baocao_" + System.currentTimeMillis() + ".txt";

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile));
            bw.write("=== BAO CAO CHI TIEU ===\n");
            bw.write("Ngay xuat: " + new java.util.Date() + "\n");
            bw.write("Tong so giao dich: " + danhSach.size() + "\n\n");

            double tong = 0;
            for (GiaoDich gd : danhSach) {
                bw.write(gd.toString() + "\n");
                tong += gd.getSoTien();
            }
            bw.write("\nTong chi tieu: " + String.format("%,.0fd", tong) + "\n");
            bw.close();

            System.out.println("Da xuat bao cao ra file: " + tenFile);
        } catch (IOException e) {
            System.out.println("Loi khi xuat bao cao: " + e.getMessage());
        }
    }
}