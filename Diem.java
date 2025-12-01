public class Diem implements IDiem {
    private MonHoc monHoc;
    private double diemQT;
    private double diemGK;
    private double diemCK;
    public Diem(MonHoc monHoc, double diemQT, double diemGK, double diemCK) {
        this.monHoc = monHoc;
        this.diemQT = diemQT;
        this.diemGK = diemGK;
        this.diemCK = diemCK;
    }
    public MonHoc getMonHoc() {
        return monHoc;
    }
    @Override
    public double tinhDiemTrungBinh() {
        return diemQT * 0.2 + diemGK * 0.3 + diemCK * 0.5;
    }
    @Override
    public void hienThiThongTin() {
        System.out.println(monHoc.getTenMon() + " - Diem: " + tinhDiemTrungBinh());
    }
    public double getDiemTongKet() {
        return tinhDiemTrungBinh();
    }
}
