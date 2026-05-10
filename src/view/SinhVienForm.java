package view;

import java.awt.Component;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import org.eclipse.wb.swing.FocusTraversalOnArray;

import dao.SinhVienDAO;
import database.DBConnection;
import model.SinhVien;

public class SinhVienForm extends JFrame {

	private static final long serialVersionUID = 1L;

	private JPanel contentPane;

	private JTextField txtHoTen;
	private JTextField txtMaSV;
	private JTextField txtSDT;
	private JTextField txtTimKiem;

	private JComboBox<String> cboGioiTinh;
	private JComboBox<String> cboMaPhong;

	private JTable tableSinhVien;

	public static void main(String[] args) {

		EventQueue.invokeLater(new Runnable() {

			public void run() {

				try {

					SinhVienForm frame = new SinhVienForm();

					frame.setVisible(true);

				} catch (Exception e) {

					e.printStackTrace();
				}
			}
		});
	}

	public SinhVienForm() {

		setResizable(false);

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		setBounds(100, 100, 752, 542);

		contentPane = new JPanel();

		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);

		contentPane.setLayout(null);

		JLabel lblTuKhoa = new JLabel("Từ khóa");

		lblTuKhoa.setBounds(21, 53, 60, 14);

		contentPane.add(lblTuKhoa);

		txtTimKiem = new JTextField();

		txtTimKiem.setBounds(78, 50, 355, 25);

		contentPane.add(txtTimKiem);

		JButton btnTimKiem = new JButton("Tìm Kiếm");

		btnTimKiem.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				String keyword = txtTimKiem.getText();

