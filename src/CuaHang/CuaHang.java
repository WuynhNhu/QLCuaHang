package CuaHang;


import java.util.*;

public class CuaHang {
    private List<SanPham> danhSachSanPham = new ArrayList<>();

    public void themSanPham(SanPham sanPham) {
        danhSachSanPham.add(sanPham);
    }

    public void capNhatSanPham(int maSP, double giaMoi, String moTaMoi) {
        for (SanPham sp : danhSachSanPham) {
            if (sp.getMaSP() == maSP) {
                sp.setGia(giaMoi);
                sp.setMoTa(moTaMoi);
                System.out.println("Cập nhật thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm!");
    }

    public void hienThiSanPhamTheoGia() {
        danhSachSanPham.stream()
            .sorted(Comparator.comparing(SanPham::getGia))
            .forEach(System.out::println);
    }

    public void hienThiSanPhamTheoDanhMuc(String danhMuc) {
        danhSachSanPham.stream()
            .filter(sp -> sp.getDanhMuc().equalsIgnoreCase(danhMuc))
            .forEach(System.out::println);
    }

    public void tinhTongGiaTriTungDanhMuc(String danhMuc) {
        double tong = danhSachSanPham.stream()
            .filter(sp -> sp.getDanhMuc().equalsIgnoreCase(danhMuc))
            .mapToDouble(SanPham::tinhTongGiaTri)
            .sum();
        System.out.println("Tổng giá trị tồn kho (" + danhMuc + "): " + tong + "đ");
    }

    public void apDungGiamGiaChoSanPham(int maSP, double phanTram) {
        for (SanPham sp : danhSachSanPham) {
            if (sp.getMaSP() == maSP) {
                sp.apDungGiamGia(phanTram);
                System.out.println("Đã giảm giá thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm!");
    }

    public void datHangSanPham(int maSP, int soLuong) {
        for (SanPham sp : danhSachSanPham) {
            if (sp.getMaSP() == maSP) {
                if (sp.getSoLuong() >= soLuong) {
                    double tong = sp.getGia() * soLuong;
                    sp.setSoLuong(sp.getSoLuong() - soLuong);
                    System.out.println("Đặt hàng thành công! Tổng tiền: " + tong + "đ");
                } else {
                    System.out.println("Không đủ hàng trong kho!");
                }
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm!");
    }

    public void hienThiTatCaSanPham() {
        danhSachSanPham.forEach(System.out::println);
    }
}

