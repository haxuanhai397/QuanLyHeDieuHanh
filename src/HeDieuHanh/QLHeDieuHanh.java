package HeDieuHanh;

import java.util.ArrayList;
import java.util.List;
import HeDieuHanh.HeDieuHanh;
import HeDieuHanh.HeDieuHanhMaNguonMo;
import HeDieuHanh.HeDieuHanhThuongMai;
import HeDieuHanh.IAction;

public class QLHeDieuHanh {
    public static void main(String[] args) throws Exception {
        System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        
        List<HeDieuHanh> danhSachHDH = new ArrayList<>();

        danhSachHDH.add(new HeDieuHanhMaNguonMo(
                "HDH01", "Ubuntu Desktop", "24.04 LTS", "x86_64", "Canonical",
                "Cộng đồng & Doanh nghiệp tài trợ", "Git"
        ));
        danhSachHDH.add(new HeDieuHanhThuongMai(
                "HDH03", "Windows 11 Pro", "24H2", "x86_64", "Microsoft",
                3490000.0, 10
        ));

        try {
            System.out.println("=== KIỂM TRA TƯƠNG THÍCH & CHI PHÍ (TH2) ===");
            for (HeDieuHanh hdh : danhSachHDH) {
                System.out.println(hdh.hienThiThongTin());
                System.out.println("  - Tương thích x86_64: " + hdh.kiemTraTuongThichKienTruc("x86_64"));

                if (hdh instanceof IAction) {
                    IAction action = (IAction) hdh;
                    System.out.println("  - Có cập nhật: " + action.kiemTraCapNhat());
                    System.out.printf("  - Chi phí 3 năm: %.0f VNĐ%n", action.tinhChiPhiSuDung(3));
                }
            }

            System.out.println("\n=== THỬ TÌNH HUỐNG PHÁT SINH NGOẠI LỆ ===");
            HeDieuHanhThuongMai win = (HeDieuHanhThuongMai) danhSachHDH.get(1);
            System.out.println("Chi phí với -2 năm: " + win.tinhChiPhiSuDung(-2));

        } catch (IllegalArgumentException e) {
            System.out.println("Bắt được ngoại lệ dữ liệu: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Bắt được ngoại lệ khác: " + e.getMessage());
        } finally {
            System.out.println("Hoàn tất thực thi khối kiểm thử TH2 (finally).");
        }
    }
}
