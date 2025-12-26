package doan;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import com.mysql.jdbc.PreparedStatement;

import net.proteanit.sql.DbUtils;
import java.awt.Toolkit;

public class point extends JFrame {

	private JPanel contentPane;
	private JTextField textFieldsearch;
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
					point frame = new point();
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
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	public void Inserttable() {
		try {
			connectDB();
			pst=(PreparedStatement) conn.prepareStatement("Select ID,Name,Gender,Class,Diligent,Practice,Mid,Final From manage");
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
	public point() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\hungcuong\\\u1EA3nh\\23.png"));
		connectDB();
		setUndecorated(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 938, 497);
		contentPane = new JPanel();
		contentPane.setForeground(new Color(255, 255, 255));
		contentPane.setBackground(SystemColor.scrollbar);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setForeground(new Color(255, 255, 255));
		panel.setBackground(new Color(0, 128, 128));
		panel.setBounds(0, 0, 961, 122);
		contentPane.add(panel);
		panel.setLayout(null);
		
		textFieldsearch = new JTextField();
		textFieldsearch.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent arg0) {
				try {
					connectDB();
					String query = "Select ID,Name,Gender,Class,Diligent,Practice,Mid,Final From manage where ID = ?";
					pst = (PreparedStatement) conn.prepareStatement(query);
					pst.setString(1,textFieldsearch.getText());
					rs = pst.executeQuery();
					table.setModel(DbUtils.resultSetToTableModel(rs));
					pst.close();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
		textFieldsearch.setBorder(null);
		textFieldsearch.setCaretColor(new Color(255, 255, 255));
		textFieldsearch.setAutoscrolls(false);
		textFieldsearch.setSelectedTextColor(new Color(255, 255, 255));
		textFieldsearch.setSelectionColor(new Color(255, 255, 255));
		textFieldsearch.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		textFieldsearch.setForeground(new Color(255, 255, 255));
		textFieldsearch.setDisabledTextColor(new Color(255, 255, 255));
		textFieldsearch.setBackground(new Color(0, 128, 128));
		textFieldsearch.setBounds(350, 41, 216, 20);
		panel.add(textFieldsearch);
		textFieldsearch.setColumns(10);
		
		JLabel lblId = new JLabel("ID");
		lblId.setForeground(Color.WHITE);
		lblId.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblId.setBounds(309, 25, 31, 49);
		panel.add(lblId);
		
		JSeparator separator = new JSeparator();
		separator.setForeground(new Color(255, 255, 255));
		separator.setBounds(350, 61, 216, 2);
		panel.add(separator);
		
		JLabel lblHome = new JLabel("Back");
		lblHome.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblHome.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				student st = new student();
				st.setVisible(true);
				st.setLocationRelativeTo(null);
				st.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				dispose();
			}
		});
		lblHome.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblHome.setHorizontalTextPosition(SwingConstants.CENTER);
		lblHome.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblHome.setForeground(new Color(255, 255, 255));
		lblHome.setHorizontalAlignment(SwingConstants.CENTER);
		lblHome.setIcon(new ImageIcon("C:\\Users\\hungcuong\\\u1EA3nh\\back.png"));
		lblHome.setBounds(0, 1, 58, 66);
		panel.add(lblHome);
		
		JLabel lblX = new JLabel("X");
		lblX.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblX.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				System.exit(0);
			}
		});
		lblX.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblX.setForeground(Color.WHITE);
		lblX.setHorizontalAlignment(SwingConstants.CENTER);
		lblX.setBounds(887, 11, 46, 34);
		panel.add(lblX);
		
		JLabel label_1 = new JLabel("-");
		label_1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		label_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				setState(JFrame.ICONIFIED);
			}
		});
		label_1.setHorizontalAlignment(SwingConstants.CENTER);
		label_1.setForeground(Color.WHITE);
		label_1.setFont(new Font("Tahoma", Font.BOLD, 25));
		label_1.setBounds(857, 11, 38, 34);
		panel.add(label_1);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(0, 119, 938, 378);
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
