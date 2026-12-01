package HeDieuHanh;

public class HeDieuHanhThuongMai extends HeDieuHanh {
    private Double giaBan;
    private int thoiHanBanQuyen;

    public HeDieuHanhThuongMai() {
    }

    public HeDieuHanhThuongMai(String maHDH, String tenHDH, String phienBan, String kienTruc, String nhaPhatTrien, Double giaBan, int thoiHanBanQuyen) {
        super(maHDH, tenHDH, phienBan, kienTruc, nhaPhatTrien);
        this.giaBan = giaBan;
        this.thoiHanBanQuyen = thoiHanBanQuyen;
    }

    public Double getGiaBan() {
        return giaBan;
    }

    public int getThoiHanBanQuyen() {
        return thoiHanBanQuyen;
    }

    public void setGiaBan(Double giaBan) {
        this.giaBan = giaBan;
    }

    public void setThoiHanBanQuyen(int thoiHanBanQuyen) {
        this.thoiHanBanQuyen = thoiHanBanQuyen;
    }
    
    @Override
    public String getLoaiHeDieuHanh() {
        return "Hệ điều hành thương mại";
    }

    @Override
    public String hienThiThongTin() {
        return String.format("[%s] %s | Giá bán: %.0f VNĐ | Thời hạn bản quyền: %d năm",
                getLoaiHeDieuHanh(), super.hienThiThongTin(), giaBan, thoiHanBanQuyen);
    }
}
