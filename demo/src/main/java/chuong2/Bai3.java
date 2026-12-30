package chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class Bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> dsSinhVien = new ArrayList<>();

        System.out.print("Nhap so luong sinh vien: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ten sinh vien thu " + (i + 1) + ": ");
            String ten = sc.nextLine();

            dsSinhVien.add(ten);
        }

        System.out.println("\nDanh sach sinh vien:");

        for (String ten : dsSinhVien) {
            System.out.println(ten);
        }

        System.out.println("Tong so sinh vien: " + dsSinhVien.size());

        sc.close();
    }
}