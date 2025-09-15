package CuaHang;

public class SanPham {
    private int maSP;
    private String tenSP;
    private String danhMuc;
    private double gia;
    private int soLuong;
    private String moTa;

    public SanPham(int maSP, String tenSP, String danhMuc, double gia, int soLuong, String moTa) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.danhMuc = danhMuc;
        this.gia = gia;
        this.soLuong = soLuong;
        this.moTa = moTa;
    }

    public int getMaSP() { return maSP; }
    public String getTenSP() { return tenSP; }
    public String getDanhMuc() { return danhMuc; }
    public double getGia() { return gia; }
    public int getSoLuong() { return soLuong; }
    public String getMoTa() { return moTa; }

    public void setGia(double gia) { this.gia = gia; }
    public void setMoTa(String moTa) { this.moTa = moTa; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public void apDungGiamGia(double phanTram) {
        gia = gia - (gia * phanTram / 100);
    }

    public double tinhTongGiaTri() {
        return gia * soLuong;
    }

    @Override
    public String toString() {
        return "[" + maSP + "] " + tenSP + " - " + danhMuc + " - " + gia + "đ - SL: " + soLuong + " - " + moTa;
    }
}

