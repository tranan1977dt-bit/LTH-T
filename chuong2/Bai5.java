
package chuong2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Bai5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> list = new ArrayList<>();

        int chon = 0;
        boolean daNhap = false;

        while (chon != 6) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhap danh sach ho va ten");
            System.out.println("2. Xuat danh sach vua nhap");
            System.out.println("3. Xuat danh sach ngau nhien");
            System.out.println("4. Sap xep giam dan va xuat danh sach");
            System.out.println("5. Tim va xoa ho ten");
            System.out.println("6. Ket thuc");

            System.out.print("Moi ban chon: ");
            chon = sc.nextInt();
            sc.nextLine();

            if (chon >= 2 && chon <= 5 && !daNhap) {
                System.out.println("Vui long nhap danh sach o buoc 1 truoc!");
                continue;
            }

            switch (chon) {
                case 1:
                    System.out.print("Nhap so luong ho ten: ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    list.clear();

                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhap ho ten thu " + (i + 1) + ": ");
                        String ten = sc.nextLine();
                        list.add(ten);
                    }

                    daNhap = true;
                    break;

                case 2:
                    System.out.println("Danh sach vua nhap:");

                    for (String ten : list) {
                        System.out.println(ten);
                    }
                    break;

                case 3:
                    Collections.shuffle(list);

                    System.out.println("Danh sach ngau nhien:");

                    for (String ten : list) {
                        System.out.println(ten);
                    }
                    break;

                case 4:
                    Collections.sort(list);
                    Collections.reverse(list);

                    System.out.println("Danh sach giam dan:");

                    for (String ten : list) {
                        System.out.println(ten);
                    }
                    break;

                case 5:
                    System.out.print("Nhap ho ten can xoa: ");
                    String tenXoa = sc.nextLine();

                    boolean timThay = false;

                    for (int i = 0; i < list.size(); i++) {
                        if (list.get(i).equalsIgnoreCase(tenXoa)) {
                            list.remove(i);
                            timThay = true;
                            break;
                        }
                    }

                    if (timThay) {
                        System.out.println("Da xoa thanh cong!");
                    } else {
                        System.out.println("Khong tim thay ho ten!");
                    }
                    break;

                case 6:
                    System.out.println("Ket thuc chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }

        sc.close();
    }
}
