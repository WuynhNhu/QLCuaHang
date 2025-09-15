package CuaHang;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CuaHang cuaHang = new CuaHang();
        Scanner sc = new Scanner(System.in);

        // Thêm sẵn vài sản phẩm mẫu
        cuaHang.themSanPham(new SanPham(1, "Laptop Dell", "Điện tử", 15000000, 5, "Laptop cho sinh viên"));
        cuaHang.themSanPham(new SanPham(2, "iPhone 15", "Điện thoại", 25000000, 3, "Hàng chính hãng"));
        cuaHang.themSanPham(new SanPham(3, "Bàn học", "Nội thất", 2000000, 10, "Bàn gỗ chắc chắn"));

        int choice;
        do {
            System.out.println("\nQUẢN LÝ SẢN PHẨM TRONG CỬA HÀNG");
            System.out.println("1. Cập nhật thông tin sản phẩm");
            System.out.println("2. Hiển thị sản phẩm theo giá");
            System.out.println("3. Hiển thị sản phẩm theo danh mục");
            System.out.println("4. Tính tổng giá trị hàng tồn kho theo danh mục");
            System.out.println("5. Giảm giá cho sản phẩm");
            System.out.println("6. Đặt hàng sản phẩm");
            System.out.println("7. Hiển thị tất cả sản phẩm");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = sc.nextInt();
            sc.nextLine(); // bỏ dòng trống

            switch (choice) {
                case 1:
                    System.out.print("Nhập mã sản phẩm cần cập nhật: ");
                    int maSP = sc.nextInt();
                    System.out.print("Nhập giá mới: ");
                    double giaMoi = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Nhập mô tả mới: ");
                    String moTaMoi = sc.nextLine();
                    cuaHang.capNhatSanPham(maSP, giaMoi, moTaMoi);
                    break;
                case 2:
                    System.out.println("Danh sách sản phẩm theo giá");
                    cuaHang.hienThiSanPhamTheoGia();
                    break;
                case 3:
                    System.out.print("Nhập danh mục cần hiển thị: ");
                    String dm = sc.nextLine();
                    cuaHang.hienThiSanPhamTheoDanhMuc(dm);
                    break;
                case 4:
                    System.out.print("Nhập danh mục cần tính tổng giá trị: ");
                    String dm2 = sc.nextLine();
                    cuaHang.tinhTongGiaTriTungDanhMuc(dm2);
                    break;
                case 5:
                    System.out.print("Nhập mã sản phẩm cần giảm giá: ");
                    int maSPgiam = sc.nextInt();
                    System.out.print("Nhập phần trăm giảm giá: ");
                    double pt = sc.nextDouble();
                    cuaHang.apDungGiamGiaChoSanPham(maSPgiam, pt);
                    break;
                case 6:
                    System.out.print("Nhập mã sản phẩm cần đặt: ");
                    int maSPdat = sc.nextInt();
                    System.out.print("Nhập số lượng muốn mua: ");
                    int sl = sc.nextInt();
                    cuaHang.datHangSanPham(maSPdat, sl);
                    break;
                case 7:
                    System.out.println("Danh sách tất cả sản phẩm");
                    cuaHang.hienThiTatCaSanPham();
                    break;
                case 0:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);

        sc.close();
    }
}
