package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import database.DBConnection;
import model.SinhVien;
import java.sql.ResultSet;

import javax.swing.JOptionPane;

import dao.SinhVienDAO;

public class SinhVienDAO {

	public boolean themSinhVien(SinhVien sv) {

		String sql = "INSERT INTO SINHVIEN VALUES (?, ?, ?, ?, ?)";

		try {

			Connection conn = DBConnection.getConnection();
			String sqlCheckPhong = "SELECT * FROM PHONG WHERE MaPhong = ?";

			PreparedStatement psCheck = conn.prepareStatement(sqlCheckPhong);

			psCheck.setString(1, sv.getMaPhong());

			ResultSet rs = psCheck.executeQuery();

			if (rs.next()) {

				int sucChua = rs.getInt("SucChua");

				int hienTai = rs.getInt("SoNguoiHienTai");

				if (hienTai >= sucChua) {

					JOptionPane.showMessageDialog(null, "Phòng đã đầy");

					return false;
				}
			}
			PreparedStatement ps = conn.prepareStatement(sql);

			ps.setString(1, sv.getMaSV());
			ps.setString(2, sv.getHoTen());
			ps.setString(3, sv.getGioiTinh());
			ps.setString(4, sv.getSdt());
			ps.setString(5, sv.getMaPhong());

			int check = ps.executeUpdate();

			String sqlUpdatePhong = "UPDATE PHONG SET SoNguoiHienTai = SoNguoiHienTai + 1 WHERE MaPhong = ?";

			PreparedStatement psPhong = conn.prepareStatement(sqlUpdatePhong);

			psPhong.setString(1, sv.getMaPhong());

			psPhong.executeUpdate();

			return check > 0;

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	public void hienThiSinhVien() {

		String sql = "SELECT * FROM SINHVIEN";

		try {

			Connection conn = DBConnection.getConnection();

			PreparedStatement ps = conn.prepareStatement(sql);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				System.out.println(rs.getString("MaSV") + " | " + rs.getString("HoTen") + " | "
						+ rs.getString("GioiTinh") + " | " + rs.getString("SDT") + " | " + rs.getString("MaPhong"));
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public boolean suaSinhVien(SinhVien sv) {

		String sql = "UPDATE SINHVIEN SET HoTen = ?, GioiTinh = ?, SDT = ?, MaPhong = ? WHERE MaSV = ?";

		try {

			Connection conn = DBConnection.getConnection();

			PreparedStatement ps = conn.prepareStatement(sql);

			ps.setString(1, sv.getHoTen());
			ps.setString(2, sv.getGioiTinh());
			ps.setString(3, sv.getSdt());
			ps.setString(4, sv.getMaPhong());
			ps.setString(5, sv.getMaSV());

			return ps.executeUpdate() > 0;

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	public boolean xoaSinhVien(String maSV) {

		try {

			Connection conn = DBConnection.getConnection();

			String sqlGetPhong = "SELECT MaPhong FROM SINHVIEN WHERE MaSV = ?";

			PreparedStatement psGet = conn.prepareStatement(sqlGetPhong);

			psGet.setString(1, maSV);

			ResultSet rs = psGet.executeQuery();

			String maPhong = "";

			if (rs.next()) {

				maPhong = rs.getString("MaPhong");
			}
			String sqlDelete = "DELETE FROM SINHVIEN WHERE MaSV = ?";

			PreparedStatement psDelete = conn.prepareStatement(sqlDelete);

			psDelete.setString(1, maSV);

			int check = psDelete.executeUpdate();

			String sqlUpdatePhong = "UPDATE PHONG " + "SET SoNguoiHienTai = " + "CASE " + "WHEN SoNguoiHienTai > 0 "
					+ "THEN SoNguoiHienTai - 1 " + "ELSE 0 " + "END " + "WHERE MaPhong = ?";

			PreparedStatement psPhong = conn.prepareStatement(sqlUpdatePhong);

			psPhong.setString(1, maPhong);

			psPhong.executeUpdate();

			return check > 0;

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}
}