import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    public static boolean kiemTraTuoi(String ngaySinh) {
        try {
            DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate ns = LocalDate.parse(ngaySinh, f);
            LocalDate now = LocalDate.now();

            return ns.plusYears(18).isBefore(now) || ns.plusYears(18).isEqual(now);
        } catch (Exception e) {
            return false;
        }
    }
    public static double nhapDiemCheck(Scanner sc, String thongBao, double min, double max) {
        double diem = -1;
        while (true) {
            try {
                System.out.println(thongBao);
                diem = Double.parseDouble(sc.nextLine());
                if (diem >= min && diem <= max) {
                    return diem;
                } else {
                    System.out.println(" Loi: Diem phai nam trong khoang [" + min + " - " + max + "]. Nhap lai!");
                }
            } catch (NumberFormatException e) {
                System.out.println(" Loi: Vui long nhap so, khong nhap chu!");
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuanLySinhVien ql = new QuanLySinhVien();

        int chon;

        do {
            System.out.println("\n========= MENU =========");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Them diem sinh vien");
            System.out.println("3. Xoa sinh vien");
            System.out.println("4. Tim sinh vien");
            System.out.println("5. Cap nhat sinh vien");
            System.out.println("6. Hien thi danh sach");
            System.out.println("7. Sap xep theo ten");
            System.out.println("8. Sap xep theo diem");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");

            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {

                case 1: {
                    System.out.println("Nhap ma khoa: ");
                    String mk = sc.nextLine();
                    System.out.println("Nhap ten khoa: ");
                    String tk = sc.nextLine();
                    Khoa khoa = new Khoa(mk, tk);

                    System.out.println("Nhap ma nganh: ");
                    String mn = sc.nextLine();
                    System.out.println("Nhap ten nganh: ");
                    String tn = sc.nextLine();
                    Nganh nganh = new Nganh(mn, tn, khoa);

                    System.out.println("Chon loai sinh vien:");
                    System.out.println("1. Sinh vien chinh quy");
                    System.out.println("2. Sinh vien tai chuc");
                    int loai = Integer.parseInt(sc.nextLine());

                    if (loai != 1 && loai != 2) {
                        System.out.println("Loai sinh vien khong hop le");
                        break;
                    }

                    System.out.println("Nhap ma SV: ");
                    String ma = sc.nextLine();

                    System.out.println("Nhap ho ten: ");
                    String ten = sc.nextLine();

                    System.out.println("Nhap ngay sinh (dd/MM/yyyy): ");
                    String ns = sc.nextLine();

                    if (!kiemTraTuoi(ns)) {
                        System.out.println("Ngay sinh khong hop le hoac chua du 18 tuoi");
                        break;
                    }

                    System.out.println("Nhap gioi tinh: ");
                    String gt = sc.nextLine();

                    SinhVien sv;

                    if (loai == 1) {
                        System.out.println("Nhap diem ren luyen: ");
                        double drl = Double.parseDouble(sc.nextLine());
                        sv = new SinhVienChinhQuy(ma, ten, ns, gt, nganh, drl);
                    } else {
                        System.out.println("Nhap noi lien ket: ");
                        String nl = sc.nextLine();
                        sv = new SinhVienTaiChuc(ma, ten, ns, gt, nganh, nl);
                    }
                    ql.themSinhVien(sv);
                    System.out.println("Them sinh vien thanh cong");
                    break;
                }

                case 2: {
                    System.out.print("Nhap ma SV: ");
                    String ma = sc.nextLine();
                    SinhVien sv = ql.timKiemSinhVien(ma);

                    if (sv == null) {
                        System.out.println("Khong tim thay");
                        break;
                    }

                    System.out.println("Nhap ma mon: ");
                    String mm = sc.nextLine();
                    System.out.println("Nhap ten mon: ");
                    String tm = sc.nextLine();
                    System.out.println("Nhap so tin chi: ");
                    int stc; 
                    try {
                        stc = Integer.parseInt(sc.nextLine());
                    } catch (Exception e) { stc = 0; }
                    MonHoc mh = new MonHoc(mm, tm, stc);

                    double qt = nhapDiemCheck(sc, "Nhap diem QT (0-10): ", 0, 10);
                    double gk = nhapDiemCheck(sc, "Nhap diem GK (0-10): ", 0, 10);
                    double ck = nhapDiemCheck(sc, "Nhap diem CK (0-10): ", 0, 10);

                    Diem d = new Diem(mh, qt, gk, ck);
                    sv.themDiem(d);

                    System.out.println("Them diem thanh cong");
                    break;
                }

                case 3:
                    System.out.print("Nhap ma SV can xoa: ");
                    ql.xoaSinhVien(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Nhap ma SV tim: ");
                    SinhVien t = ql.timKiemSinhVien(sc.nextLine());
                    if (t == null) System.out.println("Khong tim thay");
                    else t.hienThiThongTin();
                    break;

                case 5:
                    System.out.print("Nhap ma SV cap nhat: ");
                    String ma = sc.nextLine();
                    SinhVien old = ql.timKiemSinhVien(ma);

                    if (old == null) {
                        System.out.println("Khong tim thay");
                        break;
                    }

                    System.out.println("Nhap ten moi: ");
                    old.setHoTen(sc.nextLine());

                    System.out.println("Nhap ngay sinh moi (dd/MM/yyyy): ");
                    String ns2 = sc.nextLine();
                    if (!kiemTraTuoi(ns2)) {
                        System.out.println("Ngay sinh khong hop le hoac chua du 18 tuoi");
                        break;
                    }
                    old.setNgaySinh(ns2);

                    System.out.println("Nhap gioi tinh moi: ");
                    old.setGioiTinh(sc.nextLine());

                    System.out.println("Cap nhat thanh cong");
                    break;

                case 6:
                    ql.hienThiDanhSach();
                    break;

                case 7:
                    ql.sapXepTheoTen();
                    break;

                case 8:
                    ql.sapXepTheoDiem();
                    break;

                case 0:
                    System.out.println("Thoat chuong trinh...");
                    break;

                default:
                    System.out.println("Lua chon khong hop le");
            }

        } while (chon != 0);
    }
}
