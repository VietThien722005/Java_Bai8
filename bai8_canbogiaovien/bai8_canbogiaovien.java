package bai8_canbogiaovien;

import javax.swing.*;
import java.util.ArrayList;

public class bai8_canbogiaovien {
    public static void main(String[] args) {
        ArrayList<CBGV_121> dsCB_121 = new ArrayList<>();

        while (true) {
            String menu = "===== MENU =====\n" +
                    "1. Nhap danh sach can bo giao vien\n" +
                    "2. Hien thi danh sach can bo giao vien\n" +
                    "3. Hien thi danh sach co luong >= 8 trieu\n" +
                    "4. Thoat\n" +
                    "Nhap lua chon: ";

            int chon;
            try {
                chon = Integer.parseInt(JOptionPane.showInputDialog(menu));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Vui long nhap so hop le!");
                continue;
            }

            switch (chon) {
                case 1: {
                    int n = Integer.parseInt(JOptionPane.showInputDialog("Nhap so luong can bo giao vien: "));
                    for (int i = 0; i < n; i++) {
                        JOptionPane.showMessageDialog(null, "Nhap thong tin can bo thu " + (i + 1));
                        CBGV_121 cb = new CBGV_121();
                        cb.nhapThongTinCB_121();
                        dsCB_121.add(cb);
                    }
                    break;
                }
                case 2: {
                    StringBuilder sb = new StringBuilder("=== DANH SACH CAN BO GIAO VIEN ===\n");
                    for (CBGV_121 cb : dsCB_121) {
                        sb.append(cb.hienThiThongTin_121()).append("\n");
                    }
                    JOptionPane.showMessageDialog(null, sb.toString());
                    break;
                }
                case 3: {
                    StringBuilder sb = new StringBuilder("=== DANH SACH CO LUONG >= 8 TRIEU ===\n");
                    for (CBGV_121 cb : dsCB_121) {
                        if (cb.luongThucLinh_121 >= 8000000) {
                            sb.append(cb.hienThiThongTin_121()).append("\n");
                        }
                    }
                    JOptionPane.showMessageDialog(null, sb.toString());
                    break;
                }
                case 4: {
                    JOptionPane.showMessageDialog(null, "Tam biet!");
                    System.exit(0);
                }
                default:
                    JOptionPane.showMessageDialog(null, "Lua chon khong hop le!");
            }
        }
    }
}
