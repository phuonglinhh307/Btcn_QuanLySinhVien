import java.util.ArrayList;

public class Khoa {
    private String maKhoa;
    private String tenKhoa;
    private ArrayList<Nganh> danhSachNganh = new ArrayList<>();

    public Khoa(String maKhoa, String tenKhoa) {
        this.maKhoa = maKhoa;
        this.tenKhoa = tenKhoa;
    }

    public String getMaKhoa() { return maKhoa; }
    public String getTenKhoa() { return tenKhoa; }

    public void themNganh(Nganh n) {
        danhSachNganh.add(n);
    }

    public void hienThi() {
        System.out.println("Khoa: " + tenKhoa);
        for (Nganh n : danhSachNganh) {
            System.out.println("- " + n.getTenNganh());
        }
    }
}
