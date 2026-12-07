public class Main {
    public static  void main(String[] args){
        GiangVien gv1 = new GiangVien("GV000001", "Nguyen Thanh Son",
                9500000, "ThS.", 270);
        GiangVien gv2 = new GiangVien("GV000002", "Tran Minh Khoa",
                8000000, "ThS.", 300);
        NhanVienHanhChinh nv =  new NhanVienHanhChinh("NV000001", "Le Thi Hoa",
                                    7000000, "Phong Dao Tao");
        NhanVienKyThuat kt =  new NhanVienKyThuat("KT000001", "Vo Van Hung",
                6500000, "Mang may tinh", 12);


        System.out.println("===Giang Vien 1===");
        System.out.println(gv1.hienThiThongTin());
        System.out.println(gv1.giangDay());

        System.out.println("===Giang Vien 2===");
        System.out.println(gv2.hienThiThongTin());
        System.out.println(gv2.giangDay());

        System.out.println("===Hanh Chinh===");
        System.out.println(nv.hienThiThongTin());
        System.out.println(nv.xuLyHoSo());

        System.out.println("===Ky Thuat===");
        System.out.println(kt.hienThiThongTin());
        System.out.println(kt.baoTri());

        System.out.println("===Tang Luong===");
        System.out.println("Tang 5% luong cho Son: " + gv1.tangLuong(5));
        System.out.println("Tang 80% luong cho Khoa: " + gv2.tangLuong(80));
    }
}
