package doan;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import com.mysql.jdbc.PreparedStatement;

import net.proteanit.sql.DbUtils;

import java.awt.Color;
import java.awt.SystemColor;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
import java.awt.Cursor;
import javax.swing.JTextField;
import javax.swing.JSeparator;
import javax.swing.JRadioButton;
import javax.swing.UIManager;
import java.util.Locale;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import java.awt.Toolkit;
import javax.swing.DefaultComboBoxModel;
import javax.swing.border.BevelBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.border.LineBorder;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;

public class updatetc extends JFrame {

	private JPanel contentPane;
	private JTextField name;
	private JTextField cc;
	private JTextField bt;
	private JTextField gk;
	private JTextField ck;
	private Connection conn;
	private PreparedStatement pst;
	private JComboBox comboBoxSubject;
	private JButton btnAddNew;
	private JTextField id;
	private JTable table;
	JComboBox comboBoxclass;
	ResultSet rs;
	String mm,xl,cl; 
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					updatetc frame = new updatetc();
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
	public void combox() {
		try {
			connectDB();
			pst = (PreparedStatement) conn.prepareStatement("Select DISTINCT Subject From subject");
			rs = pst.executeQuery();
			while (rs.next()) {
				comboBoxSubject.addItem(rs.getString("Subject"));
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	public void comboxclass() {
		try {
			connectDB();
			pst = (PreparedStatement) conn.prepareStatement("Select DISTINCT Class From manage");
			rs = pst.executeQuery();
			while (rs.next()) {
				comboBoxclass.addItem(rs.getString("Class"));
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	public  void Inserttable() {
		try {
			connectDB();
			pst=(PreparedStatement) conn.prepareStatement("Select b.ID,a.Name,a.Class,c.Subject,b.CC,b.BT,b.GK,b.CK,b.TB,b.DC,b.XL "
					+ "From manage a INNER JOIN point b on a.ID=b.ID INNER JOIN subject c on b.IDS=c.IDS where a.Class='"+cl+"' and b.IDS='"+mm+"'");
			ResultSet rs = pst.executeQuery();
			table.setModel(DbUtils.resultSetToTableModel(rs));
			conn.close();
			rs.close();
			pst.close();
		} catch (Exception e2) {
			// TODO: handle exception
			e2.printStackTrace();
		}
	}
	public float tb() {
		int c = Integer.parseInt(cc.getText());
		int b = Integer.parseInt(bt.getText());
		int g = Integer.parseInt(gk.getText());
		int f = Integer.parseInt(ck.getText());
		return (float) (c*0.1+b*0.2+g*0.2+f*0.5) ;
	}
	public String kt() {
		String d = null;
		if (tb()<4) {
			d="F";
			xl="Yếu";
		}else if (tb()>=4 && tb()<5.5) {
			d="D";
			xl="Trung Bình";
		} else if(tb()>=5.5 && tb()<7.0){
			d="C";
			xl="Trung Bình";
		}else if (tb()>=7 & tb()<8.5) {
			d="B";
			xl="Khá";
		} else if(tb()>=8.5 && tb()<9.5){
			d="A";
			xl="Giỏi";
		}else {
			d="A";
			xl="Xuất Sắc";
		}
		return d;
	}
	/**
	 * Create the frame.
	 */
	public updatetc() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\hungcuong\\\u1EA3nh\\23.png"));
		connectDB();
		setUndecorated(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 918, 546);
		contentPane = new JPanel();
		contentPane.setFont(new Font("Times New Roman", Font.BOLD, 11));
		contentPane.setBackground(SystemColor.scrollbar);
		contentPane.setBorder(null);
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 918, 116);
		panel.setBackground(new Color(0, 128, 128));
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblX = new JLabel("X");
		lblX.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblX.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				System.exit(0);
			}
		});
		lblX.setForeground(SystemColor.text);
		lblX.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblX.setHorizontalAlignment(SwingConstants.CENTER);
		lblX.setBounds(891, 2, 24, 29);
		panel.add(lblX);
		
		JLabel label = new JLabel("-");
		label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		label.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				setState(JFrame.ICONIFIED);
			}
		});
		label.setHorizontalAlignment(SwingConstants.CENTER);
		label.setForeground(Color.WHITE);
		label.setFont(new Font("Tahoma", Font.BOLD, 25));
		label.setBounds(873, 0, 17, 29);
		panel.add(label);
		
		JLabel lblHome = new JLabel("Back");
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
		lblHome.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblHome.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblHome.setHorizontalTextPosition(SwingConstants.CENTER);
		lblHome.setIcon(new ImageIcon("C:\\Users\\hungcuong\\\u1EA3nh\\back.png"));
		lblHome.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblHome.setForeground(SystemColor.text);
		lblHome.setHorizontalAlignment(SwingConstants.CENTER);
		lblHome.setBounds(0, 0, 56, 65);
		panel.add(lblHome);
		
		btnAddNew = new JButton(" Save");
		btnAddNew.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnAddNew.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if (id.equals("")||name.equals("")) {
					JOptionPane.showMessageDialog(null,"Please enter full information");
				} else {
				try {
					if(comboBoxSubject.getSelectedItem().equals("Java")) mm="JA";
					if(comboBoxSubject.getSelectedItem().equals("Công Nghệ Web")) mm="Wb";
					if(comboBoxSubject.getSelectedItem().equals("Cấu Trúc Dữ Liệu & Giải Thuật")) mm="GT";
					connectDB();
					pst =  (PreparedStatement) conn.prepareStatement("Update point set CC=?,BT=?,GK=?,CK=?,TB=?,DC=?,XL=? where ID=? and IDS=?");
					pst.setString(1, cc.getText());
					pst.setString(2, bt.getText());
					pst.setString(3, gk.getText());
					pst.setString(4, ck.getText());
					pst.setString(5, String.valueOf(tb()));
					pst.setString(6, kt());
					pst.setString(7, xl);
					pst.setString(8, id.getText());
					pst.setString(9, mm);
					if (pst.executeUpdate()>0) {
						JOptionPane.showMessageDialog(null,"Update Succes");
						Inserttable();
					}else JOptionPane.showMessageDialog(null, "Update Failed ");
				} catch (Exception e2) {
					// TODO: handle exception
					e2.printStackTrace();
				}
				}
			}
		});
		
		JLabel lblClickHereTo = new JLabel("Click  here to Save");
		lblClickHereTo.setForeground(SystemColor.text);
		lblClickHereTo.setFont(new Font("Tahoma", Font.ITALIC, 11));
		lblClickHereTo.setHorizontalAlignment(SwingConstants.CENTER);
		lblClickHereTo.setBounds(498, 87, 195, 20);
		panel.add(lblClickHereTo);
		btnAddNew.setIcon(new ImageIcon("C:\\Users\\hungcuong\\eclipse-workspace\\Doancoso\\img\\e.png"));
		btnAddNew.setBackground(new Color(0, 128, 128));
		btnAddNew.setForeground(SystemColor.text);
		btnAddNew.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnAddNew.setBorder(null);
		btnAddNew.setBounds(525, 10, 140, 76);
		panel.add(btnAddNew);
		
		JLabel lblName = new JLabel("Name:");
		lblName.setBounds(100, 40, 48, 21);
		panel.add(lblName);
		lblName.setHorizontalAlignment(SwingConstants.LEFT);
		lblName.setForeground(Color.WHITE);
		lblName.setFont(new Font("Trebuchet MS", Font.BOLD, 15));
		
		name = new JTextField();
		name.setBounds(209, 40, 206, 20);
		panel.add(name);
		name.setForeground(Color.WHITE);
		name.setFont(new Font("Tahoma", Font.PLAIN, 15));
		name.setColumns(10);
		name.setCaretColor(new Color(255, 255, 255));
		name.setBorder(null);
		name.setBackground(new Color(0, 128, 128));
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(209, 61, 206, 2);
		panel.add(separator_1);
		separator_1.setForeground(Color.WHITE);
		
		JLabel label_1 = new JLabel("ID:");
		label_1.setBounds(100, 10, 38, 21);
		panel.add(label_1);
		label_1.setHorizontalAlignment(SwingConstants.LEFT);
		label_1.setForeground(Color.WHITE);
		label_1.setFont(new Font("Trebuchet MS", Font.BOLD, 15));
		
		JSeparator separator_5 = new JSeparator();
		separator_5.setBounds(209, 29, 206, 2);
		panel.add(separator_5);
		separator_5.setForeground(Color.WHITE);
		
		id = new JTextField();
		id.setBounds(209, 9, 206, 20);
		panel.add(id);
		id.setForeground(Color.WHITE);
		id.setFont(new Font("Tahoma", Font.PLAIN, 15));
		id.setColumns(10);
		id.setCaretColor(new Color(255, 255, 255));
		id.setBorder(null);
		id.setBackground(new Color(0, 128, 128));
		
		JLabel lblClass = new JLabel("Class:");
		lblClass.setHorizontalAlignment(SwingConstants.LEFT);
		lblClass.setForeground(Color.WHITE);
		lblClass.setFont(new Font("Trebuchet MS", Font.BOLD, 15));
		lblClass.setBounds(100, 76, 56, 21);
		panel.add(lblClass);
		
		comboBoxclass = new JComboBox();
		comboBoxclass.getSelectedIndex();
		comboBoxclass.setVerifyInputWhenFocusTarget(false);
		comboBoxclass.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				try {
					cl = (String)comboBoxclass.getSelectedItem().toString();
					Inserttable();
				} catch (Exception e) {
					// TODO: handle exception
				}
			}
		});
		comboBoxclass.setForeground(Color.WHITE);
		comboBoxclass.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		comboBoxclass.setBorder(null);
		comboBoxclass.setBackground(new Color(0, 128, 128));
		comboBoxclass.setBounds(209, 74, 206, 27);
		panel.add(comboBoxclass);
		
		JLabel lblDiligent = new JLabel("CC:");
		lblDiligent.setBounds(10, 164, 49, 21);
		contentPane.add(lblDiligent);
		lblDiligent.setHorizontalAlignment(SwingConstants.LEFT);
		lblDiligent.setForeground(Color.BLACK);
		lblDiligent.setFont(new Font("Times New Roman", Font.BOLD, 15));
		
		cc = new JTextField();
		cc.setBounds(77, 160, 143, 20);
		contentPane.add(cc);
		cc.setForeground(new Color(0, 128, 128));
		cc.setFont(new Font("Tahoma", Font.PLAIN, 14));
		cc.setColumns(10);
		cc.setCaretColor(new Color(0, 128, 128));
		cc.setBorder(null);
		cc.setBackground(SystemColor.scrollbar);
		
		JSeparator separator_8 = new JSeparator();
		separator_8.setBounds(77, 184, 143, 2);
		contentPane.add(separator_8);
		separator_8.setForeground(Color.WHITE);
		
		JLabel lblPractice = new JLabel("BT:");
		lblPractice.setBounds(232, 165, 49, 21);
		contentPane.add(lblPractice);
		lblPractice.setHorizontalAlignment(SwingConstants.LEFT);
		lblPractice.setForeground(Color.BLACK);
		lblPractice.setFont(new Font("Times New Roman", Font.BOLD, 15));
		
		bt = new JTextField();
		bt.setBounds(299, 160, 143, 20);
		contentPane.add(bt);
		bt.setForeground(new Color(0, 128, 128));
		bt.setFont(new Font("Tahoma", Font.PLAIN, 14));
		bt.setColumns(10);
		bt.setCaretColor(new Color(0, 128, 128));
		bt.setBorder(null);
		bt.setBackground(SystemColor.scrollbar);
		
		JSeparator separator_9 = new JSeparator();
		separator_9.setBounds(299, 184, 143, 2);
		contentPane.add(separator_9);
		separator_9.setForeground(Color.WHITE);
		
		JLabel lblMidtermPoint = new JLabel("GK:");
		lblMidtermPoint.setBounds(454, 164, 49, 21);
		contentPane.add(lblMidtermPoint);
		lblMidtermPoint.setHorizontalAlignment(SwingConstants.LEFT);
		lblMidtermPoint.setForeground(Color.BLACK);
		lblMidtermPoint.setFont(new Font("Times New Roman", Font.BOLD, 15));
		
		gk = new JTextField();
		gk.setBounds(521, 160, 143, 20);
		contentPane.add(gk);
		gk.setForeground(new Color(0, 128, 128));
		gk.setFont(new Font("Tahoma", Font.PLAIN, 14));
		gk.setColumns(10);
		gk.setCaretColor(new Color(0, 128, 128));
		gk.setBorder(null);
		gk.setBackground(SystemColor.scrollbar);
		
		JSeparator separator_10 = new JSeparator();
		separator_10.setBounds(521, 183, 131, 2);
		contentPane.add(separator_10);
		separator_10.setForeground(Color.WHITE);
		
		JLabel lblFinalPoint = new JLabel("CK:");
		lblFinalPoint.setBounds(691, 164, 49, 21);
		contentPane.add(lblFinalPoint);
		lblFinalPoint.setHorizontalAlignment(SwingConstants.LEFT);
		lblFinalPoint.setForeground(Color.BLACK);
		lblFinalPoint.setFont(new Font("Times New Roman", Font.BOLD, 15));
		
		ck = new JTextField();
		ck.setBounds(758, 160, 143, 20);
		contentPane.add(ck);
		ck.setForeground(new Color(0, 128, 128));
		ck.setFont(new Font("Tahoma", Font.PLAIN, 14));
		ck.setColumns(10);
		ck.setCaretColor(new Color(0, 128, 128));
		ck.setBorder(null);
		ck.setBackground(SystemColor.scrollbar);
		
		JSeparator separator = new JSeparator();
		separator.setForeground(Color.WHITE);
		separator.setBounds(758, 183, 148, 2);
		contentPane.add(separator);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(12, 216, 889, 318);
		contentPane.add(scrollPane);
		
		table = new JTable() {
		public boolean isCellEditable(int row , int col) {
			return false;
		}
		};
		table.setOpaque(false);
		table.setSelectionForeground(new Color(255, 255, 255));
		table.setSelectionBackground(new Color(0, 139, 139));
		table.setRowMargin(5);
		table.setBackground(SystemColor.controlHighlight);
		table.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				int[] selectedRow = table.getSelectedRows();
			    for (int i = 0; i < selectedRow.length; i++) {
			      String xem = (String) table.getValueAt(selectedRow[i],0).toString();
			      String x = (String) table.getValueAt(selectedRow[i],1).toString();
			      String c = (String) table.getValueAt(selectedRow[i],4).toString();
			      String b = (String) table.getValueAt(selectedRow[i],5).toString();
			      String g = (String) table.getValueAt(selectedRow[i],6).toString();
			      String f = (String) table.getValueAt(selectedRow[i],7).toString();
			      id.setText(xem);
			      name.setText(x);
			      cc.setText(c);
			      bt.setText(b);
			      gk.setText(g);
			      ck.setText(f);
			    }
			}
		});
		table.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
		table.setFont(new Font("Tahoma", Font.PLAIN, 13));
		table.setSurrendersFocusOnKeystroke(true);
		table.setShowGrid(false);
		table.setFillsViewportHeight(true);
		table.setRowHeight(25);
		table.setAutoCreateRowSorter(true);
		table.setShowVerticalLines(false);
		table.setBorder(null);
        JTableHeader th = table.getTableHeader();
        th.setFont(new Font("Times New Roman", Font.BOLD,15));
        th.setBorder(null);
		scrollPane.setViewportView(table);
		
		JLabel lblSubject = new JLabel("Subject:");
		lblSubject.setBounds(341, 127, 107, 21);
		contentPane.add(lblSubject);
		lblSubject.setHorizontalAlignment(SwingConstants.LEFT);
		lblSubject.setForeground(Color.WHITE);
		lblSubject.setFont(new Font("Trebuchet MS", Font.BOLD, 18));
		
		comboBoxSubject = new JComboBox();
		comboBoxSubject.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if(comboBoxSubject.getSelectedItem().equals("Java")) { 
					mm="JA";
					Inserttable();
				}
				else if(comboBoxSubject.getSelectedItem().equals("Công Nghệ Web")) { 
					mm="Wb";
					Inserttable();
				}
				else if(comboBoxSubject.getSelectedItem().equals("Cấu Trúc Dữ Liệu & Giải Thuật")) {
					mm="GT";
					Inserttable();
				}
				
			}
		});
		comboBoxSubject.setBounds(466, 125, 212, 27);
		contentPane.add(comboBoxSubject);
		comboBoxSubject.setForeground(Color.WHITE);
		comboBoxSubject.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		comboBoxSubject.setBorder(null);
		comboBoxSubject.setBackground(SystemColor.scrollbar);
		combox();
		comboxclass();
		Inserttable();
		
		
	}
}
