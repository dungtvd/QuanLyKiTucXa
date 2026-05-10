package view;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import dao.PhongDAO;
import database.DBConnection;
import model.Phong;
import view.SinhVienForm;

public class PhongForm extends JFrame {

	private static final long serialVersionUID = 1L;

	private JPanel contentPane;

	private JTextField txtMaPhong;
	private JTextField txtSoNguoi;
	private JTextField txtTenPhong;
	private JTextField txtTimKiem;
	private JTextField txtSucChua;

	private JTable tablePhong;

	public static void main(String[] args) {

		EventQueue.invokeLater(new Runnable() {

			public void run() {

				try {

					PhongForm frame = new PhongForm();

					frame.setVisible(true);

				} catch (Exception e) {

					e.printStackTrace();
				}
			}
		});
	}

	public PhongForm() {

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		setBounds(100, 100, 711, 488);

		contentPane = new JPanel();

		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);

		contentPane.setLayout(null);

		JLabel lblMaPhong = new JLabel("Mã Phòng");

		lblMaPhong.setBounds(32, 24, 72, 14);

		contentPane.add(lblMaPhong);

		txtMaPhong = new JTextField();

		txtMaPhong.setBounds(102, 21, 86, 20);

		contentPane.add(txtMaPhong);

		JLabel lblSoNguoi = new JLabel("Số Người");

		lblSoNguoi.setBounds(32, 70, 72, 14);

		contentPane.add(lblSoNguoi);

		txtSoNguoi = new JTextField();

		txtSoNguoi.setEditable(false);

		txtSoNguoi.setBounds(102, 64, 86, 20);

		contentPane.add(txtSoNguoi);

		JLabel lblTenPhong = new JLabel("Tên Phòng");

		lblTenPhong.setBounds(358, 24, 88, 14);

		contentPane.add(lblTenPhong);

		txtTenPhong = new JTextField();

		txtTenPhong.setBounds(433, 21, 86, 20);

		contentPane.add(txtTenPhong);

		JLabel lblSucChua = new JLabel("Sức Chứa");

		lblSucChua.setBounds(358, 70, 72, 14);

		contentPane.add(lblSucChua);

		txtSucChua = new JTextField();

		txtSucChua.setBounds(433, 64, 86, 20);

		contentPane.add(txtSucChua);

		JButton btnThem = new JButton("Thêm");

