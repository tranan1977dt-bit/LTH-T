package chuong2;

final class HinhChuNhat {
    private double chieuDai = 1.0;
    private double chieuRong = 1.0;

    public HinhChuNhat() { }

    public HinhChuNhat(double chieuDai, double chieuRong) {
        setChieuDai(chieuDai);
        setChieuRong(chieuRong);
    }

    public double getChieuDai() { return chieuDai; }
    public double getChieuRong() { return chieuRong; }

    public void setChieuDai(double chieuDai) {
        if (chieuDai > 0) this.chieuDai = chieuDai;
    }

    public void setChieuRong(double chieuRong) {
        if (chieuRong > 0) this.chieuRong = chieuRong;
    }

    public double tinhChuVi() { return 2 * (chieuDai + chieuRong); }
    public double tinhDienTich() { return chieuDai * chieuRong; }
    public boolean kiemTraHinhVuong() { return Double.compare(chieuDai, chieuRong) == 0; }

    public void hienThi() {
        System.out.println("Dài: " + chieuDai + ", Rộng: " + chieuRong
                + ", Chu vi: " + tinhChuVi() + ", Diện tích: " + tinhDienTich()
                + ", Hình vuông: " + kiemTraHinhVuong());
    }
}

public class Bai12 {
    public static void main(String[] args) {
        new HinhChuNhat().hienThi();
        HinhChuNhat h = new HinhChuNhat(5, 3);
        h.hienThi();
        h.setChieuDai(-2); // không hợp lệ nên giữ nguyên
        h.hienThi();
    }
}
