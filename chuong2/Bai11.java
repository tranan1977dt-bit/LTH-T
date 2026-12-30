package chuong2;

final class SanPham {
    private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;

    public SanPham(String maSanPham, String tenSanPham, double donGia, int soLuongTonKho) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        setDonGia(donGia);
        setSoLuongTonKho(soLuongTonKho);
    }

    public String getMaSanPham() { return maSanPham; }
    public void setMaSanPham(String maSanPham) { this.maSanPham = maSanPham; }
    public String getTenSanPham() { return tenSanPham; }
    public void setTenSanPham(String tenSanPham) { this.tenSanPham = tenSanPham; }
    public double getDonGia() { return donGia; }
    public int getSoLuongTonKho() { return soLuongTonKho; }

    public void setDonGia(double donGia) {
        if (donGia > 0) this.donGia = donGia;
        else System.out.println("Đơn giá phải lớn hơn 0!");
    }

    public void setSoLuongTonKho(int soLuong) {
        if (soLuong >= 0) this.soLuongTonKho = soLuong;
        else System.out.println("Số lượng tồn kho không được nhỏ hơn 0!");
    }

    public double tinhTongGiaTriTonKho() { return donGia * soLuongTonKho; }

    public void banHang(int soLuongBan) {
        if (soLuongBan <= 0) {
            System.out.println("Số lượng bán phải lớn hơn 0!");
        } else if (soLuongBan <= soLuongTonKho) {
            soLuongTonKho -= soLuongBan;
            System.out.println("Đã bán " + soLuongBan + " sản phẩm.");
        } else {
            System.out.println("Hết hàng! Chỉ còn " + soLuongTonKho + " sản phẩm.");
        }
    }

    public void hienThi() {
        System.out.printf("%s - %s | Giá: %,.0f | Tồn: %d | Tổng giá trị: %,.0f%n",
                maSanPham, tenSanPham, donGia, soLuongTonKho, tinhTongGiaTriTonKho());
    }
}

public class Bai11 {
    public static void main(String[] args) {
        SanPham sp = new SanPham("SP01", "Chuột không dây", 150000, 10);
        sp.hienThi();
        sp.banHang(3);
        sp.hienThi();
        sp.banHang(20);
        sp.setDonGia(-5);
    }
}