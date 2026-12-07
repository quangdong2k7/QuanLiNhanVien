public class NhanVien {
    private String maNhanvien;
    private String hoTen;
    private double luongCoBan;

    public NhanVien(String maNhanvien, String hoTen, double luongCoBan){
        this.maNhanvien = maNhanvien;
        this.hoTen = hoTen;
        this.luongCoBan = luongCoBan;

    }

    public String getMaNhanvien() {
        return maNhanvien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public boolean tangLuong(double phanTram){
        if (phanTram <= 0 || phanTram > 50) {
            return false;
        } else {
            luongCoBan = luongCoBan + luongCoBan * (phanTram/100);
            return true;
        }
    }

    public String hienThiThongTin(){
       return getMaNhanvien() + " - " + getHoTen() + " - " + getLuongCoBan();
    }
}
