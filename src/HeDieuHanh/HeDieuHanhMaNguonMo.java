package HeDieuHanh;

public class HeDieuHanhMaNguonMo extends HeDieuHanh implements IAction {
    private String moHinhPT;
    private String heThongQuanLyPhienBan;

    public HeDieuHanhMaNguonMo() {
    }

    public HeDieuHanhMaNguonMo(String maHDH, String tenHDH, String phienBan, String kienTruc, String nhaPhatTrien, String moHinhPT, String heThongQuanLyPhienBan) {
        super(maHDH, tenHDH, phienBan, kienTruc, nhaPhatTrien);
        this.moHinhPT = moHinhPT;
        this.heThongQuanLyPhienBan = heThongQuanLyPhienBan;
    }

    public String getMoHinhPT() {
        return moHinhPT;
    }

    public String getHeThongQuanLyPhienBan() {
        return heThongQuanLyPhienBan;
    }

    public void setMoHinhPT(String moHinhPT) throws IllegalArgumentException {
        if (moHinhPT == null || moHinhPT.trim().isEmpty()) {
            throw new IllegalArgumentException("Mô hình phát triển không được để trống!");
        }
        this.moHinhPT = moHinhPT.trim();
    }

    public void setHeThongQuanLyPhienBan(String heThongQuanLyPhienBan) throws IllegalArgumentException {
        if (heThongQuanLyPhienBan == null || heThongQuanLyPhienBan.trim().isEmpty()) {
            throw new IllegalArgumentException("Hệ thống quản lý phiên bản không được để trống!");
        }
        this.heThongQuanLyPhienBan = heThongQuanLyPhienBan.trim();
    }
    
    @Override
    public String getLoaiHeDieuHanh() {
        return "Hệ điều hành mã nguồn mở";
    }
    
    @Override
    public boolean kiemTraTuongThichKienTruc(String kienTrucYeuCau) throws IllegalArgumentException {
        if (kienTrucYeuCau == null || kienTrucYeuCau.trim().isEmpty()) {
            throw new IllegalArgumentException("Kiến trúc yêu cầu không được để trống!");
        }
        if (this.kienTruc == null) {
            return false;
        }
        return this.kienTruc.equalsIgnoreCase(kienTrucYeuCau.trim());
    }
    
    @Override
    public String hienThiThongTin() {
        return String.format("[%s] %s | Mô hình PT: %s | Quản lý phiên bản: %s",
                getLoaiHeDieuHanh(), super.hienThiThongTin(), moHinhPT, heThongQuanLyPhienBan);
    }
    
    @Override
    public boolean kiemTraCapNhat() {
        return true;
    }

    @Override
    public double tinhChiPhiSuDung(int soNam) throws IllegalArgumentException {
        if (soNam <= 0 || soNam > 50) {
            throw new IllegalArgumentException("Số năm sử dụng phải lớn hơn 0!");
        }
        return 0.0;
    }
}
