package doan;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.mysql.jdbc.PreparedStatement;

import net.proteanit.sql.DbUtils;

import java.awt.Color;
import java.awt.SystemColor;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import javax.swing.JSeparator;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.Font;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Toolkit;

public class delete extends JFrame {

	private JPanel contentPane;
	private JTextField textField;
	private JTable table;
	private Connection conn;
	private Statement stat;
	private PreparedStatement pst;
	private ResultSet rs;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					delete frame = new delete();
					frame.setLocationRelativeTo(null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	public void connectDB() {
		try {
			Class.forName("com.mysql.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "anhkhoa121");
			System.out.println("Connect Sucess");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	public void Inserttable() {
		try {
			connectDB();
			pst=(PreparedStatement) conn.prepareStatement("Select * From manage");
			rs = pst.executeQuery();
			table.setModel(DbUtils.resultSetToTableModel(rs));
			conn.close();
			rs.close();
			pst.close();
		} catch (Exception e2) {
			// TODO: handle exception
			e2.printStackTrace();
		}
	}

	/**
	 * Create the frame.
	 */
	public delete() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\hungcuong\\\u1EA3nh\\23.png"));
		connectDB();
		setUndecorated(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 947, 502);
		contentPane = new JPanel();
		contentPane.setBackground(SystemColor.scrollbar);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 947, 136);
		panel.setBackground(new Color(0, 128, 128));
		contentPane.add(panel);
		panel.setLayout(null);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(367, 45, 223, 2);
		separator.setForeground(Color.WHITE);
		separator.setBackground(Color.WHITE);
		panel.add(separator);
		
		textField = new JTextField();
		textField.setBounds(367, 25, 223, 20);
		textField.setCaretColor(new Color(255, 255, 255));
		textField.setForeground(new Color(255, 255, 255));
		textField.setBackground(new Color(0, 128, 128));
		textField.setBorder(null);
		panel.add(textField);
		textField.setColumns(10);
		
		JLabel lblX = new JLabel("X");
		lblX.setBounds(901, 0, 46, 33);
		lblX.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				System.exit(0);
			}
		});
		lblX.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblX.setForeground(new Color(255, 255, 255));
		lblX.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblX.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(lblX);
		
		JLabel label_1 = new JLabel("-");
		label_1.setBounds(875, 0, 33, 33);
		label_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				setState(JFrame.ICONIFIED);
			}
		});
		label_1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		label_1.setHorizontalAlignment(SwingConstants.CENTER);
		label_1.setForeground(Color.WHITE);
		label_1.setFont(new Font("Tahoma", Font.BOLD, 25));
		panel.add(label_1);
		
		JLabel lblHome = new JLabel("Home");
		lblHome.setBounds(0, 0, 56, 62);
		lblHome.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblHome.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				Teacher ts = new Teacher();
				ts.setVisible(true);
				ts.setLocationRelativeTo(null);
				ts.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				dispose();
			}
		});
		lblHome.setVerticalAlignment(SwingConstants.BOTTOM);
		lblHome.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblHome.setIcon(new ImageIcon("C:\\Users\\hungcuong\\\u1EA3nh\\Picture28.png"));
		lblHome.setHorizontalTextPosition(SwingConstants.CENTER);
		lblHome.setForeground(new Color(255, 255, 255));
		lblHome.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblHome.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(lblHome);
		
		JLabel lblId = new JLabel("ID");
		lblId.setBounds(324, 24, 33, 20);
		lblId.setHorizontalAlignment(SwingConstants.CENTER);
		lblId.setForeground(new Color(255, 255, 255));
		lblId.setFont(new Font("Times New Roman", Font.BOLD, 15));
		panel.add(lblId);
		
		JButton btnNewButton = new JButton("Delete");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				try {
					connectDB();
					stat =conn.createStatement();
					int n =stat.executeUpdate("delete from manage where ID='"+textField.getText()+"'");
					if(n>0) JOptionPane.showConfirmDialog(null, "Delete ID:"+textField.getText()+"");
					else JOptionPane.showMessageDialog(null, "Fail");
					conn.close();
					stat.close();
				} catch (Exception e2) {
					// TODO: handle exception
					e2.printStackTrace();
				}
				Inserttable();
			}
		});
		btnNewButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setBorder(null);
		btnNewButton.setBackground(new Color(0, 128, 128));
		btnNewButton.setIcon(new ImageIcon("C:\\Users\\hungcuong\\\u1EA3nh\\Picture21.png"));
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton.setBounds(377, 58, 204, 54);
		panel.add(btnNewButton);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(0, 138, 947, 364);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setSurrendersFocusOnKeystroke(true);
        table.setRowHeight(20);
        table.setShowGrid(false);
        table.setAutoCreateRowSorter(true);
        table.setShowVerticalLines(false);
		scrollPane.setViewportView(table);
		 Inserttable();
	}
}
