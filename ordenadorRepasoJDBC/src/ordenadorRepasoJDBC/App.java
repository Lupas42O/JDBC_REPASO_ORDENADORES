package ordenadorRepasoJDBC;

import java.awt.EventQueue;
import java.awt.Label;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JFrame;
import javax.swing.JScrollPane;

import ordenadorRepasoJDBC.ConnectionSingleton;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;

public class App {
	Connection con;
	private JFrame frame;
	private JTable table;
	private JTextField textId;
	private JTextField textRam;
	private JTextField textDisco;
	private JTextField textPuertos;
	private JTextField textPrecio;
	private JTextField textUnidades;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					App window = new App();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
						}
		});
	}

	/**
	 * Create the application.
	 */
	public App() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	void mostrarTabla(DefaultTableModel model, JLabel lblStock, JLabel lblGanancias) {
		try {
			double total = 0;
			model.setRowCount(0);
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM ordenadores");
			while (rs.next()) {
				Object[] row = new Object[6];
				row[0] = rs.getInt("id");
				row[1] = rs.getInt("tam_ram");
				row[2] = rs.getInt("tam_disc");
				row[3] = rs.getInt("puertos");
				row[4] = rs.getDouble("precio");
				row[5] = rs.getInt("unidades");
				total += rs.getDouble("precio") * rs.getInt("unidades");
				model.addRow(row);
			}
			ResultSet rsStock = stmt.executeQuery("SELECT SUM(unidades) FROM ordenadores");
			rsStock.next();
			lblStock.setText(rsStock.getString(1));
			lblGanancias.setText(String.valueOf(total));
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void initialize() {

		try {
			con = ConnectionSingleton.getConnection();

			frame = new JFrame();
			frame.setBounds(100, 100, 712, 502);
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.getContentPane().setLayout(null);

			DefaultTableModel model = new DefaultTableModel();
			model.addColumn("ID");
			model.addColumn("Tam. RAM");
			model.addColumn("Tam. Disco");
			model.addColumn("Nº puertos USB");
			model.addColumn("Precio");
			model.addColumn("Unidades");

			table = new JTable(model);
			table.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					int index = table.getSelectedRow();
					TableModel model2 = table.getModel();

					textId.setText(model.getValueAt(index, 0).toString());
					textRam.setText(model.getValueAt(index, 1).toString());
					textDisco.setText(model.getValueAt(index, 2).toString());
					textPuertos.setText(model.getValueAt(index, 3).toString());
					textPrecio.setText(model.getValueAt(index, 4).toString());
					textUnidades.setText(model.getValueAt(index, 5).toString());
				}
			});

			JScrollPane scrollPane = new JScrollPane(table);
			scrollPane.setBounds(34, 12, 462, 202);
			frame.getContentPane().add(scrollPane);
			

			JLabel lblId = new JLabel("Id:");
			lblId.setBounds(44, 234, 60, 17);
			frame.getContentPane().add(lblId);

			JLabel lblTamaoRam = new JLabel("Tamaño RAM:");
			lblTamaoRam.setBounds(34, 267, 84, 17);
			frame.getContentPane().add(lblTamaoRam);

			JLabel lblTamaoDisco = new JLabel("Tamaño Disco:");
			lblTamaoDisco.setBounds(34, 296, 99, 17);
			frame.getContentPane().add(lblTamaoDisco);
			
			JLabel lblUnidadesTotales = new JLabel("Unidades totales:");
			lblUnidadesTotales.setBounds(455, 267, 105, 17);
			frame.getContentPane().add(lblUnidadesTotales);
			
			JLabel lblStockTotal = new JLabel("");
			lblStockTotal.setBounds(492, 296, 60, 17);
			frame.getContentPane().add(lblStockTotal);
			
			JLabel lblGananciasAlVender = new JLabel("Ganancias al vender todo:");
			lblGananciasAlVender.setBounds(455, 329, 171, 17);
			frame.getContentPane().add(lblGananciasAlVender);

			
			textId = new JTextField();
			textId.setEditable(false);
			textId.setBounds(147, 226, 114, 21);
			frame.getContentPane().add(textId);
			textId.setColumns(10);

			textRam = new JTextField();
			textRam.setBounds(147, 265, 114, 21);
			frame.getContentPane().add(textRam);
			textRam.setColumns(10);

			textDisco = new JTextField();
			textDisco.setBounds(147, 294, 114, 21);
			frame.getContentPane().add(textDisco);
			textDisco.setColumns(10);

			JLabel lblPuertosUsb = new JLabel("Puertos USB:");
			lblPuertosUsb.setBounds(34, 329, 84, 17);
			frame.getContentPane().add(lblPuertosUsb);

			textPuertos = new JTextField();
			textPuertos.setBounds(147, 327, 114, 21);
			frame.getContentPane().add(textPuertos);
			textPuertos.setColumns(10);

			JLabel lblPrecio = new JLabel("Precio:");
			lblPrecio.setBounds(34, 362, 60, 17);
			frame.getContentPane().add(lblPrecio);
			
			JLabel lblGanancias = new JLabel("");
			lblGanancias.setBounds(492, 382, 60, 17);
			frame.getContentPane().add(lblGanancias);
			
			JLabel lblUnidades = new JLabel("Unidades:");
			lblUnidades.setBounds(34, 396, 60, 17);
			frame.getContentPane().add(lblUnidades);

			textPrecio = new JTextField();
			textPrecio.setBounds(147, 360, 114, 21);
			frame.getContentPane().add(textPrecio);
			textPrecio.setColumns(10);

			textUnidades = new JTextField();
			textUnidades.setBounds(147, 394, 114, 21);
			frame.getContentPane().add(textUnidades);
			textUnidades.setColumns(10);
			
			mostrarTabla(model,lblStockTotal,lblGanancias);
			
			JButton btnInsertar = new JButton("Insertar");
			btnInsertar.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					try {
						if (textRam.getText().isEmpty()) {
							JOptionPane.showMessageDialog(null, "El campo de tamaño ram esta vacío");
						} else if (Integer.parseInt(textRam.getText()) != 2 && Integer.parseInt(textRam.getText()) != 4
								&& Integer.parseInt(textRam.getText()) != 8
								&& + +Integer.parseInt(textRam.getText()) != 16
								&& Integer.parseInt(textRam.getText()) != 32) {
							JOptionPane.showMessageDialog(null, "La ram no es válida, debe  ser 2, 4 ,8, 16 o 32");
						} else if (!textRam.getText().matches("\\d{1,2}")) {
							JOptionPane.showMessageDialog(null,
									"El campo de tamaño ram debe contener únicamente dígitos (máximo 2) ");
						} else if (textDisco.getText().isEmpty()) {
							JOptionPane.showMessageDialog(null, "El campo de tamaño de disco esta vacío");
						} else if (!textDisco.getText().matches("\\d{2,4}")) {
							JOptionPane.showMessageDialog(null,
									"El campo de tamaño de disco debe contener entre 2 y 4 dígitos");
						} else if (textPuertos.getText().isEmpty()) {
							JOptionPane.showMessageDialog(null, "El campo de Nº de puertos USB esta vacío");
						} else if (!textPuertos.getText().matches("\\d{1,2}")) {
							JOptionPane.showMessageDialog(null,
									"El campo de Nº puertos USB debe contener 1 o 2 dígitos");
						} else if (textPrecio.getText().isEmpty()) {
							JOptionPane.showMessageDialog(null, "El campo de precio esta vacío");
						} else if (!textPrecio.getText().matches("\\d+(\\.\\d+)?")) {
							JOptionPane.showMessageDialog(null,
									"El campo de precio debe tener un número decimal (con el punto)");
						} else if (textUnidades.getText().isEmpty()) {
							JOptionPane.showMessageDialog(null, "El campo de unidades esta vacío");
						} else if (!textUnidades.getText().matches("\\d+")) {
							JOptionPane.showMessageDialog(null, "El campo de unidades debe contener un número entero");
						} else {
							PreparedStatement pstmt = con.prepareStatement(
									"INSERT INTO ordenadores(tam_ram, tam_disc, puertos, precio, unidades) VALUES (?,?,?,?,?)");
							pstmt.setInt(1, Integer.parseInt(textRam.getText()));
							pstmt.setInt(2, Integer.parseInt(textDisco.getText()));
							pstmt.setInt(3, Integer.parseInt(textPuertos.getText()));
							pstmt.setDouble(4, Double.parseDouble(textPrecio.getText()));
							pstmt.setInt(5, Integer.parseInt(textUnidades.getText()));
							pstmt.executeUpdate();
							pstmt.close();
							mostrarTabla(model, lblStockTotal, lblGanancias);
						}
					} catch (SQLException ex) {
						ex.printStackTrace();
					}

				}
			});
			btnInsertar.setBounds(303, 262, 105, 27);
			frame.getContentPane().add(btnInsertar);

			JButton btnActualizar = new JButton("Actualizar");
			btnActualizar.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					try {
						if (textRam.getText().isEmpty()) {
							JOptionPane.showMessageDialog(null, "El campo de tamaño ram esta vacío");
						} else if (Integer.parseInt(textRam.getText()) != 2 && Integer.parseInt(textRam.getText()) != 4
								&& Integer.parseInt(textRam.getText()) != 8
								&& + +Integer.parseInt(textRam.getText()) != 16
								&& Integer.parseInt(textRam.getText()) != 32) {
							JOptionPane.showMessageDialog(null, "La ram no es válida, debe  ser 2, 4 ,8, 16 o 32");
						} else if (!textRam.getText().matches("\\d{1,2}")) {
							JOptionPane.showMessageDialog(null,
									"El campo de tamaño ram debe contener únicamente dígitos (máximo 2) ");
						} else if (textDisco.getText().isEmpty()) {
							JOptionPane.showMessageDialog(null, "El campo de tamaño de disco esta vacío");
						} else if (!textDisco.getText().matches("\\d{2,4}")) {
							JOptionPane.showMessageDialog(null,
									"El campo de tamaño de disco debe contener entre 2 y 4 dígitos");
						} else if (textPuertos.getText().isEmpty()) {
							JOptionPane.showMessageDialog(null, "El campo de Nº de puertos USB esta vacío");
						} else if (!textPuertos.getText().matches("\\d{1,2}")) {
							JOptionPane.showMessageDialog(null,
									"El campo de Nº puertos USB debe contener 1 o 2 dígitos");
						} else if (textPrecio.getText().isEmpty()) {
							JOptionPane.showMessageDialog(null, "El campo de precio esta vacío");
						} else if (!textPrecio.getText().matches("\\d+(\\.\\d+)?")) {
							JOptionPane.showMessageDialog(null,
									"El campo de precio debe tener un número decimal (con el punto)");
						} else if (textUnidades.getText().isEmpty()) {
							JOptionPane.showMessageDialog(null, "El campo de unidades esta vacío");
						} else if (!textUnidades.getText().matches("\\d+")) {
							JOptionPane.showMessageDialog(null, "El campo de unidades debe contener un número entero");
						} else {
							PreparedStatement pstmt = con.prepareStatement(
									"UPDATE ordenadores SET  tam_ram = ?, tam_disc = ?, puertos = ?, precio = ?, unidades = ? WHERE id = ?");
							pstmt.setInt(1, Integer.parseInt(textRam.getText()));
							pstmt.setInt(2, Integer.parseInt(textDisco.getText()));
							pstmt.setInt(3, Integer.parseInt(textPuertos.getText()));
							pstmt.setDouble(4, Double.parseDouble(textPrecio.getText()));
							pstmt.setInt(5, Integer.parseInt(textUnidades.getText()));
							pstmt.setInt(6, Integer.parseInt(textId.getText()));
							pstmt.executeUpdate();
							pstmt.close();
							mostrarTabla(model, lblStockTotal, lblGanancias);
						}
					} catch (SQLException ex) {
						ex.printStackTrace();
					}
				}
			});
			btnActualizar.setBounds(303, 324, 105, 27);
			frame.getContentPane().add(btnActualizar);
			
			JButton btnBorrar = new JButton("Borrar");
			btnBorrar.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					try {
						PreparedStatement pstmt = con.prepareStatement("DELETE FROM ordenadores WHERE id = ?");
						pstmt.setInt(1, Integer.parseInt(textId.getText()));
						pstmt.executeUpdate();
						pstmt.close();
						mostrarTabla(model, lblStockTotal, lblGanancias);
					}catch(SQLException ex) {ex.printStackTrace();}
				}
			});
			btnBorrar.setBounds(303, 391, 105, 27);
			frame.getContentPane().add(btnBorrar);
			
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
