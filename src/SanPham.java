public abstract class SanPham {
    private String maSP;
    private String tenSP;
    private Double gia;
    private String loaiSP;

    public SanPham(String maSP, String tenSP, Double gia, String loaiSP) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.gia = gia;
        this.loaiSP = loaiSP;
    }

    public String getMaSP() { return maSP; }
    public String getTenSP() { return tenSP; }
    public Double getGia() { return gia; }
    public String getLoaiSP() { return loaiSP; }

    public abstract String thongTinSanPham();

    public void hienThiThongTin() {
        System.out.printf("Mã: %s , Tên: %s , Giá: %,.0f VND , Loại: %s\n",
                maSP, tenSP, gia, loaiSP);
    }
}