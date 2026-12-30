
package chuong2;

public final class SinhVien {
    // Khai bao cac thuoc tinh private
    private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;

    // Constructor khong tham so
    public SinhVien() {
    }

    // Constructor day du tham so
    public SinhVien(String maSinhVien, String hoTen, int tuoi, double diemTrungBinh) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        setTuoi(tuoi);
        setDiemTrungBinh(diemTrungBinh);
    }

    // Getter va Setter maSinhVien
    public String getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    // Getter va Setter hoTen
    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    // Getter va Setter tuoi
    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        if (tuoi >= 18 && tuoi <= 100) {
            this.tuoi = tuoi;
        } else {
            System.out.println("Loi: Tuoi phai tu 18 den 100!");
        }
    }

    // Getter va Setter diemTrungBinh
    public double getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public void setDiemTrungBinh(double diemTrungBinh) {
        if (diemTrungBinh >= 0.0 && diemTrungBinh <= 10.0) {
            this.diemTrungBinh = diemTrungBinh;
        } else {
            System.out.println("Loi: Diem phai tu 0.0 den 10.0!");
        }
    }

    // Xep loai hoc luc
    public String xepLoaiHocLuc() {
        if (diemTrungBinh >= 8.0) {
            return "Gioi";
        } else if (diemTrungBinh >= 6.5) {
            return "Kha";
        } else if (diemTrungBinh >= 5.0) {
            return "Trung binh";
        } else {
            return "Yeu";
        }
    }

    // Hien thi thong tin sinh vien
    public void hienThiThongTin() {
        System.out.println("Ma sinh vien: " + maSinhVien);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Tuoi: " + tuoi);
        System.out.println("Diem trung binh: " + diemTrungBinh);
        System.out.println("Xep loai hoc luc: " + xepLoaiHocLuc());
    }
}
