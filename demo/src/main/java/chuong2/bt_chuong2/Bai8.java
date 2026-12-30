package main.java.chuong2.bt_chuong2;

public class Bai8 {

    static class SanPham {
        String tenSp;
        double donGia;
        double giamGia;

        // Constructor 3 tham so
        public SanPham(String tenSp, double donGia,double giamGia) {
            this.tenSp = tenSp;
            this.donGia = donGia;
            this.giamGia = giamGia;
        }

        // Constructor 2 tham so
        public SanPham(String tenSp, double donGia) {
            this(tenSp, donGia, 0);
        }

        private double getThueNhapKhau() {
            return donGia * 0.10;
        }

        public void xuat() {
            System.out.println("Ten san pham: " + tenSp);
            System.out.println("Don gia: " + donGia);
            System.out.println("Giam gia: " + giamGia);
            System.out.println("Thue nhap khau: " + getThueNhapKhau());
        }
    }

    public static void main(String[] args) {

        // San pham co giam gia
        SanPham sp1 = new SanPham(
                "Laptop",
                20000000,
                1000000
        );

        // San pham khong giam gia
        SanPham sp2 = new SanPham(
                "Chuot",
                500000
        );

        System.out.println("=== SAN PHAM 1 ===");
        sp1.xuat();

        System.out.println("\n=== SAN PHAM 2 ===");
        sp2.xuat();
    }
}