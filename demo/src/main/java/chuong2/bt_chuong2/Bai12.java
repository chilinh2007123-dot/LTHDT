package main.java.chuong2.bt_chuong2;

public class Bai12 {

    static class HinhChuNhat {
        private double chieuDai;
        private double chieuRong;

        // Constructor mac dinh
        public HinhChuNhat() {
            chieuDai = 1.0;
            chieuRong = 1.0;
        }

        // Constructor 2 tham so
        public HinhChuNhat(double chieuDai, double chieuRong) {

            setChieuDai(chieuDai);
            setChieuRong(chieuRong);
        }

        public double getChieuDai() {
            return chieuDai;
        }

        public double getChieuRong() {
            return chieuRong;
        }

        public void setChieuDai(double chieuDai) {

            if (chieuDai > 0) {
                this.chieuDai = chieuDai;
            } else {
                System.out.println("Chieu dai phai lon hon 0");
            }
        }

        public void setChieuRong(double chieuRong) {

            if (chieuRong > 0) {
                this.chieuRong = chieuRong;
            } else {
                System.out.println("Chieu rong phai lon hon 0");
            }
        }

        // Tinh chu vi
        public double tinhChuVi() {
            return (chieuDai + chieuRong) * 2;
        }

        // Tinh dien tich
        public double tinhDienTich() {
            return chieuDai * chieuRong;
        }

        // Kiem tra hinh vuong
        public boolean kiemTraHinhVuong() {
            return chieuDai == chieuRong;
        }
    }

    public static void main(String[] args) {

        HinhChuNhat hcn = new HinhChuNhat(5, 5);

        System.out.println("Chieu dai: " + hcn.getChieuDai());

        System.out.println("Chieu rong: " + hcn.getChieuRong());

        System.out.println("Chu vi: " + hcn.tinhChuVi());

        System.out.println("Dien tich: " + hcn.tinhDienTich());

        if (hcn.kiemTraHinhVuong()) {
            System.out.println("La hinh vuong");
        } else {
            System.out.println("Khong phai hinh vuong");
        }
    }
}