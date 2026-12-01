package HeDieuHanh;

public class HeDieuHanhMaNguonMo extends HeDieuHanh {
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

    public void setMoHinhPT(String moHinhPT) {
        this.moHinhPT = moHinhPT;
    }

    public void setHeThongQuanLyPhienBan(String heThongQuanLyPhienBan) {
        this.heThongQuanLyPhienBan = heThongQuanLyPhienBan;
    }
    
    @Override
    public String getLoaiHeDieuHanh() {
        return "Hệ điều hành mã nguồn mở";
    }
    @Override
    public String hienThiThongTin() {
        return String.format("[%s] %s | Mô hình PT: %s | Quản lý phiên bản: %s",
                getLoaiHeDieuHanh(), super.hienThiThongTin(), moHinhPT, heThongQuanLyPhienBan);
    }
}
