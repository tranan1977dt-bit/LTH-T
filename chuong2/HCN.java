
package chuong2;

import java.util.Scanner;

public class HCN {
    int Dai;
    int Rong;

    // Constructor khong tham so
    HCN() {
        Dai = 0;
        Rong = 0;
    }
    // Constructor co tham so


    // Nhap kich thuoc
    void nhap_hcn() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nhap chieu dai: ");
            Dai = sc.nextInt();

            System.out.print("Nhap chieu rong: ");
            Rong = sc.nextInt();
        }
    }

    // Tinh dien tich
    int dien_tich() {
        return Dai * Rong;
    }

    // Kiem tra hinh vuong
    void isSquare() {
        if (Dai == Rong) {
            System.out.println("Ban Vua Nhap Hinh Vuong");
        } else {
            System.out.println("Ban Vua Nhap Hinh Chu Nhat");
        }
    }

    public static void main(String[] args) {
        HCN hcn = new HCN();

        hcn.nhap_hcn();

        System.out.println("Chieu dai: " + hcn.Dai);
        System.out.println("Chieu rong: " + hcn.Rong);
        System.out.println("Dien tich: " + hcn.dien_tich());

        hcn.isSquare();
    }
}
