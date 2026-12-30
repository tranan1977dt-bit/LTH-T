
package chuong2;
import java.util.Scanner;

public class PhepTinh {
    int x;
    int y;

    // Constructor
    PhepTinh(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Ham tinh tong
    int tinhTong() {
        return x + y;
    }

    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhap du lieu
        System.out.print("Nhap x: ");
        int x = sc.nextInt();

        System.out.print("Nhap y: ");
        int y = sc.nextInt();

        sc.close(); // Dong Scanner

        // Tao doi tuong
        PhepTinh pt = new PhepTinh(x, y);

        // Tinh tong va hien thi
        System.out.println("Tong hai so la: " + pt.tinhTong());
    }
}
