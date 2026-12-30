package main.java.chuong2.bt_chuong2;

public class Bai13 {

    static class NhanVien {
        private String maNhanVien;
        private String hoTen;
        private double luongCoBan;
        private int soNgayCong;

        // Constructor
        public NhanVien() {
            maNhanVien = "";
            hoTen = "";
            luongCoBan = 0;
            soNgayCong = 0;
        }

        public NhanVien(String maNhanVien, String hoTen, double luongCoBan, int soNgayCong) {

            this.maNhanVien = maNhanVien;
            this.hoTen = hoTen;

            setLuongCoBan(luongCoBan);
            setSoNgayCong(soNgayCong);
        }

        public String getMaNhanVien() {
            return maNhanVien;
        }

        public String getHoTen() {
            return hoTen;
        }

        public double getLuongCoBan() {
            return luongCoBan;
        }

        public int getSoNgayCong() {
            return soNgayCong;
        }

        public void setMaNhanVien(String maNhanVien) {
            this.maNhanVien = maNhanVien;
        }

        public void setHoTen(String hoTen) {
            this.hoTen = hoTen;
        }

        public void setLuongCoBan(double luongCoBan) {

            if (luongCoBan > 0) {
                this.luongCoBan = luongCoBan;
            } else {
                System.out.println("Luong co ban phai lon hon 0");
            }
        }

        public void setSoNgayCong(int soNgayCong) {

            if (soNgayCong >= 0 && soNgayCong <= 31) {

                this.soNgayCong = soNgayCong;

            } else {
                System.out.println("So ngay cong phai tu 0 den 31");
            }
        }

        // Tinh luong thuc linh
        public double tinhLuongThucLinh() {
            return luongCoBan * soNgayCong / 26;
        }

        // Hien thi
        public void hienthi() {

            System.out.println("Ma nhan vien: " + maNhanVien);

            System.out.println("Ho ten: " + hoTen);

            System.out.println("Luong co ban: " + luongCoBan);

            System.out.println("So ngay cong: " + soNgayCong);

            System.out.println("Luong thuc linh: " + tinhLuongThucLinh());
        }
    }

    public static void main(String[] args) {

        NhanVien nv = new NhanVien(
                "NV01",
                "Nguyen Van A",
                10000000,
                26);

        nv.hienthi();
    }
}