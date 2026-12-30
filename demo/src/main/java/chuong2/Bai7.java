
package chuong2;

import java.util.Scanner;

public class Bai7 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            SanPham sp1 = new SanPham("", 0, 0);
            SanPham sp2 = new SanPham("", 0, 0);

            System.out.println("Nhap san pham 1:");
            sp1.nhap(sc);

            System.out.println("\nNhap san pham 2:");
            sp2.nhap(sc);

            System.out.println("\nThong tin san pham 1:");
            sp1.xuat();

            System.out.println("\nThong tin san pham 2:");
            sp2.xuat();
        }
    }
}
