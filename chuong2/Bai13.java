package chuong2;

final class NhanVien {
    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;

    public NhanVien(String maNhanVien, String hoTen, double luongCoBan, int soNgayCong) {
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
        setLuongCoBan(luongCoBan);
        setSoNgayCong(soNgayCong);
    }

    public String getMaNhanVien() { return maNhanVien; }
    public void setMaNhanVien(String maNhanVien) { this.maNhanVien = maNhanVien; }
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public double getLuongCoBan() { return luongCoBan; }
    public int getSoNgayCong() { return soNgayCong; }

    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan > 0) this.luongCoBan = luongCoBan;
        else System.out.println("Lương cơ bản phải lớn hơn 0!");
    }

    public void setSoNgayCong(int soNgayCong) {
        if (soNgayCong >= 0 && soNgayCong <= 31) this.soNgayCong = soNgayCong;
        else System.out.println("Số ngày công phải từ 0 đến 31!");
    }

    public double tinhLuongThucLinh() { return luongCoBan * soNgayCong / 26; }

    public void hienthi() {
        System.out.printf("Mã: %s | Họ tên: %s | Lương cơ bản: %,.0f | Ngày công: %d | Thực lĩnh: %,.0f%n",
                maNhanVien, hoTen, luongCoBan, soNgayCong, tinhLuongThucLinh());
    }
}

public class Bai13 {
    public static void main(String[] args) {
        NhanVien nv = new NhanVien("NV01", "Nguyễn Văn An", 8000000, 24);
        nv.hienthi();
        nv.setSoNgayCong(40);
        nv.hienthi();
    }
}