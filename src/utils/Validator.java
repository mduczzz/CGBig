// utils/Validator.java
package utils;

public class Validator {

    public boolean kiemTraSoTien(double soTien) {
        return soTien > 0;
    }

    public boolean kiemTraEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return email.matches(emailRegex);
    }

    public boolean kiemTraSoDienThoai(String soDienThoai) {
        String phoneRegex = "^(0|\\+84)[0-9]{9}$";
        return soDienThoai.matches(phoneRegex);
    }

    public boolean kiemTraRong(String input) {
        return input != null && !input.trim().isEmpty();
    }

    public boolean kiemTraDoDai(String input, int min, int max) {
        if (input == null) return false;
        int length = input.trim().length();
        return length >= min && length <= max;
    }
}