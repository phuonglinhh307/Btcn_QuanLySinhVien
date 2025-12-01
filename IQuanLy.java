public interface IQuanLy {
    void themSinhVien(SinhVien sv);
    void xoaSinhVien(String maSV);
    SinhVien timKiemSinhVien(String maSV);
    void capNhatSinhVien(String maSV, SinhVien svMoi);
    double tinhDTBChung();
}
