package chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Double> ds = new ArrayList<>();

        System.out.print("Nhap n: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thu " + (i + 1) + ": ");
            ds.add(sc.nextDouble());
        }

        System.out.println("Danh sach: " + ds);

        double tong = 0;

        for (Double x : ds) {
            tong += x;
        }

        System.out.println("Tong = " + tong);

        if (n > 0) {
            System.out.println("Trung binh cong = " + tong / n);
        } else {
            System.out.println("Danh sach rong!");
        }

        sc.close();
    }
}