package bai8_canbogiaovien;

import javax.swing.*;

public class Nguoi_121 {
    String hoTen_121;
    String ngaySinh_121;
    String queQuan_121;

    public void nhapThongTin_121() {
        hoTen_121 = JOptionPane.showInputDialog("Nhap ho ten: ");
        ngaySinh_121 = JOptionPane.showInputDialog("Nhap ngay sinh (dd/MM/yyyy): ");
        queQuan_121 = JOptionPane.showInputDialog("Nhap que quan: ");
    }

    public String hienThiThongTin_121() {
        return "Ho ten: " + hoTen_121 +
                ", Ngay sinh: " + ngaySinh_121 +
                ", Que quan: " + queQuan_121;
    }
}
