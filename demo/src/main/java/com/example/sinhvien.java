
package com.example;

import java.util.Scanner;

public class sinhvien {
    String hoten;
    int maSV;

    static Scanner sc = new Scanner(System.in);

    sinhvien(int maSV, String hoten) {
        this.maSV = maSV;
        this.hoten = hoten;
    }

    void nhap() {
        System.out.print("Nhap ma sinh vien: ");
        maSV = sc.nextInt();

        sc.nextLine(); // Xóa ký tự Enter còn lại

        System.out.print("Nhap ho ten: ");
        hoten = sc.nextLine();
    }

    // Hàm hiển thị
    void hienthi() {
        System.out.println("MaSinhVien: " + maSV);
        System.out.println("HoTen: " + hoten);
    }
}

class Main {
    public static void main(String[] args) {
        sinhvien sv = new sinhvien(0, "");

        sv.nhap();
        sv.hienthi();
    }
}
