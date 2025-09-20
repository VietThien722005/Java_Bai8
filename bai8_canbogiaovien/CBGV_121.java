package bai8_canbogiaovien;

import javax.swing.*;

public class CBGV_121 extends Nguoi_121 {
    double luongCung_121;
    double thuong_121;
    double phat_121;
    double luongThucLinh_121;

    public void nhapThongTinCB_121() {
        super.nhapThongTin_121();
        luongCung_121 = Double.parseDouble(JOptionPane.showInputDialog("Nhap luong cung: "));
        thuong_121 = Double.parseDouble(JOptionPane.showInputDialog("Nhap tien thuong: "));
        phat_121 = Double.parseDouble(JOptionPane.showInputDialog("Nhap tien phat: "));
        tinhLuongThucLinh_121();
    }

    public void tinhLuongThucLinh_121() {
        luongThucLinh_121 = luongCung_121 + thuong_121 - phat_121;
    }

    @Override
    public String hienThiThongTin_121() {
        return super.hienThiThongTin_121() +
                ", Luong cung: " + luongCung_121 +
                ", Thuong: " + thuong_121 +
                ", Phat: " + phat_121 +
                ", Luong thuc linh: " + luongThucLinh_121;
    }
}
