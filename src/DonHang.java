import java.util.ArrayList;
import java.util.List;
public class DonHang {
    private String maDonHang;
    private String tenKhachHang;
    private static  List<SanPham> dssp;

    public DonHang(String maDonHang, String tenKhachHang) {
        this.maDonHang = maDonHang;
        this.tenKhachHang = tenKhachHang;
        this.dssp=new ArrayList<>();
    }

    public static double tinhTongTien(int[] spDaChon, double[] giaSP) {
        double tong = 0;
        for (int viTri : spDaChon) {
            tong += giaSP[viTri];
        }
        return tong;
    }
    public static void thanhToan (int pttt,String tenKhachHang,double tong,String thongtintt){
        if (pttt==1) {
            System.out.printf("Khách hàng: %s. Tổng tiền: %,.0f. Thanh toán bằng tiền mặt thành công.\n",tenKhachHang,tong);
        } else if (pttt==2) {
            System.out.printf("Khách hàng: %s. Tổng tiền: %,.0f. Thanh toán bằng thẻ tín dụng thành công.\n",tenKhachHang,tong);
        } else if(pttt==3) {
            System.out.printf("Khách hàng: %s. Tổng tiền: %,.0f. Thanh toán bằng ví điện tử MoMo thành công.\n",tenKhachHang,tong);
        } else {
            System.out.println("Phương thức thanh toán không hợp lệ!");
        }
    }
}