package HeDieuHanh;

public class HeDieuHanhThuongMai extends HeDieuHanh implements IAction {
    private double giaBan;
    private int thoiHanBanQuyen;

    public HeDieuHanhThuongMai() {
    }

    public HeDieuHanhThuongMai(String maHDH, String tenHDH, String phienBan, String kienTruc, String nhaPhatTrien, double giaBan, int thoiHanBanQuyen) {
        super(maHDH, tenHDH, phienBan, kienTruc, nhaPhatTrien);
        this.giaBan = giaBan;
        this.thoiHanBanQuyen = thoiHanBanQuyen;
    }

    public double getGiaBan() {
        return giaBan;
    }

    public int getThoiHanBanQuyen() {
        return thoiHanBanQuyen;
    }

    public void setGiaBan(double giaBan) throws IllegalArgumentException {
        if (giaBan < 0) {
            throw new IllegalArgumentException("Giá bán không được nhỏ hơn 0!");
        }
        this.giaBan = giaBan;
    }

    public void setThoiHanBanQuyen(int thoiHanBanQuyen) throws IllegalArgumentException {
        if (thoiHanBanQuyen < 0) {
            throw new IllegalArgumentException("Thời hạn bản quyền không được nhỏ hơn 0!");
        }
        this.thoiHanBanQuyen = thoiHanBanQuyen;
    }
    
    @Override
    public String getLoaiHeDieuHanh() {
        return "Hệ điều hành thương mại";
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
        return String.format("[%s] %s | Giá bán: %.0f VNĐ | Thời hạn bản quyền: %d năm",
                getLoaiHeDieuHanh(), super.hienThiThongTin(), giaBan, thoiHanBanQuyen);
    }
    
    @Override
    public boolean kiemTraCapNhat() {
        return thoiHanBanQuyen > 0;
    }

    @Override
    public double tinhChiPhiSuDung(int soNam) throws IllegalArgumentException {
        if (soNam <= 0) {
            throw new IllegalArgumentException("Số năm sử dụng phải lớn hơn 0!");
        }
        if (thoiHanBanQuyen > 0 && soNam > thoiHanBanQuyen) {
            throw new IllegalArgumentException(
                    "Số năm sử dụng (" + soNam + ") vượt quá thời hạn bản quyền (" + thoiHanBanQuyen + " năm)!"
            );
        }
        return giaBan * soNam;
    }
}
