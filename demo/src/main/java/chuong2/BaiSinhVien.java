
package chuong2;

public class BaiSinhVien {
    public static void main(String[] args) {

        // Tao sinh vien bang constructor day du tham so
        SinhVien sv1 = new SinhVien("SV001", "Nguyen Van An", 20, 8.5);

        // Hien thi thong tin
        System.out.println("=== THONG TIN SINH VIEN 1 ===");
        sv1.hienThiThongTin();

        // Tao sinh vien bang constructor khong tham so
        SinhVien sv2 = new SinhVien();

        sv2.setMaSinhVien("SV002");
        sv2.setHoTen("Tran Thi Binh");
        sv2.setTuoi(19);
        sv2.setDiemTrungBinh(6.8);

        System.out.println("\n=== THONG TIN SINH VIEN 2 ===");
        sv2.hienThiThongTin();

        // Kiem tra dieu kien tuoi va diem
        System.out.println("\n=== KIEM TRA DU LIEU ===");
        sv2.setTuoi(15);
        sv2.setDiemTrungBinh(11);
    }
}
