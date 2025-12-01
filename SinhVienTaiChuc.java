public class SinhVienTaiChuc extends SinhVien {

    private String noiLienKet;

    public SinhVienTaiChuc(String maSV, String hoTen, String ngaySinh,
                           String gioiTinh, Nganh nganh, String noiLienKet) {
        super(maSV, hoTen, ngaySinh, gioiTinh, nganh);
        this.noiLienKet = noiLienKet;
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
        System.out.println("----- Sinh vien tai chuc -----");
        System.out.println("Ma SV: " + maSV);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Ngay sinh: " + ngaySinh);
        System.out.println("Gioi tinh: " + gioiTinh);
        System.out.println("Noi lien ket: " + noiLienKet);
        System.out.println("Nganh: " + nganh.getTenNganh());
        System.out.println("Diem TB: " + tinhDiemTrungBinh());
        System.out.println("--------------------------------");
    }
}
