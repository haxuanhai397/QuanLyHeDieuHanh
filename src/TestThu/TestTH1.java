package TestThu;

import java.util.ArrayList;
import java.util.List;
import HeDieuHanh.HeDieuHanh;
import HeDieuHanh.HeDieuHanhMaNguonMo;
import HeDieuHanh.HeDieuHanhThuongMai;

public class TestTH1 {
    public static void main(String[] args) throws Exception {
        System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        
        List<HeDieuHanh> danhSachHDH = new ArrayList<>();

        danhSachHDH.add(new HeDieuHanhMaNguonMo(
                "HDH01", "Ubuntu Desktop", "24.04 LTS", "x86_64", "Canonical",
                "Cộng đồng & Doanh nghiệp tài trợ", "Git"
        ));

        danhSachHDH.add(new HeDieuHanhMaNguonMo(
                "HDH02", "Fedora Workstation", "41", "x86_64", "Red Hat / Cộng đồng",
                "Cộng đồng mở", "Git"
        ));

        danhSachHDH.add(new HeDieuHanhThuongMai(
                "HDH03", "Windows 11 Pro", "24H2", "x86_64", "Microsoft",
                3490000.0, 10
        ));

        danhSachHDH.add(new HeDieuHanhThuongMai(
                "HDH04", "macOS Sequoia", "15", "ARM64", "Apple",
                0.0, 5
        ));

        System.out.println("=== DANH SÁCH HỆ ĐIỀU HÀNH (TH1) ===");
        for (HeDieuHanh hdh : danhSachHDH) {
            System.out.println(hdh.hienThiThongTin());
        }
    }
}
