
package chuong2;

public class Bai9 {
    public static void main(String[] args) {
        SanPham sp = new SanPham("Laptop", 15000000, 500000);

        // Su dung getter
        System.out.println("Ten san pham: " + sp.getTenSp());

        // Su dung setter
        sp.setTenSp("Laptop Dell");
        sp.setDonGia(16000000);
        sp.setGiamGia(700000);

        // Xuat thong tin
        sp.xuat();
    }
}
