package main.java.chuong2;

import java.util.Scanner;

public class sinhvien {
    int maSV;
    String hoTen;

    public sinhvien() {
        this.maSV = 123;
        this.hoTen = "Nguyen Van A";
    }

    public sinhvien(int maSV, String hoTen) {
        this.maSV = maSV;
        this.hoTen = hoTen;
    }

    void hienthi() {
        System.out.println(" Ma sinh vien : " + this.maSV + "\n Ho ten : " + this.hoTen);
    }
    //phuong thuc nhap scanner
    void nhap() {
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.print(" Nhap ma sinh vien : ");
                if (!sc.hasNextLine()) {
                    throw new IllegalStateException("Khong co du lieu ma sinh vien.");
                }
                String input = sc.nextLine();
                try {
                    this.maSV = Integer.parseInt(input);
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Ma sinh vien phai la so nguyen.");
                }
            }

            System.out.print(" Nhap ho ten sinh vien : ");
            if (!sc.hasNextLine()) {
                throw new IllegalStateException("Khong co du lieu ho ten sinh vien.");
            }
            this.hoTen = sc.nextLine();
        }
    }
    
    public static void main(String[] args) {
        sinhvien sv1 = new sinhvien();
        sinhvien sv2 = new sinhvien(456, "Tran Van B");
        sinhvien sv3 = new sinhvien();
        sv3.nhap();
        sv1.hienthi();
        sv2.hienthi();
        sv3.hienthi();
    }
}
