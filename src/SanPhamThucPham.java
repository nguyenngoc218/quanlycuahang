public class SanPhamThucPham extends SanPham {
    private String HSD;

    public SanPhamThucPham(String maSP, String tenSP, Double gia, String HSD) {
        // SỬA LỖI: Thêm kiểu Double cho tham số gia
        super(maSP, tenSP, gia, "Thực phẩm");
        this.HSD = HSD;
    }

    @Override
    public String thongTinSanPham() {
        return String.format("Sản phẩm thực phẩm: %s (HSD: %s)", getTenSP(), HSD);
    }

    public String getHSD() { return HSD; }

    @Override
    public void hienThiThongTin() {
        System.out.printf("Mã: %s , Tên: %s , Giá: %,.0f VND , Loại: %s , HSD: %s\n",
                getMaSP(), getTenSP(), getGia(), getLoaiSP(), HSD);
    }
}