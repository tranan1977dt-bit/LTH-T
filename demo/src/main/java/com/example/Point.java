
package com.example;

public class Point {
    // 1. Khai báo thuộc tính
    int x;
    int y;

    // 2. Constructor
    public Point() {
        this.x = 0;
        this.y = 0;
    }

    // 3. Hàm khởi gán
    public void khoi_gan(int a, int b) {
        this.x = a;
        this.y = b;
    }

    // 4. Hàm di chuyển
    public void di_chuyen(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    // 5. Hàm hiển thị
    public void hien_thi() {
        System.out.println("Toa do: (x, y) = (" + x + "," + y + ")");
    }

    // 6. Hàm main
    public static void main(String[] args) {
        Point p1 = new Point();

        // Hiển thị tọa độ ban đầu
        p1.hien_thi();

        // Khởi gán tọa độ
        p1.khoi_gan(3, 5);
        p1.hien_thi();

        // Di chuyển tọa độ
        p1.di_chuyen(2, 5);
        p1.hien_thi();
    }
}
