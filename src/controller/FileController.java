// controller/FileController.java
package controller;

import model.GiaoDich;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileController {
    private static final String FILE_NAME = "data/giao_dich.txt";

    public void ghiDuLieuRaFile(List<GiaoDich> danhSach) {
        try {
            // Tạo thư mục data nếu chưa tồn tại
            File directory = new File("data");
            if (!directory.exists()) {
                directory.mkdirs();
            }

            FileWriter fw = new FileWriter(FILE_NAME);
            BufferedWriter bw = new BufferedWriter(fw);

            for (GiaoDich gd : danhSach) {
                bw.write(gd.toFileString());
                bw.newLine();
            }

            bw.close();
            fw.close();

            System.out.println("✅ Đã lưu dữ liệu vào file!");

        } catch (IOException e) {
            System.out.println("❌ Lỗi khi ghi file: " + e.getMessage());
        }
    }

    public List<GiaoDich> docDuLieuTuFile() {
        List<GiaoDich> danhSach = new ArrayList<>();

        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                return danhSach;
            }

            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    GiaoDich gd = GiaoDich.fromFileString(line);
                    danhSach.add(gd);
                }
            }

            br.close();
            fr.close();

            System.out.println("✅ Đã tải " + danhSach.size() + " giao dịch từ file!");

        } catch (IOException e) {
            System.out.println("❌ Lỗi khi đọc file: " + e.getMessage());
        }

        return danhSach;
    }

    public void xuatBaoCao(List<GiaoDich> danhSach, String dinhDang) {
        String tenFile = "baocao_" + System.currentTimeMillis() + ".txt";

        try {
            FileWriter fw = new FileWriter(tenFile);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("=== BÁO CÁO CHI TIÊU ===\n");
            bw.write("Ngày xuất: " + new java.util.Date() + "\n");
            bw.write("Tổng số giao dịch: " + danhSach.size() + "\n\n");

            double tong = 0;
            for (GiaoDich gd : danhSach) {
                bw.write(gd.toString() + "\n");
                tong += gd.getSoTien();
            }

            bw.write("\nTổng chi tiêu: " + String.format("%,.0f", tong) + "₫\n");

            bw.close();
            fw.close();

            System.out.println("✅ Đã xuất báo cáo ra file: " + tenFile);

        } catch (IOException e) {
            System.out.println("❌ Lỗi khi xuất báo cáo: " + e.getMessage());
        }
    }
}