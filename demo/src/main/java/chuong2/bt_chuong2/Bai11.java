package main.java.chuong2.bt_chuong2;

public class Bai11 {
    static class SanPham {
        private String maSanPham;
        private String tenSanPham;
        private double donGia;
        private int soLuongTonKho;

        // Constructor khong tham so
        public SanPham() {
            maSanPham = "";
            tenSanPham = "";
            donGia = 0;
            soLuongTonKho = 0;
        }

        // Constructor day du
        public SanPham(String maSanPham, String tenSanPham, double donGia, int soLuongTonKho) {

            this.maSanPham = maSanPham;
            this.tenSanPham = tenSanPham;
            setDonGia(donGia);
            setSoLuongTonKho(soLuongTonKho);
        }

        public String getMaSanPham() {
            return maSanPham;
        }

        public String getTenSanPham() {
            return tenSanPham;
        }

        public double getDonGia() {
            return donGia;
        }

        public int getSoLuongTonKho() {
            return soLuongTonKho;
        }

        public void setMaSanPham(String maSanPham) {
            this.maSanPham = maSanPham;
        }

        public void setTenSanPham(String tenSanPham) {
            this.tenSanPham = tenSanPham;
        }

        public void setDonGia(double donGia) {

            if (donGia > 0) {
                this.donGia = donGia;
            } else {
                System.out.println("Don gia phai lon hon 0");
            }
        }

        public void setSoLuongTonKho(int soLuongTonKho) {

            if (soLuongTonKho >= 0) {
                this.soLuongTonKho = soLuongTonKho;
            } else {
                System.out.println("So luong ton kho khong duoc nho hon 0");
            }
        }

        // Tinh tong gia tri ton kho
        public double tinhTongGiaTriTonKho() {
            return donGia * soLuongTonKho;
        }

        // Ban hang
        public void banHang(int soLuongBan) {

            if (soLuongBan <= soLuongTonKho) {
                soLuongTonKho -= soLuongBan;
                System.out.println("Ban hang thanh cong");
            } else {
                System.out.println("Het hang");
            }
        }

        // Hien thi
        public void hienThi() {
            System.out.println("Ma san pham: " + maSanPham);

            System.out.println("Ten san pham: " + tenSanPham);

            System.out.println("Don gia: " + donGia);

            System.out.println("So luong ton kho: " + soLuongTonKho);

            System.out.println("Tong gia tri ton kho: " + tinhTongGiaTriTonKho());
        }
    }

    public static void main(String[] args) {

        SanPham sp = new SanPham(
                "SP01",
                "Laptop",
                20000000,
                10);
        System.out.println("=== SAN PHAM ===");
        sp.hienThi();
        System.out.println("\n=== BAN HANG ===");
        sp.banHang(3);
        System.out.println("\n=== SAU KHI BAN ===");
        sp.hienThi();
    }
}