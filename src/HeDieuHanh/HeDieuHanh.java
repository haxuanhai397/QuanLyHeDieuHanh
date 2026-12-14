package HeDieuHanh;

import java.io.Serializable;

public abstract class HeDieuHanh implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String maHDH;
    protected String tenHDH;
    protected String phienBan;
    protected String kienTruc;
    protected String nhaPhatTrien;

    public HeDieuHanh() {
    }
    
    public HeDieuHanh(String maHDH, String tenHDH, String phienBan, String kienTruc, String nhaPhatTrien) {
        this.maHDH = maHDH;
        this.tenHDH = tenHDH;
        this.phienBan = phienBan;
        this.kienTruc = kienTruc;
        this.nhaPhatTrien = nhaPhatTrien;
    }

    public String getMaHDH() {
        return maHDH;
    }

    public String getTenHDH() {
        return tenHDH;
    }

    public String getPhienBan() {
        return phienBan;
    }

    public String getKienTruc() {
        return kienTruc;
    }

    public String getNhaPhatTrien() {
        return nhaPhatTrien;
    }

    public void setMaHDH(String maHDH) throws IllegalArgumentException {
        if (maHDH == null || maHDH.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã hệ điều hành không được để trống!");
        }
        this.maHDH = maHDH.trim();
    }

    public void setTenHDH(String tenHDH) throws IllegalArgumentException {
        if (tenHDH == null || tenHDH.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên hệ điều hành không được để trống!");
        }
        this.tenHDH = tenHDH.trim();
    }

    public void setPhienBan(String phienBan) throws IllegalArgumentException {
        if (phienBan == null || phienBan.trim().isEmpty()) {
            throw new IllegalArgumentException("Phiên bản hệ điều hành không được để trống!");
        }
        this.phienBan = phienBan.trim();
    }

    public void setKienTruc(String kienTruc) throws IllegalArgumentException {
        if (kienTruc == null || kienTruc.trim().isEmpty()) {
            throw new IllegalArgumentException("Kiến trúc hệ điều hành không được để trống!");
        }
        this.kienTruc = kienTruc.trim();
    }
    public void setNhaPhatTrien(String nhaPhatTrien) throws IllegalArgumentException {
        if (nhaPhatTrien == null || nhaPhatTrien.trim().isEmpty()) {
            throw new IllegalArgumentException("Nhà phát triển hệ điều hành không được để trống!");
        }
        this.nhaPhatTrien = nhaPhatTrien.trim();
    }
   
    
    public abstract String getLoaiHeDieuHanh();
    
    public abstract boolean kiemTraTuongThichKienTruc(String kienTrucYeuCau) throws IllegalArgumentException;
    
    public abstract double tinhChiPhiSuDung(int soNam) throws IllegalArgumentException;
    
    public String hienThiThongTin() {
        return String.format("Mã: %s | Tên: %s (%s) | Kiến trúc: %s | Hãng: %s",
                maHDH, tenHDH, phienBan, kienTruc, nhaPhatTrien);
    }

    @Override
    public String toString() {
        return hienThiThongTin();
    }
}