				search(keyword);
			}
		});

		btnTimKiem.setBounds(468, 49, 89, 23);

		contentPane.add(btnTimKiem);

		JLabel lblMaSV = new JLabel("Mã SV");

		lblMaSV.setBounds(10, 104, 70, 14);

		contentPane.add(lblMaSV);

		JLabel lblHoTen = new JLabel("Họ Tên");

		lblHoTen.setBounds(370, 104, 86, 14);

		contentPane.add(lblHoTen);

		JLabel lblGioiTinh = new JLabel("Giới Tính");

		lblGioiTinh.setBounds(10, 154, 70, 14);

		contentPane.add(lblGioiTinh);

		JLabel lblSDT = new JLabel("SDT");

		lblSDT.setBounds(393, 154, 40, 14);

		contentPane.add(lblSDT);

		JLabel lblMaPhong = new JLabel("Mã Phòng");

		lblMaPhong.setBounds(10, 200, 70, 14);

		contentPane.add(lblMaPhong);

		txtMaSV = new JTextField();

		txtMaSV.setBounds(78, 99, 120, 25);

		contentPane.add(txtMaSV);

		txtHoTen = new JTextField();

		txtHoTen.setBounds(437, 99, 120, 25);

		contentPane.add(txtHoTen);

		txtSDT = new JTextField();

		txtSDT.setBounds(437, 151, 120, 25);

		contentPane.add(txtSDT);

		cboGioiTinh = new JComboBox<String>();

		cboGioiTinh.addItem("Nam");

		cboGioiTinh.addItem("Nữ");

		cboGioiTinh.setBounds(78, 151, 120, 25);

		contentPane.add(cboGioiTinh);

		cboMaPhong = new JComboBox<String>();

		cboMaPhong.setBounds(78, 196, 120, 22);

		contentPane.add(cboMaPhong);

		JButton btnThem = new JButton("Thêm");

		btnThem.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				if (!validateInput()) {

					return;
				}

				try {

					String maSV = txtMaSV.getText();

					String hoTen = txtHoTen.getText();

					String gioiTinh = cboGioiTinh.getSelectedItem().toString();

					String sdt = txtSDT.getText();

					String maPhong = cboMaPhong.getSelectedItem().toString();

					SinhVien sv = new SinhVien(maSV, hoTen, gioiTinh, sdt, maPhong);

					SinhVienDAO dao = new SinhVienDAO();

					boolean check = dao.themSinhVien(sv);

					if (check) {

						JOptionPane.showMessageDialog(null, "Thêm thành công");

						loadTable();

						clearForm();

					} else {

						JOptionPane.showMessageDialog(null, "Thêm thất bại");
					}

				} catch (Exception ex) {

					JOptionPane.showMessageDialog(null, ex.getMessage());
				}
			}
		});

		btnThem.setBounds(78, 433, 74, 23);

		contentPane.add(btnThem);

		JButton btnSua = new JButton("Sửa");

		btnSua.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				if (!validateInput()) {

					return;
				}

				try {

					String maSV = txtMaSV.getText();

					String hoTen = txtHoTen.getText();

					String gioiTinh = cboGioiTinh.getSelectedItem().toString();

					String sdt = txtSDT.getText();

					String maPhong = cboMaPhong.getSelectedItem().toString();

					SinhVien sv = new SinhVien(maSV, hoTen, gioiTinh, sdt, maPhong);

					SinhVienDAO dao = new SinhVienDAO();

					boolean check = dao.suaSinhVien(sv);

					if (check) {

						JOptionPane.showMessageDialog(null, "Sửa thành công");

						loadTable();

						clearForm();

					} else {

						JOptionPane.showMessageDialog(null, "Sửa thất bại");
					}

				} catch (Exception ex) {

					JOptionPane.showMessageDialog(null, ex.getMessage());
				}
			}
		});

		btnSua.setBounds(216, 433, 74, 23);

		contentPane.add(btnSua);

		JButton btnXoa = new JButton("Xóa");

		btnXoa.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				try {

					String maSV = txtMaSV.getText();

					SinhVienDAO dao = new SinhVienDAO();

					int choose = JOptionPane.showConfirmDialog(null, "Bạn có muốn xóa không?");

					if (choose == 0) {

						boolean check = dao.xoaSinhVien(maSV);

						if (check) {

							JOptionPane.showMessageDialog(null, "Xóa thành công");

							loadTable();

							clearForm();

						} else {

							JOptionPane.showMessageDialog(null, "Xóa thất bại");
						}
					}

				} catch (Exception ex) {

					JOptionPane.showMessageDialog(null, ex.getMessage());
				}
			}
		});

		btnXoa.setBounds(345, 433, 71, 23);

		contentPane.add(btnXoa);

		JButton btnLamMoi = new JButton("Làm mới");

		btnLamMoi.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				clearForm();

				loadTable();
			}
		});

		btnLamMoi.setBounds(471, 433, 86, 23);

		contentPane.add(btnLamMoi);

		JScrollPane scrollPane = new JScrollPane();

		scrollPane.setBounds(78, 250, 479, 153);

		contentPane.add(scrollPane);

		tableSinhVien = new JTable();

		tableSinhVien.addMouseListener(new MouseAdapter() {

			@Override
			public void mouseClicked(MouseEvent e) {

				txtMaSV.setEditable(false);

				int row = tableSinhVien.getSelectedRow();

				txtMaSV.setText(tableSinhVien.getValueAt(row, 0).toString());

				txtHoTen.setText(tableSinhVien.getValueAt(row, 1).toString());

				cboGioiTinh.setSelectedItem(tableSinhVien.getValueAt(row, 2).toString());

				txtSDT.setText(tableSinhVien.getValueAt(row, 3).toString());

				cboMaPhong.setSelectedItem(tableSinhVien.getValueAt(row, 4).toString());
			}
		});

		tableSinhVien.setModel(new DefaultTableModel(new Object[][] {},
				new String[] { "Mã SV", "Họ Tên", "Giới Tính", "SDT", "Mã Phòng" }));

		tableSinhVien.setRowHeight(25);

		scrollPane.setViewportView(tableSinhVien);

		JButton btnPhong = new JButton("Quản Lý Phòng");

		btnPhong.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				new PhongForm();

				dispose();
			}
		});

		btnPhong.setBounds(579, 11, 131, 23);

		contentPane.add(btnPhong);

		contentPane.setFocusTraversalPolicy(new FocusTraversalOnArray(new Component[] { lblHoTen, txtHoTen, lblMaSV,
				lblGioiTinh, lblSDT, lblMaPhong, txtMaSV, txtSDT, cboGioiTinh, cboMaPhong, btnPhong }));

		loadTable();

		loadComboBoxPhong();

		setVisible(true);
	}

	public void loadComboBoxPhong() {

		try {

			Connection conn = DBConnection.getConnection();

			String sql = "SELECT * FROM PHONG";

			PreparedStatement ps = conn.prepareStatement(sql);

			ResultSet rs = ps.executeQuery();

			cboMaPhong.removeAllItems();

			while (rs.next()) {

				cboMaPhong.addItem(rs.getString("MaPhong"));
			}

		} catch (Exception e) {

			JOptionPane.showMessageDialog(null, e.getMessage());
		}
	}

	public void clearForm() {

		txtMaSV.setText("");

		txtHoTen.setText("");

		cboGioiTinh.setSelectedIndex(0);

		cboMaPhong.setSelectedIndex(0);

		txtSDT.setText("");

		txtTimKiem.setText("");

		txtMaSV.setEditable(true);

		tableSinhVien.clearSelection();
	}

	public boolean validateInput() {

		String maSV = txtMaSV.getText().trim();

		String hoTen = txtHoTen.getText().trim();

		String sdt = txtSDT.getText().trim();

		if (maSV.isEmpty() || hoTen.isEmpty() || sdt.isEmpty()) {

			JOptionPane.showMessageDialog(null, "Không được để trống");

			return false;
		}

		if (!maSV.matches("^SV[0-9]+$")) {

			JOptionPane.showMessageDialog(null, "Mã SV phải dạng SV01");

			return false;
		}

		if (!hoTen.matches("^[a-zA-ZÀ-ỹ\\s]+$")) {

			JOptionPane.showMessageDialog(null, "Họ tên không hợp lệ");

			return false;
		}

		if (!sdt.matches("^0[0-9]{9}$")) {

			JOptionPane.showMessageDialog(null, "Số điện thoại phải 10 số");

			return false;
		}

		return true;
	}

	public void search(String keyword) {

		try {

			DefaultTableModel model = (DefaultTableModel) tableSinhVien.getModel();

			model.setRowCount(0);

			Connection conn = DBConnection.getConnection();

			String sql = "SELECT * FROM SINHVIEN " + "WHERE HoTen LIKE ?";

			PreparedStatement ps = conn.prepareStatement(sql);

			ps.setString(1, "%" + keyword + "%");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				Object[] row = {

						rs.getString("MaSV"),

						rs.getString("HoTen"),

						rs.getString("GioiTinh"),

						rs.getString("SDT"),

						rs.getString("MaPhong") };

				model.addRow(row);
			}

		} catch (Exception e) {

			JOptionPane.showMessageDialog(null, e.getMessage());
		}
	}

	public void loadTable() {

		try {

			DefaultTableModel model = (DefaultTableModel) tableSinhVien.getModel();

			model.setRowCount(0);

			Connection conn = DBConnection.getConnection();

			String sql = "SELECT * FROM SINHVIEN";

			PreparedStatement ps = conn.prepareStatement(sql);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				Object[] row = {

						rs.getString("MaSV"),

						rs.getString("HoTen"),

						rs.getString("GioiTinh"),

						rs.getString("SDT"),

						rs.getString("MaPhong") };

				model.addRow(row);
			}

		} catch (Exception e) {

			JOptionPane.showMessageDialog(null, e.getMessage());
		}
	}
}