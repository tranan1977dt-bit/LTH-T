package chuong2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> ds = new ArrayList<>();

        // Nhap so luong phan tu
        System.out.print("Nhap so luong phan tu n: ");
        int n = sc.nextInt();

        // Nhap danh sach so nguyen
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thu " + (i + 1) + ": ");
            ds.add(sc.nextInt());
        }

        // Sap xep tang dan
        Collections.sort(ds);

        System.out.println("\nDanh sach tang dan:");
        System.out.println(ds);

        // Sap xep giam dan
        Collections.sort(ds, Collections.reverseOrder());

        System.out.println("\nDanh sach giam dan:");
        System.out.println(ds);

        sc.close();
    }
}