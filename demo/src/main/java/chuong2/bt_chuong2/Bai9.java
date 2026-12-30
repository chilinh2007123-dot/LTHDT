package main.java.chuong2.bt_chuong2;

public class Bai9 {

    static class SanPham {
        private String tenSp;
        private double donGia;
        private double giamGia;

        public String getTenSp() {
            return tenSp;
        }

        public double getDonGia() {
            return donGia;
        }

        public double getGiamGia() {
            return giamGia;
        }

        public void setTenSp(String tenSp) {
            this.tenSp = tenSp;
        }

        public void setDonGia(double donGia) {
            this.donGia = donGia;
        }

        public void setGiamGia(double giamGia) {
            this.giamGia = giamGia;
        }

        public double getThueNhapKhau() {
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

        SanPham sp = new SanPham();

        sp.setTenSp("Laptop");
        sp.setDonGia(20000000);
        sp.setGiamGia(1000000);

        System.out.println("=== THONG TIN SAN PHAM ===");

        System.out.println("Ten: " + sp.getTenSp());
        System.out.println("Don gia: " + sp.getDonGia());
        System.out.println("Giam gia: " + sp.getGiamGia());

        sp.xuat();
    }
}