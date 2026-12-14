package HeDieuHanh;

import java.io.IOException;

public interface IManagement {
    void taoDanhSachMau();
    void themVaoDanhSach(HeDieuHanh hdh) throws IllegalArgumentException;
    boolean xoaKhoiDanhSach(String maHDH);
    void inDanhSach();

    void ghiFileVanBan(String tenFile) throws IOException;
    void taiFileVanBan(String tenFile) throws IOException, IllegalArgumentException;

    void ghiFileNhiPhan(String tenFile) throws IOException;
    void taiFileNhiPhan(String tenFile) throws IOException, IllegalArgumentException;
}
