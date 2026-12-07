public class Main {
    public static  void main(String[] args){
        GiangVien gv = new GiangVien("GV031", "Tran Quang Dong",
                10000000, "ThS", 350);
        NhanVienHanhChinh hc =  new NhanVienHanhChinh("HC032", "Huynh Chi Tin",
                                    8000000, "Do xe");

        gv.tangLuong(30);
        hc.tangLuong(100000);

        System.out.println("===Giang Vien===");
        System.out.println(gv.hienThiThongTin());
        System.out.println(gv.giangDay());
        System.out.println("===Hanh Chinh===");
        System.out.println(hc.xuLyHoSo());
    }
}
