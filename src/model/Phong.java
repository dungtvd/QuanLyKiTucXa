package model;

public class Phong {

	private String maPhong;
	private String tenPhong;
	private int sucChua;
	private int soNguoiHienTai;

	public Phong() {

	}

	public Phong(
			String maPhong,
			String tenPhong,
			int sucChua,
			int soNguoiHienTai) {

		this.maPhong = maPhong;
		this.tenPhong = tenPhong;
		this.sucChua = sucChua;
		this.soNguoiHienTai = soNguoiHienTai;
	}

	public String getMaPhong() {
		return maPhong;
	}

	public void setMaPhong(String maPhong) {
		this.maPhong = maPhong;
	}

	public String getTenPhong() {
		return tenPhong;
	}

	public void setTenPhong(String tenPhong) {
		this.tenPhong = tenPhong;
	}

	public int getSucChua() {
		return sucChua;
	}

	public void setSucChua(int sucChua) {
		this.sucChua = sucChua;
	}

	public int getSoNguoiHienTai() {
		return soNguoiHienTai;
	}

	public void setSoNguoiHienTai(
	int soNguoiHienTai) {

		this.soNguoiHienTai =
		soNguoiHienTai;
	}
}