public class SanPhamDienTu extends SanPham {
    private String imei;  // Sửa từ public thành private
    private int baoHanh;  // Sửa từ public thành private

    public SanPhamDienTu(String maSP, String tenSP, Double gia, String imei, int baoHanh) {
        super(maSP, tenSP, gia, "Điện tử");
        this.imei = imei;
        this.baoHanh = baoHanh;
    }

    @Override
    public String thongTinSanPham() {
        return String.format("Sản phẩm điện tử: %s (IMEI: %s, Bảo hành: %d tháng)",
                getTenSP(), imei, baoHanh);
    }

    public String getImei() { return imei; }
    public int getBaoHanh() { return baoHanh; }
    @Override
    public void hienThiThongTin() {
        System.out.printf("Mã: %s , Tên: %s , Giá: %,.0f VND , Loại: %s ,IMEI: %s , BH: %d tháng\n",
                getMaSP(), getTenSP(), getGia(), getLoaiSP(), imei, baoHanh);
    }
}