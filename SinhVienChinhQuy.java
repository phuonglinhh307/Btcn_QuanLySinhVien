public class SinhVienChinhQuy extends SinhVien {

    private double diemRenLuyen;

    public SinhVienChinhQuy(String maSV, String hoTen, String ngaySinh,
                            String gioiTinh, Nganh nganh, double diemRenLuyen) {
        super(maSV, hoTen, ngaySinh, gioiTinh, nganh);
        this.diemRenLuyen = diemRenLuyen;
    }

    public void setDiemRenLuyen(double d) {
        this.diemRenLuyen = d;
    }

    @Override
    public double tinhDiemTrungBinh() {
        if (diemList.isEmpty()) return 0;
        double tong = 0;
        for (Diem d : diemList) tong += d.getDiemTongKet();
        return tong / diemList.size();
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("----- Sinh vien chinh quy -----");
        System.out.println("Ma SV: " + maSV);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Ngay sinh: " + ngaySinh);
        System.out.println("Gioi tinh: " + gioiTinh);
        System.out.println("Nganh: " + nganh.getTenNganh());
        System.out.println("Diem ren luyen: " + diemRenLuyen);
        System.out.println("Diem TB: " + tinhDiemTrungBinh());
        System.out.println("--------------------------------");
    }
}
