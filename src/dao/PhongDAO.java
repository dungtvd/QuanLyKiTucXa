package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import database.DBConnection;
import model.Phong;

public class PhongDAO {

	public boolean themPhong(Phong p) {

		String trangThai = "";

		if (p.getSoNguoiHienTai()
				>= p.getSucChua()) {

			trangThai = "Đầy";

		} else {

			trangThai = "Còn chỗ";
		}

		String sql =
		"INSERT INTO PHONG VALUES (?, ?, ?, ?, ?)";

		try {

			Connection conn =
			DBConnection.getConnection();

			PreparedStatement ps =
			conn.prepareStatement(sql);

			ps.setString(
			1,
			p.getMaPhong());

			ps.setString(
			2,
			p.getTenPhong());

			ps.setInt(
			3,
			p.getSucChua());

			ps.setInt(
			4,
			p.getSoNguoiHienTai());

			ps.setString(
			5,
			trangThai);

			return ps.executeUpdate() > 0;

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}
	public boolean suaPhong(Phong p) {

		String trangThai = "";

		if(p.getSoNguoiHienTai()
		>= p.getSucChua()) {

			trangThai = "Đầy";

		} else {

			trangThai = "Còn chỗ";
		}

		String sql =
		"UPDATE PHONG SET "
		+ "TenPhong = ?, "
		+ "SucChua = ?, "
		+ "SoNguoiHienTai = ?, "
		+ "TrangThai = ? "
		+ "WHERE MaPhong = ?";

		try {

			Connection conn =
			DBConnection.getConnection();

			PreparedStatement ps =
			conn.prepareStatement(sql);

			ps.setString(
			1,
			p.getTenPhong());

			ps.setInt(
			2,
			p.getSucChua());

			ps.setInt(
			3,
			p.getSoNguoiHienTai());

			ps.setString(
			4,
			trangThai);

			ps.setString(
			5,
			p.getMaPhong());

			return ps.executeUpdate() > 0;

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}
	public boolean xoaPhong(
			String maPhong) {

				String sql =
				"DELETE FROM PHONG "
				+ "WHERE MaPhong = ?";

				try {

					Connection conn =
					DBConnection.getConnection();

					PreparedStatement ps =
					conn.prepareStatement(sql);

					ps.setString(1, maPhong);

					return ps.executeUpdate() > 0;

				} catch (Exception e) {

					e.printStackTrace();
				}

				return false;
			}
}