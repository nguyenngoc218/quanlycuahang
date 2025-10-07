public class Main {
    public static void main(String[] args) {
        String[] maSP = {"ĐT001","ĐT002","TP001","TP002"};
        String[] tenSP = {"SamSung A20","iPhone 17","Trứng","Gà"};
        double[] gia={25000000, 18000000, 25000, 15000};
        String[] loaiSP = {"Điện tử", "Điện tử", "Thực phẩm", "Thực phẩm"};
        String[] imei ={"123","456","789","321"};
        String[] baoHanh ={"Bảo hành: 24 tháng","Bảo hành: 12 tháng","HSD:3/4/2026","HSD:4/5/2026"};
        System.out.println("- Quản lý sảm phẩm");
        for (int i=0; i<maSP.length; i++) {
            System.out.printf("%s , %s , %,.0f VND , %s , %s\n",maSP[i],tenSP[i],gia[i],loaiSP[i],imei[i],baoHanh[i]);
        }
        System.out.println("- Thanh toán đơn hàng");
        System.out.println("Đơn hàng 1: ");
        int [] spDaChon1 = {0,2};
        double tongTien1 =DonHang.tinhTongTien(spDaChon1,gia);
        DonHang.thanhToan(1,"Nguyễn Văn A",tongTien1,"");

    }
}