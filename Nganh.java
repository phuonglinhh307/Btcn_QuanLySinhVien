public class Nganh {
    private String maNganh;
    private String tenNganh;
    private Khoa khoa;

    public Nganh(String maNganh, String tenNganh, Khoa khoa) {
        this.maNganh = maNganh;
        this.tenNganh = tenNganh;
        this.khoa = khoa;
    }

    public String getMaNganh() { return maNganh; }
    public String getTenNganh() { return tenNganh; }

    public Khoa getKhoa() {
        return khoa;
    }

    public void setKhoa(Khoa khoa) {
        this.khoa = khoa;
    }

    @Override
    public String toString() {
        return "Nganh: " + tenNganh +
                " (Ma: " + maNganh + ")" +
                ", Khoa: " + (khoa != null ? khoa.getTenKhoa() : "Chua gan");
    }
}
