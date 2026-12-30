
package chuong2;

import java.util.Scanner;

public class Student {
    String ten;
    double diemToan;
    double diemHoa;

    Student(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }
    double tinhDiemTB() {
        return (diemToan + diemHoa) / 2;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nhap ten sinh vien: ");
            String ten = sc.nextLine();

            System.out.print("Nhap diem Toan: ");
            double toan = sc.nextDouble();

            System.out.print("Nhap diem Hoa: ");
            double hoa = sc.nextDouble();

            Student sv = new Student(ten, toan, hoa);

            // Xuat ket qua
            System.out.println("\nTen sinh vien: " + sv.ten);
            System.out.println("Diem Toan: " + sv.diemToan);
            System.out.println("Diem Hoa: " + sv.diemHoa);
            System.out.println("Diem trung binh: " + sv.tinhDiemTB());
        }
    }
}
