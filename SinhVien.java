import java.time.LocalDate;
import java.util.ArrayList;
public abstract class SinhVien implements ISinhVien, IDiem {
    protected String maSV;
    protected String hoTen;
    protected LocalDate ngaySinh;
    protected String gioiTinh;
    protected Nganh nganh;

    protected ArrayList<Diem> diemList = new ArrayList<>();

    public SinhVien(String maSV, String hoTen, String ngaySinh,
                    String gioiTinh, Nganh nganh) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.nganh = nganh;
    }

    @Override
    public void themDiem(Diem d) {
        diemList.add(d);
    }

    @Override
    public String getMaSV() {
        return maSV;
    }

    @Override
    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setNgaySinh(String ns) {
        this.ngaySinh = ns;
    }

    public void setGioiTinh(String gt) {
        this.gioiTinh = gt;
    }

    public void setNganh(Nganh ng) {
        this.nganh = ng;
    }

    @Override
    public abstract double tinhDiemTrungBinh();

    @Override
    public abstract void hienThiThongTin();
}
