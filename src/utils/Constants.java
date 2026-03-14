// utils/Constants.java
package utils;

public class Constants {

    // Các danh mục mặc định
    public static final String[] DANH_MUC = {
            "Ăn uống", "Di chuyển", "Mua sắm", "Giải trí",
            "Hóa đơn", "Sức khỏe", "Giáo dục", "Khác"
    };

    // Phương thức thanh toán
    public static final String[] PHUONG_THUC_THANH_TOAN = {
            "Tiền mặt", "Thẻ tín dụng", "Thẻ ghi nợ", "Ví điện tử", "Chuyển khoản"
    };

    // Loại ví
    public static final String[] LOAI_VI = {
            "Tiền mặt", "Thẻ", "Ví điện tử", "Tài khoản ngân hàng"
    };

    // Định dạng ngày tháng
    public static final String DATE_FORMAT = "dd/MM/yyyy";
    public static final String DATETIME_FORMAT = "dd/MM/yyyy HH:mm";

    // Màu sắc cho terminal (nếu hỗ trợ)
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
}