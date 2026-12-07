public class NhanVienHanhChinh extends NhanVien {
    private String phongBan;

    public NhanVienHanhChinh (String maNhanvien, String hoTen, double luongCoBan, String phongBan){
        super(maNhanvien, hoTen, luongCoBan);
        this.phongBan = phongBan;
    }

    public String getPhongBan() {
        return phongBan;
    }

    public boolean chuyenPhongBan(String phongMoi){
        if (phongMoi.isBlank()){
            return false;
        } else {
            this.phongBan = phongMoi;
            return true;
        }
    }
    public String xuLyHoSo() {
        return getHoTen() + " xu ly ho so tai " + getPhongBan();
    }
}
