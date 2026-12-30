
package chuong2;

import java.util.Scanner;

public class SanPham {
    // Khai bao thuoc tinh private
    private String tenSp;
    private double donGia;
    private double giamGia;

    // Constructor 3 tham so
    public SanPham(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    // Constructor 2 tham so
    public SanPham(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    // Getter va Setter tenSp
    public String getTenSp() {
        return this.tenSp;
    }

    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    // Getter va Setter donGia
    public double getDonGia() {
        return this.donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    // Getter va Setter giamGia
    public double getGiamGia() {
        return this.giamGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    // Tinh thue nhap khau 10%
    private double getThueNhapKhau() {
        return donGia * 0.1;
    }

    // Nhap thong tin san pham
    public void nhap(Scanner sc) {
        System.out.print("Nhap ten san pham: ");
        tenSp = sc.nextLine();

        System.out.print("Nhap don gia: ");
        donGia = sc.nextDouble();

        System.out.print("Nhap giam gia: ");
        giamGia = sc.nextDouble();

        sc.nextLine();
    }

    // Xuat thong tin san pham
    public void xuat() {
        System.out.println("Ten san pham: " + getTenSp());
        System.out.println("Don gia: " + getDonGia());
        System.out.println("Giam gia: " + getGiamGia());
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }
}
