
package chuong2;

public class Bai8 {
    public static void main(String[] args) {
        SanPham sp1 = new SanPham("Laptop", 15000000, 500000);
        SanPham sp2 = new SanPham("Dien thoai", 10000000);

        System.out.println("San pham 1:");
        sp1.xuat();

        System.out.println("\nSan pham 2:");
        sp2.xuat();
    }
}
