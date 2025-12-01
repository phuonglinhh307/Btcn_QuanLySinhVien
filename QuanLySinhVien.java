import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
public class QuanLySinhVien implements IQuanLy, IReadWrite {
    private ArrayList<SinhVien> ds = new ArrayList<>();
    public void themSinhVien(SinhVien sv) {
        ds.add(sv);
        System.out.println("Them sinh vien thanh cong");
    }
    public SinhVien timKiemSinhVien(String maSV) {
        for (SinhVien sv : ds) {
            if (sv.getMaSV().equalsIgnoreCase(maSV)) {
                return sv;
            }
        }
        return null;
    }
    public void xoaSinhVien(String maSV) {
        SinhVien sv = timKiemSinhVien(maSV);
        if (sv != null) {
            ds.remove(sv);
            System.out.println("Xoa thanh cong");
        } else {
            System.out.println("Khong tim thay sinh vien");
        }
    }
    public void capNhatSinhVien(String maSV, SinhVien svMoi) {
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).getMaSV().equalsIgnoreCase(maSV)) {
                ds.set(i, svMoi);
                System.out.println("Cap nhat thanh cong");
                return;
            }
        }
        System.out.println("Khong tim thay sinh vien");
    }
    public void hienThiDanhSach() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong");
            return;
        }
        for (SinhVien sv : ds) {
            sv.hienThiThongTin();
        }
    }
    public double tinhDTBChung() {
        if (ds.isEmpty()) return 0;

        double tong = 0;
        int dem = 0;

        for (SinhVien sv : ds) {
            tong += sv.tinhDiemTrungBinh();
            dem++;
        }

        return tong / dem;
    }
    public void sapXepTheoTen() {
        Collections.sort(ds, new Comparator<SinhVien>() {
            @Override
            public int compare(SinhVien o1, SinhVien o2) {
                return o1.getHoTen().compareToIgnoreCase(o2.getHoTen());
            }
        });

        System.out.println("=== Danh sach sau khi sap xep theo ten ===");
        hienThiDanhSach();
    }
    public void sapXepTheoDiem() {
        Collections.sort(ds, new Comparator<SinhVien>() {
            @Override
            public int compare(SinhVien o1, SinhVien o2) {
                return Double.compare(o2.tinhDiemTrungBinh(), o1.tinhDiemTrungBinh());
            }
        });

        System.out.println("=== Danh sach sau khi sap xep theo diem ===");
        hienThiDanhSach();
    }
    public ArrayList<SinhVien> getDanhSach() {
        return ds;
    }
    @Override
    public void readData() { 
    }
    @Override
    public void writeData() {
    }
}
