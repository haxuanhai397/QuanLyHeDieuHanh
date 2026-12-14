package HeDieuHanh;

import java.io.PrintStream;
import java.util.Scanner;

public class MainConsole {
    private static final String FILE_TXT = "danh_sach_hdh.txt";
    private static final String FILE_BIN = "danh_sach_hdh.dat";

    public static void main(String[] args) throws Exception {
        System.setOut(new PrintStream(System.out, true, "UTF-8"));
        Scanner sc = new Scanner(System.in, "UTF-8");
        IManagement ql = new Management();
        ql.taoDanhSachMau();

        while (true) {
            System.out.println("\n=== QUẢN LÝ HỆ ĐIỀU HÀNH ===");
            System.out.println("1. In danh sách");
            System.out.println("2. Thêm HĐH (1: Mã nguồn mở, 2: Thương mại)");
            System.out.println("3. Xóa HĐH theo mã");
            System.out.println("4. Ghi file văn bản (.txt)");
            System.out.println("5. Tải file văn bản (.txt)");
            System.out.println("6. Ghi file nhị phân (.dat)");
            System.out.println("7. Tải file nhị phân (.dat)");
            System.out.println("8. Tạo mới danh sách mẫu");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            String chon = sc.nextLine().trim();
            try {
                switch (chon) {
                    case "1":
                        ql.inDanhSach();
                        break;
                    case "2":
                        nhapVaThem(sc, ql);
                        break;
                    case "3":
                        System.out.print("Nhập mã HĐH cần xóa: ");
                        String maXoa = sc.nextLine();
                        System.out.println(ql.xoaKhoiDanhSach(maXoa) ? "Đã xóa!" : "Không tìm thấy mã!");
                        break;
                    case "4":
                        ql.ghiFileVanBan(FILE_TXT);
                        System.out.println("Đã ghi file văn bản: " + FILE_TXT);
                        break;
                    case "5":
                        ql.taiFileVanBan(FILE_TXT);
                        System.out.println("Đã tải file văn bản: " + FILE_TXT);
                        break;
                    case "6":
                        ql.ghiFileNhiPhan(FILE_BIN);
                        System.out.println("Đã ghi file nhị phân: " + FILE_BIN);
                        break;
                    case "7":
                        ql.taiFileNhiPhan(FILE_BIN);
                        System.out.println("Đã tải file nhị phân: " + FILE_BIN);
                        break;
                    case "8":
                        ql.taoDanhSachMau();
                        System.out.println("Đã tạo lại danh sách mẫu!");
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }

    private static void nhapVaThem(Scanner sc, IManagement ql) {
        System.out.print("Loại (1: Mã nguồn mở, 2: Thương mại): ");
        String loai = sc.nextLine().trim();
        System.out.print("Mã HĐH: ");
        String ma = sc.nextLine();
        System.out.print("Tên HĐH: ");
        String ten = sc.nextLine();
        System.out.print("Phiên bản: ");
        String pb = sc.nextLine();
        System.out.print("Kiến trúc: ");
        String kt = sc.nextLine();
        System.out.print("Nhà phát triển: ");
        String npt = sc.nextLine();

        if ("1".equals(loai)) {
            System.out.print("Mô hình PT: ");
            String mh = sc.nextLine();
            System.out.print("Hệ thống QL phiên bản: ");
            String qlpb = sc.nextLine();
            HeDieuHanhMaNguonMo mnm = new HeDieuHanhMaNguonMo();
            mnm.setMaHDH(ma);
            mnm.setTenHDH(ten);
            mnm.setPhienBan(pb);
            mnm.setKienTruc(kt);
            mnm.setNhaPhatTrien(npt);
            mnm.setMoHinhPT(mh);
            mnm.setHeThongQuanLyPhienBan(qlpb);
            ql.themVaoDanhSach(mnm);
        } else if ("2".equals(loai)) {
            System.out.print("Giá bán: ");
            double gia = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Thời hạn bản quyền (năm): ");
            int han = Integer.parseInt(sc.nextLine().trim());
            HeDieuHanhThuongMai tm = new HeDieuHanhThuongMai();
            tm.setMaHDH(ma);
            tm.setTenHDH(ten);
            tm.setPhienBan(pb);
            tm.setKienTruc(kt);
            tm.setNhaPhatTrien(npt);
            tm.setGiaBan(gia);
            tm.setThoiHanBanQuyen(han);
            ql.themVaoDanhSach(tm);
        } else {
            throw new IllegalArgumentException("Chỉ nhập 1 hoặc 2!");
        }
        System.out.println("Đã thêm thành công!");
    }
}
