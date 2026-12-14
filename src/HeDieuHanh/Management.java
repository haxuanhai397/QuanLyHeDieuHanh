package HeDieuHanh;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Management implements IManagement {
    private final List<HeDieuHanh> danhSach;

    public Management() {
        this.danhSach = new ArrayList<>();
    }

    @Override
    public void taoDanhSachMau() {
        danhSach.clear();
        danhSach.add(new HeDieuHanhMaNguonMo(
                "HDH01", "Ubuntu Desktop", "24.04 LTS", "x86_64", "Canonical",
                "Cộng đồng & Doanh nghiệp tài trợ", "Git"
        ));
        danhSach.add(new HeDieuHanhThuongMai(
                "HDH03", "Windows 11 Pro", "24H2", "x86_64", "Microsoft",
                3490000.0, 10
        ));
    }

    @Override
    public void themVaoDanhSach(HeDieuHanh hdh) throws IllegalArgumentException {
        if (hdh == null) {
            throw new IllegalArgumentException("Đối tượng hệ điều hành không được null!");
        }
        if (hdh.getMaHDH() == null || hdh.getMaHDH().trim().isEmpty()) {
            throw new IllegalArgumentException("Mã hệ điều hành không được để trống!");
        }
        String maMoi = hdh.getMaHDH().trim();
        for (HeDieuHanh item : danhSach) {
            if (item.getMaHDH() != null && item.getMaHDH().equalsIgnoreCase(maMoi)) {
                throw new IllegalArgumentException("Mã hệ điều hành đã tồn tại: " + maMoi);
            }
        }
        danhSach.add(hdh);
    }

    @Override
    public boolean xoaKhoiDanhSach(String maHDH) {
        if (maHDH == null || maHDH.trim().isEmpty()) {
            return false;
        }
        String maCanXoa = maHDH.trim();
        return danhSach.removeIf(item -> item.getMaHDH() != null
                && item.getMaHDH().equalsIgnoreCase(maCanXoa));
    }

    @Override
    public void inDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách hệ điều hành hiện đang trống.");
            return;
        }
        for (int i = 0; i < danhSach.size(); i++) {
            System.out.println((i + 1) + ". " + danhSach.get(i).hienThiThongTin());
        }
    }

    @Override
    public void ghiFileVanBan(String tenFile) throws IOException {
        if (tenFile == null || tenFile.trim().isEmpty()) {
            throw new IOException("Tên file văn bản không được để trống!");
        }
        File file = new File(tenFile.trim());
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            for (HeDieuHanh h : danhSach) {
                if (h instanceof HeDieuHanhMaNguonMo) {
                    HeDieuHanhMaNguonMo mnm = (HeDieuHanhMaNguonMo) h;
                    bw.write(String.join("|",
                            "MNM",
                            safe(mnm.getMaHDH()),
                            safe(mnm.getTenHDH()),
                            safe(mnm.getPhienBan()),
                            safe(mnm.getKienTruc()),
                            safe(mnm.getNhaPhatTrien()),
                            safe(mnm.getMoHinhPT()),
                            safe(mnm.getHeThongQuanLyPhienBan())
                    ));
                    bw.newLine();
                } else if (h instanceof HeDieuHanhThuongMai) {
                    HeDieuHanhThuongMai tm = (HeDieuHanhThuongMai) h;
                    bw.write(String.join("|",
                            "TM",
                            safe(tm.getMaHDH()),
                            safe(tm.getTenHDH()),
                            safe(tm.getPhienBan()),
                            safe(tm.getKienTruc()),
                            safe(tm.getNhaPhatTrien()),
                            String.valueOf(tm.getGiaBan()),
                            String.valueOf(tm.getThoiHanBanQuyen())
                    ));
                    bw.newLine();
                }
            }
        }
    }

    @Override
    public void taiFileVanBan(String tenFile) throws IOException, IllegalArgumentException {
        if (tenFile == null || tenFile.trim().isEmpty()) {
            throw new IOException("Tên file văn bản không được để trống!");
        }
        File file = new File(tenFile.trim());
        if (!file.exists()) {
            throw new IOException("Không tìm thấy file: " + file.getAbsolutePath());
        }

        List<HeDieuHanh> ketQua = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            int soDong = 0;
            while ((line = br.readLine()) != null) {
                soDong++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\|", -1);
                String loai = parts[0].trim();

                if ("MNM".equalsIgnoreCase(loai)) {
                    if (parts.length < 8) {
                        throw new IllegalArgumentException("Dòng " + soDong + " thiếu dữ liệu HĐH mã nguồn mở!");
                    }
                    HeDieuHanhMaNguonMo mnm = new HeDieuHanhMaNguonMo();
                    mnm.setMaHDH(parts[1]);
                    mnm.setTenHDH(parts[2]);
                    mnm.setPhienBan(parts[3]);
                    mnm.setKienTruc(parts[4]);
                    mnm.setNhaPhatTrien(parts[5]);
                    mnm.setMoHinhPT(parts[6]);
                    mnm.setHeThongQuanLyPhienBan(parts[7]);
                    ketQua.add(mnm);
                } else if ("TM".equalsIgnoreCase(loai)) {
                    if (parts.length < 8) {
                        throw new IllegalArgumentException("Dòng " + soDong + " thiếu dữ liệu HĐH thương mại!");
                    }
                    double giaBan;
                    int thoiHan;
                    try {
                        giaBan = Double.parseDouble(parts[6].trim());
                        thoiHan = Integer.parseInt(parts[7].trim());
                    } catch (NumberFormatException ex) {
                        throw new IllegalArgumentException("Dòng " + soDong + " có giá bán hoặc thời hạn bản quyền sai định dạng!");
                    }
                    HeDieuHanhThuongMai tm = new HeDieuHanhThuongMai();
                    tm.setMaHDH(parts[1]);
                    tm.setTenHDH(parts[2]);
                    tm.setPhienBan(parts[3]);
                    tm.setKienTruc(parts[4]);
                    tm.setNhaPhatTrien(parts[5]);
                    tm.setGiaBan(giaBan);
                    tm.setThoiHanBanQuyen(thoiHan);
                    ketQua.add(tm);
                } else {
                    throw new IllegalArgumentException("Dòng " + soDong + " có loại HĐH không hợp lệ: " + loai);
                }
            }
        }

        danhSach.clear();
        danhSach.addAll(ketQua);
    }

    @Override
    public void ghiFileNhiPhan(String tenFile) throws IOException {
        if (tenFile == null || tenFile.trim().isEmpty()) {
            throw new IOException("Tên file nhị phân không được để trống!");
        }
        File file = new File(tenFile.trim());
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(new ArrayList<>(danhSach));
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public void taiFileNhiPhan(String tenFile) throws IOException, IllegalArgumentException {
        if (tenFile == null || tenFile.trim().isEmpty()) {
            throw new IOException("Tên file nhị phân không được để trống!");
        }
        File file = new File(tenFile.trim());
        if (!file.exists()) {
            throw new IOException("Không tìm thấy file: " + file.getAbsolutePath());
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = ois.readObject();
            if (!(obj instanceof List<?>)) {
                throw new IllegalArgumentException("Nội dung file nhị phân không phải danh sách hợp lệ!");
            }
            List<HeDieuHanh> docDuoc = new ArrayList<>();
            for (Object item : (List<?>) obj) {
                if (!(item instanceof HeDieuHanh)) {
                    throw new IllegalArgumentException("Phần tử trong file nhị phân không phải HeDieuHanh!");
                }
                docDuoc.add((HeDieuHanh) item);
            }
            danhSach.clear();
            danhSach.addAll(docDuoc);
        } catch (ClassNotFoundException ex) {
            throw new IllegalArgumentException("Không tìm thấy lớp đối tượng khi đọc file nhị phân: " + ex.getMessage());
        }
    }
    
    private String safe(String val) {
        return val == null ? "" : val.replace("|", "/").trim();
    }
}
