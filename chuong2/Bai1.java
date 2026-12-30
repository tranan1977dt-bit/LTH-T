
package chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        // Khai báo danh sách số nguyên
        try (Scanner sc = new Scanner(System.in)) {
            // Khai báo danh sách số nguyên
            ArrayList<Integer> ds = new ArrayList<>();
            
            // Nhập số lượng phần tử
            System.out.print("Nhap n: ");
            int n = sc.nextInt();
            
            // Nhập n số nguyên
            for (int i = 0; i < n; i++) {
                System.out.print("Nhap so nguyen thu " + (i + 1) + ": ");
                int x = sc.nextInt();
                ds.add(x);
            }
            
            // Hiển thị danh sách
            System.out.println("Danh sach vua nhap: " + ds);
            
            // Hiển thị số lượng phần tử
            System.out.println("So luong phan tu: " + ds.size());
        }
    }
}
