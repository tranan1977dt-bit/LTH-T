package com.example ;
import java.util.Scanner;

public class Employee {
    String hoTen;
    String cccd;

    static Scanner sc = new Scanner(System.in);

    // Constructor
    Employee() {
        hoTen = "";
        cccd = "";
    }

    // Ham nhap
    void nhap() {
        System.out.print("Nhap ho ten: ");
        hoTen = sc.nextLine();

        System.out.print("Nhap CCCD: ");
        cccd = sc.nextLine();
    }

    // Ham xuat
    void xuat() {
        System.out.println("Ho ten: " + hoTen);
        System.out.println("CCCD: " + cccd);
    }

    public static void main(String[] args) {
        Employee nv = new Employee();

        nv.nhap();
        nv.xuat();
    }
}
