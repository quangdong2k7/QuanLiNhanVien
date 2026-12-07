public class GiangVien extends NhanVien {
    public static final int DINH_MUC_GIO = 270;
    private String hocVi;
    private int soGioGiang;

    public GiangVien(String maNhanVien, String hoTen, double luongCoBan, String hocVi, int soGioGiang){
        super(maNhanVien, hoTen, luongCoBan);
        this.hocVi = hocVi;
        this.soGioGiang = soGioGiang;
    }

    public String getHocVi() {
        return hocVi;
    }

    public int getSoGioGiang() {
        return soGioGiang;
    }

    public int tinhGioVuotMuc() {
        return Math.max(0, soGioGiang - DINH_MUC_GIO);
    }

    public String giangDay(){
        return getHocVi() + " " + getHoTen() + " giang day " + getSoGioGiang() + " gio/nam.";
    }
}