		btnThem.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				try {

					String maPhong = txtMaPhong.getText().trim();

					String tenPhong = txtTenPhong.getText().trim();

					String sucChuaText = txtSucChua.getText().trim();

					if (maPhong.isEmpty() || tenPhong.isEmpty() || sucChuaText.isEmpty()) {

						JOptionPane.showMessageDialog(null, "Không được để trống");

						return;
					}

					if (!maPhong.matches("^P[0-9]+$")) {

						JOptionPane.showMessageDialog(null, "Mã phòng phải bắt đầu bằng chữ P");

						return;
					}

					int sucChua = Integer.parseInt(sucChuaText);

					if (sucChua <= 0) {

						JOptionPane.showMessageDialog(null, "Sức chứa phải > 0");

						return;
					}

					Connection conn = DBConnection.getConnection();

					String checkSQL = "SELECT * FROM PHONG WHERE MaPhong = ?";

					PreparedStatement checkPS = conn.prepareStatement(checkSQL);

					checkPS.setString(1, maPhong);

					ResultSet rs = checkPS.executeQuery();

					if (rs.next()) {

						JOptionPane.showMessageDialog(null, "Mã phòng đã tồn tại");

						return;
					}

					Phong p = new Phong(maPhong, tenPhong, sucChua, 0);

					PhongDAO dao = new PhongDAO();

					boolean check = dao.themPhong(p);

					if (check) {

						JOptionPane.showMessageDialog(null, "Thêm thành công");

						loadTable();

						clearForm();

					} else {

						JOptionPane.showMessageDialog(null, "Thêm thất bại");
					}

				} catch (NumberFormatException ex) {

					JOptionPane.showMessageDialog(null, "Sức chứa phải là số");

				} catch (Exception ex) {

					ex.printStackTrace();

					JOptionPane.showMessageDialog(null, "Lỗi hệ thống");
				}
			}
		});

		btnThem.setBounds(69, 126, 77, 23);

		contentPane.add(btnThem);

		JButton btnSua = new JButton("Sửa");

		btnSua.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				try {

					String maPhong = txtMaPhong.getText().trim();

					String tenPhong = txtTenPhong.getText().trim();

					String sucChuaText = txtSucChua.getText().trim();

					String soNguoiText = txtSoNguoi.getText().trim();

					if (maPhong.isEmpty() || tenPhong.isEmpty() || sucChuaText.isEmpty()) {

						JOptionPane.showMessageDialog(null, "Không được để trống");

						return;
					}

					int sucChua = Integer.parseInt(sucChuaText);

					int soNguoi = Integer.parseInt(soNguoiText);

					if (sucChua <= 0) {

						JOptionPane.showMessageDialog(null, "Sức chứa phải > 0");

						return;
					}

					if (sucChua < soNguoi) {

						JOptionPane.showMessageDialog(null, "Sức chứa không được nhỏ hơn số người");

						return;
					}

					Phong p = new Phong(maPhong, tenPhong, sucChua, soNguoi);

					PhongDAO dao = new PhongDAO();

					boolean check = dao.suaPhong(p);

					if (check) {

						JOptionPane.showMessageDialog(null, "Sửa thành công");

						loadTable();

						clearForm();

						txtMaPhong.setEditable(true);

					} else {

						JOptionPane.showMessageDialog(null, "Sửa thất bại");
					}

				} catch (NumberFormatException ex) {

					JOptionPane.showMessageDialog(null, "Dữ liệu phải là số");

				} catch (Exception ex) {

					ex.printStackTrace();

					JOptionPane.showMessageDialog(null, "Lỗi hệ thống");
				}
			}
		});

		btnSua.setBounds(204, 126, 72, 23);

		contentPane.add(btnSua);

		JButton btnXoa = new JButton("Xóa");

		btnXoa.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				try {

					String maPhong = txtMaPhong.getText().trim();

					String soNguoiText = txtSoNguoi.getText().trim();

					if (maPhong.isEmpty()) {

						JOptionPane.showMessageDialog(null, "Vui lòng chọn phòng");

						return;
					}

					int soNguoi = Integer.parseInt(soNguoiText);

					if (soNguoi > 0) {

						JOptionPane.showMessageDialog(null, "Không thể xóa phòng còn sinh viên");

						return;
					}

					int choose = JOptionPane.showConfirmDialog(null, "Bạn có muốn xóa không?");

					if (choose == 0) {

						PhongDAO dao = new PhongDAO();

						boolean check = dao.xoaPhong(maPhong);

						if (check) {

							JOptionPane.showMessageDialog(null, "Xóa thành công");

							loadTable();

							clearForm();

							txtMaPhong.setEditable(true);

						} else {

							JOptionPane.showMessageDialog(null, "Xóa thất bại");
						}
					}

				} catch (Exception ex) {

					ex.printStackTrace();

					JOptionPane.showMessageDialog(null, "Lỗi hệ thống");
				}
			}
		});

		btnXoa.setBounds(342, 126, 77, 23);

		contentPane.add(btnXoa);

		JButton btnLamMoi = new JButton("Làm Mới");

		btnLamMoi.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				clearForm();

				loadTable();

				txtMaPhong.setEditable(true);

				tablePhong.clearSelection();
			}
		});

		btnLamMoi.setBounds(473, 126, 89, 23);

		contentPane.add(btnLamMoi);

		JLabel lblTuKhoa = new JLabel("Từ khóa");

		lblTuKhoa.setBounds(69, 174, 60, 14);

		contentPane.add(lblTuKhoa);

		txtTimKiem = new JTextField();

		txtTimKiem.setBounds(125, 171, 324, 20);

		contentPane.add(txtTimKiem);

		JButton btnTimKiem = new JButton("Tìm Kiếm");

		btnTimKiem.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				String keyword = txtTimKiem.getText().trim();

				search(keyword);
			}
		});

		btnTimKiem.setBounds(473, 170, 89, 23);

		contentPane.add(btnTimKiem);

		JLabel lblDuLieu = new JLabel("Dữ liệu");

		lblDuLieu.setBounds(32, 217, 60, 14);

		contentPane.add(lblDuLieu);

		JScrollPane scrollPane = new JScrollPane();

		scrollPane.setBounds(82, 217, 480, 165);

		contentPane.add(scrollPane);

		tablePhong = new JTable();

		tablePhong.addMouseListener(new MouseAdapter() {

			@Override
			public void mouseClicked(MouseEvent e) {

				int row = tablePhong.getSelectedRow();

				txtMaPhong.setText(tablePhong.getValueAt(row, 0).toString());

				txtTenPhong.setText(tablePhong.getValueAt(row, 1).toString());

				txtSucChua.setText(tablePhong.getValueAt(row, 2).toString());

				txtSoNguoi.setText(tablePhong.getValueAt(row, 3).toString());

				txtMaPhong.setEditable(false);
			}
		});

		tablePhong.setModel(new DefaultTableModel(

				new Object[][] {},

				new String[] { "Mã Phòng", "Tên Phòng", "Sức Chứa", "Số Người Hiện Tại", "Trạng Thái" }));

		scrollPane.setViewportView(tablePhong);

		JButton btnSinhVien = new JButton("Quản Lý Sinh Viên");
		btnSinhVien.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new SinhVienForm();

				dispose();
			}
		});
		btnSinhVien.setBounds(539, 20, 146, 23);
		contentPane.add(btnSinhVien);

		loadTable();

		setVisible(true);
	}

	public void loadTable() {

		try {

			DefaultTableModel model = (DefaultTableModel) tablePhong.getModel();

			model.setRowCount(0);

			Connection conn = DBConnection.getConnection();

			String sql = "SELECT * FROM PHONG";

			PreparedStatement ps = conn.prepareStatement(sql);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				int sucChua = rs.getInt("SucChua");

				int soNguoi = rs.getInt("SoNguoiHienTai");

				String trangThai = "";

				if (soNguoi >= sucChua) {

					trangThai = "Đầy";

				} else {

					trangThai = "Còn chỗ";
				}

				Object[] row = {

						rs.getString("MaPhong"),

						rs.getString("TenPhong"),

						sucChua,

						soNguoi,

						trangThai };

				model.addRow(row);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public void search(String maPhong) {

		try {

			DefaultTableModel model = (DefaultTableModel) tablePhong.getModel();

			model.setRowCount(0);

			Connection conn = DBConnection.getConnection();

			String sql = "SELECT * FROM PHONG " + "WHERE MaPhong LIKE ?";

			PreparedStatement ps = conn.prepareStatement(sql);

			ps.setString(1, "%" + maPhong + "%");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				int sucChua = rs.getInt("SucChua");

				int soNguoi = rs.getInt("SoNguoiHienTai");

				String trangThai = "";

				if (soNguoi >= sucChua) {

					trangThai = "Đầy";

				} else {

					trangThai = "Còn chỗ";
				}

				Object[] row = {

						rs.getString("MaPhong"),

						rs.getString("TenPhong"),

						sucChua,

						soNguoi,

						trangThai };

				model.addRow(row);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public void clearForm() {

		txtMaPhong.setText("");

		txtTenPhong.setText("");

		txtSucChua.setText("");

		txtSoNguoi.setText("");

		txtTimKiem.setText("");

		txtMaPhong.requestFocus();
	}
}