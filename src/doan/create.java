package doan;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.mysql.fabric.Server;
import com.mysql.jdbc.MySQLConnection;
import com.mysql.jdbc.PreparedStatement;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.awt.Cursor;
import java.awt.SystemColor;
import javax.swing.ImageIcon;
import net.miginfocom.swing.MigLayout;
import java.awt.Toolkit;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.JComboBox;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTree;
import javax.swing.JSeparator;
import javax.swing.border.MatteBorder;
import javax.swing.border.BevelBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.border.LineBorder;
import javax.swing.DropMode;
import java.awt.ComponentOrientation;
import javax.swing.JScrollPane;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseMotionAdapter;

public class create extends JFrame {

	private JPanel contentPane;
	private JTextField id;
	private JTextField name;
	private JTextField email;
	private JPasswordField password;
	private JPasswordField pretypepass;
	private Connection conn;
	private Statement stat;
	private JComboBox comboBox;
	private ButtonGroup br;
	private JRadioButton rdbtnFemale;
	private JRadioButton rdbtnMale;
	private ResultSet rs;
	private JLabel euro,lblfalse,lbltrue,
	labelpasstrue,labelpassfalse,labelnamefalse,
	labelidfalse,noshow,xem,lengh,falssepass,falseadd;
	private JLabel idtrue;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					create frame = new create();
					frame.setLocationRelativeTo(null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
	private  void connectDB() {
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
			PreparedStatement pst = (PreparedStatement) conn.prepareStatement("Select * From login");
			ResultSet rs = pst.executeQuery();
			if (rs.next()) {
				comboBox.addItem(rs.getString("Usertype"));
				
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	public boolean email(boolean kt) {
		String mail = email.getText();
	    if (mail.endsWith("@gmail.com") || mail.endsWith("@sict.udn.vn")) {
	    		kt=true;
		} else {
			kt=false;
		}
		return kt;
	}
	public void kt() {
		if (email(true)) {
			lbltrue.setVisible(true);
			lblfalse.setVisible(false);
		} else {
			lblfalse.setVisible(true);
			lbltrue.setVisible(false);
		}
	}
	public void pass() {
		String s = password.getText();
		if (s.length()<8) {
			lengh.setText("Weak");
			lengh.setForeground(Color.RED);
		} else{
			lengh.setText("Strong");
			lengh.setForeground(Color.GREEN);
		}
	}
	public void id() {
		String x = id.getText();
		PreparedStatement pst;
		try {
			pst = (PreparedStatement) conn.prepareStatement("Select ID From login");
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				if (x.equals(rs.getString("ID"))) {
					labelidfalse.setVisible(true);
					idtrue.setVisible(false);
					id.setToolTipText("ID already exists");
				}else {
					labelidfalse.setVisible(false);
					idtrue.setVisible(true);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	/**
	 * Create the frame.
	 */
	public create() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("img\\23.png"));
		setTitle("Register");
		setUndecorated(true);
		setBounds(100, 100, 389, 533);
		contentPane = new JPanel();
		contentPane.setFont(new Font("Tahoma", Font.PLAIN, 11));
		contentPane.setBackground(SystemColor.scrollbar);
		contentPane.setBorder(null);
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblfalse = new JLabel("");
		lblfalse.setHorizontalTextPosition(SwingConstants.CENTER);
		lblfalse.setHorizontalAlignment(SwingConstants.CENTER);
		lblfalse.setVisible(false);
		lblfalse.setIcon(new ImageIcon("img\\sai.png"));
		lblfalse.setBounds(339, 157, 29, 32);
		contentPane.add(lblfalse);
		
		lbltrue = new JLabel("");
		lbltrue.setVisible(false);
		lbltrue.setIcon(new ImageIcon("img\\true.png"));
		lbltrue.setBounds(339, 157, 29, 28);
		contentPane.add(lbltrue);
		
		xem = new JLabel("");
		xem.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				password.setEchoChar((char)0);
				noshow.setVisible(true);
				xem.setVisible(false);
			}
		});
		xem.setIcon(new ImageIcon("img\\kh.png"));
		xem.setHorizontalTextPosition(SwingConstants.CENTER);
		xem.setHorizontalAlignment(SwingConstants.CENTER);
		xem.setBounds(288, 202, 36, 28);
		contentPane.add(xem);
		
		noshow = new JLabel("");
		noshow.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				password.setEchoChar('*');
				noshow.setVisible(false);
				xem.setVisible(true);
			}
		});
		noshow.setVisible(false);
		noshow.setHorizontalTextPosition(SwingConstants.CENTER);
		noshow.setHorizontalAlignment(SwingConstants.CENTER);
		noshow.setIcon(new ImageIcon("img\\l.png"));
		noshow.setBounds(288, 202, 36, 28);
		contentPane.add(noshow);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(115, 372, 222, 59);
		contentPane.add(scrollPane);
		
		JTextArea textArea = new JTextArea();
		textArea.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				falseadd.setVisible(false);
			}
		});
		textArea.setLineWrap(true);
		scrollPane.setViewportView(textArea);
		textArea.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
		textArea.setBorder(new CompoundBorder(null, new EmptyBorder(1, 1, 1, 1)));
		textArea.setBackground(SystemColor.textHighlightText);
		textArea.setForeground(SystemColor.windowBorder);
		textArea.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		
		id = new JTextField();
		id.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				labelidfalse.setVisible(false);
				idtrue.setVisible(false);
				id.setToolTipText("");
			}
		});
		id.setBorder(null);
		id.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		id.setBounds(115, 86, 209, 20);
		id.setSelectedTextColor(SystemColor.activeCaptionText);
		id.setCaretColor(new Color(0, 0, 0));
		id.setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));
		id.setLocale(new Locale("vi", "VN"));
		id.setBackground(SystemColor.scrollbar);
		id.setForeground(SystemColor.windowBorder);
		contentPane.add(id);
		id.setColumns(10);
		
		name = new JTextField();
		name.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				labelnamefalse.setVisible(false);
			}
		});
		name.setBorder(null);
		name.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		name.setBounds(115, 125, 209, 20);
		name.setSelectedTextColor(SystemColor.windowBorder);
		name.setDisabledTextColor(Color.WHITE);
		name.setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));
		name.setLocale(new Locale("vi", "VN"));
		name.setForeground(SystemColor.windowBorder);
		name.setColumns(10);
		name.setBackground(SystemColor.scrollbar);
		contentPane.add(name);
		
		email = new JTextField();
		email.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				lblfalse.setVisible(false);
			}
		});
		email.setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));
		email.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent arg0) {
				kt();
			}
		});
		email.setBorder(null);
		email.setBounds(115, 167, 209, 20);
		email.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		email.setForeground(SystemColor.windowBorder);	
		email.setSelectedTextColor(SystemColor.windowBorder);
		email.setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));
		email.setColumns(10);
		email.setBackground(SystemColor.scrollbar);
		contentPane.add(email);
		
		password = new JPasswordField();
		password.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent arg0) {
				pass();
			}
		});
		password.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				falssepass.setVisible(false);
			}
		});
		password.setBorder(null);
		password.setEchoChar('*');
		password.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		password.setBounds(115, 210, 167, 20);
		password.setSelectedTextColor(SystemColor.textInactiveText);
		password.setForeground(SystemColor.windowBorder);
		password.setBackground(SystemColor.scrollbar);
		contentPane.add(password);
		
		pretypepass = new JPasswordField();
		pretypepass.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				labelpassfalse.setVisible(false);
			}
		});
		pretypepass.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				String pass = password.getText().toString();
				String retype = pretypepass.getText().toString();
				if (pass.contentEquals(retype)) {
					labelpassfalse.setVisible(false);
					labelpasstrue.setVisible(true);
				} else {
					labelpasstrue.setVisible(false);
					labelpassfalse.setVisible(true);
				}
			}
		});
		pretypepass.setBorder(null);
		pretypepass.setEchoChar('*');
		pretypepass.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		pretypepass.setBounds(115, 252, 209, 20);
		pretypepass.setSelectedTextColor(SystemColor.windowBorder);
		pretypepass.setForeground(SystemColor.windowBorder);
		pretypepass.setBackground(SystemColor.scrollbar);
		contentPane.add(pretypepass);
		
		br = new ButtonGroup();
		rdbtnMale = new JRadioButton("Male");
		rdbtnMale.setBorder(null);
		rdbtnMale.setBounds(111, 291, 67, 20);
		rdbtnMale.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		rdbtnMale.setForeground(new Color(34,112,147));
		rdbtnMale.setBackground(SystemColor.scrollbar);
		rdbtnMale.setFont(new Font("Times New Roman", Font.BOLD, 15));
		contentPane.add(rdbtnMale);
		br.add(rdbtnMale);
		
		rdbtnFemale = new JRadioButton("Female");
		rdbtnFemale.setBorder(null);
		rdbtnFemale.setBounds(180, 291, 79, 20);
		rdbtnFemale.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		rdbtnFemale.setForeground(new Color(34,112,147));
		rdbtnFemale.setFont(new Font("Times New Roman", Font.BOLD, 15));
		rdbtnFemale.setBackground(SystemColor.scrollbar);
		contentPane.add(rdbtnFemale);
		br.add(rdbtnFemale);
		JButton btnNewButton = new JButton("Sign Up");
		btnNewButton.setBorder(null);
		btnNewButton.setHorizontalTextPosition(SwingConstants.CENTER);
		btnNewButton.setIcon(new ImageIcon("img\\Picture22.png"));
		btnNewButton.setBounds(66, 484, 322, 38);
		btnNewButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				connectDB();
				String mail = email.getText();
				String pass = password.getText();
				String retype = pretypepass.getText();
				if (mail.equals("")||pass.equals("")||retype.equals("")||id.getText().equals("")||name.getText().equals("")||textArea.getText().equals("")) {
					euro.setText("Please enter full information.");
					if (mail.equals("")) {
						lblfalse.setVisible(true);
					} 
					if(pass.equals("")) {
						falssepass.setVisible(true);
					}
					if (retype.equals("")) {
						labelpassfalse.setVisible(true);
					}
					if(id.getText().equals("")) {
						labelidfalse.setVisible(true);
					}
					if(name.getText().equals("")) {
						labelnamefalse.setVisible(true);
					}
					if (textArea.getText().equals("")) {
						falseadd.setVisible(true);
					}
				}else{
					id();
						try {							
							Calendar cal = new GregorianCalendar();
							int day = cal.get(Calendar.DAY_OF_MONTH);
							int month = cal.get(Calendar.MONTH);
							int year = cal.get(Calendar.YEAR);
							
							int se = cal.get(Calendar.SECOND);
							int min = cal.get(Calendar.MINUTE);
							int h = cal.get(Calendar.HOUR_OF_DAY);
							String date = ""+year+"/"+(month+1)+"/"+day+"";
							String time = ""+(h)+":"+min+":"+se+"";
							
							String type = comboBox.getSelectedItem().toString();
							String gt="";
							if(rdbtnMale.isSelected()) gt=rdbtnMale.getText();
							if(rdbtnFemale.isSelected()) gt =rdbtnFemale.getText();
							connectDB();
							stat = conn.createStatement();
							int n = stat.executeUpdate("Insert into login values("
														+ "'"+id.getText()+"','"+name.getText()
														+"','"+email.getText()+"','"+password.getText()
														+"','"+gt+"','"+textArea.getText()+"','"+type+"','"+date+"','"+time+"')");
							if (n>0) {
								JOptionPane.showMessageDialog(null,"Add a new user");
								Login lg = new Login();
								lg.setVisible(true);
								lg.setLocationRelativeTo(null);
								lg.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
								dispose();
								lg.textuser.setText(email.getText());
							}
							else JOptionPane.showMessageDialog(null, "False");
							} catch (java.sql.SQLException e2) {
								euro.setText("This ID has been taken. Please try another." );
							}
					
				}
			}
		});
		btnNewButton.setBackground(SystemColor.scrollbar);
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 15));
		btnNewButton.setForeground(Color.WHITE);
		contentPane.add(btnNewButton);
		
		JLabel label = new JLabel("-");
		label.setHorizontalAlignment(SwingConstants.CENTER);
		label.setBounds(347, 0, 11, 32);
		contentPane.add(label);
		label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		label.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				setState(ICONIFIED);
			}
		});
		label.setForeground(new Color(34,112,147));
		label.setFont(new Font("Tahoma", Font.BOLD, 25));
		
		JLabel lblX = new JLabel("X");
		lblX.setBounds(370, 0, 19, 36);
		contentPane.add(lblX);
		lblX.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblX.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				System.exit(0);
			}
		});
		lblX.setForeground(new Color(34,112,147));
		lblX.setFont(new Font("Tahoma", Font.BOLD, 20));
		
		JLabel lblRegister = new JLabel("Sign Up");
		lblRegister.setBounds(134, 22, 106, 31);
		contentPane.add(lblRegister);
		lblRegister.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblRegister.setForeground(new Color(34,112,147));
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(0, 0, 84, 62);
		lblNewLabel.setIcon(new ImageIcon("img\\Picture6.png"));
		contentPane.add(lblNewLabel);
		
		comboBox = new JComboBox();
		comboBox.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Student", "Teacher"}));
		comboBox.setFont(new Font("Times New Roman", Font.BOLD, 13));
		comboBox.setBackground(SystemColor.scrollbar);
		comboBox.setForeground(new Color(34,112,147));
		comboBox.setBounds(115, 332, 106, 19);
		contentPane.add(comboBox);
		
		JLabel lblLastname = new JLabel("Name:");
		lblLastname.setForeground(new Color(34, 112, 147));
		lblLastname.setFont(new Font("Times New Roman", Font.BOLD, 15));
		lblLastname.setBounds(12, 124, 99, 20);
		contentPane.add(lblLastname);
		
		JLabel lblFristname = new JLabel("ID:");
		lblFristname.setForeground(new Color(34, 112, 147));
		lblFristname.setFont(new Font("Times New Roman", Font.BOLD, 15));
		lblFristname.setBounds(12, 86, 99, 20);
		contentPane.add(lblFristname);
		
		JLabel lblUsername = new JLabel("Email:");
		lblUsername.setForeground(new Color(34, 112, 147));
		lblUsername.setFont(new Font("Times New Roman", Font.BOLD, 15));
		lblUsername.setBounds(12, 165, 99, 20);
		contentPane.add(lblUsername);
		
		JLabel lblPassword = new JLabel("Password:");
		lblPassword.setHorizontalAlignment(SwingConstants.LEFT);
		lblPassword.setHorizontalTextPosition(SwingConstants.CENTER);
		lblPassword.setForeground(new Color(34, 112, 147));
		lblPassword.setFont(new Font("Times New Roman", Font.BOLD, 15));
		lblPassword.setBounds(12, 210, 99, 20);
		contentPane.add(lblPassword);
		
		JLabel lblRetypePass = new JLabel("Retype Pass:");
		lblRetypePass.setForeground(new Color(34, 112, 147));
		lblRetypePass.setFont(new Font("Times New Roman", Font.BOLD, 15));
		lblRetypePass.setBounds(12, 251, 99, 20);
		contentPane.add(lblRetypePass);
		
		JLabel lblGender = new JLabel("Gender:");
		lblGender.setForeground(new Color(34, 112, 147));
		lblGender.setFont(new Font("Times New Roman", Font.BOLD, 15));
		lblGender.setBounds(12, 291, 99, 20);
		contentPane.add(lblGender);
		
		JLabel lblUsertype = new JLabel("Usertype:");
		lblUsertype.setForeground(new Color(34, 112, 147));
		lblUsertype.setFont(new Font("Times New Roman", Font.BOLD, 15));
		lblUsertype.setBounds(12, 332, 99, 19);
		contentPane.add(lblUsertype);
		
		JLabel label_8 = new JLabel("Address:");
		label_8.setForeground(new Color(34, 112, 147));
		label_8.setFont(new Font("Times New Roman", Font.BOLD, 15));
		label_8.setBounds(12, 369, 99, 19);
		contentPane.add(label_8);
		
		euro = new JLabel("");
		euro.setHorizontalAlignment(SwingConstants.CENTER);
		euro.setForeground(Color.RED);
		euro.setFont(new Font("Times New Roman", Font.ITALIC, 14));
		euro.setBounds(0, 443, 389, 25);
		contentPane.add(euro);
		
		JSeparator separator = new JSeparator();
		separator.setForeground(Color.WHITE);
		separator.setBounds(115, 106, 209, 2);
		contentPane.add(separator);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setForeground(Color.WHITE);
		separator_1.setBounds(115, 148, 209, 2);
		contentPane.add(separator_1);
		
		JSeparator separator_2 = new JSeparator();
		separator_2.setForeground(Color.WHITE);
		separator_2.setBounds(115, 187, 206, 2);
		contentPane.add(separator_2);
		
		JSeparator separator_3 = new JSeparator();
		separator_3.setForeground(Color.WHITE);
		separator_3.setBounds(115, 230, 209, 2);
		contentPane.add(separator_3);
		
		JSeparator separator_4 = new JSeparator();
		separator_4.setForeground(Color.WHITE);
		separator_4.setBounds(115, 272, 209, 2);
		contentPane.add(separator_4);
		
		JLabel lblBackToLogin = new JLabel("");
		lblBackToLogin.setForeground(Color.WHITE);
		lblBackToLogin.setIcon(new ImageIcon("img\\return.png"));
		lblBackToLogin.setBackground(Color.WHITE);
		lblBackToLogin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblBackToLogin.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Login cr = new Login();
				cr.setVisible(true);
				cr.setLocationRelativeTo(null);
				cr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				dispose();
			}
		});
		
		idtrue = new JLabel("");
		idtrue.setVisible(false);
		idtrue.setIcon(new ImageIcon("img\\true.png"));
		idtrue.setHorizontalTextPosition(SwingConstants.CENTER);
		idtrue.setHorizontalAlignment(SwingConstants.CENTER);
		idtrue.setBounds(339, 78, 29, 28);
		contentPane.add(idtrue);
		
		lblBackToLogin.setFont(new Font("Times New Roman", Font.BOLD, 15));
		lblBackToLogin.setHorizontalAlignment(SwingConstants.CENTER);
		lblBackToLogin.setHorizontalTextPosition(SwingConstants.CENTER);
		lblBackToLogin.setBounds(10, 490, 36, 32);
		contentPane.add(lblBackToLogin);
		
		labelidfalse = new JLabel("");
		labelidfalse.setVisible(false);
		labelidfalse.setIcon(new ImageIcon("img\\sai.png"));
		labelidfalse.setHorizontalTextPosition(SwingConstants.CENTER);
		labelidfalse.setHorizontalAlignment(SwingConstants.CENTER);
		labelidfalse.setBounds(339, 78, 29, 28);
		contentPane.add(labelidfalse);
		
		labelnamefalse = new JLabel("");
		labelnamefalse.setVisible(false);
		labelnamefalse.setIcon(new ImageIcon("img\\sai.png"));
		labelnamefalse.setHorizontalTextPosition(SwingConstants.CENTER);
		labelnamefalse.setHorizontalAlignment(SwingConstants.CENTER);
		labelnamefalse.setBounds(339, 117, 29, 28);
		contentPane.add(labelnamefalse);
		
		labelpasstrue = new JLabel("");
		labelpasstrue.setVisible(false);
		labelpasstrue.setIcon(new ImageIcon("img\\true.png"));
		labelpasstrue.setHorizontalTextPosition(SwingConstants.CENTER);
		labelpasstrue.setHorizontalAlignment(SwingConstants.CENTER);
		labelpasstrue.setBounds(339, 244, 29, 28);
		contentPane.add(labelpasstrue);
		
		labelpassfalse = new JLabel("");
		labelpassfalse.setVisible(false);
		labelpassfalse.setIcon(new ImageIcon("img\\sai.png"));
		labelpassfalse.setHorizontalTextPosition(SwingConstants.CENTER);
		labelpassfalse.setHorizontalAlignment(SwingConstants.CENTER);
		labelpassfalse.setBounds(339, 244, 29, 28);
		contentPane.add(labelpassfalse);
		
		falssepass = new JLabel("");
		falssepass.setVisible(false);
		falssepass.setIcon(new ImageIcon("img\\sai.png"));
		falssepass.setHorizontalTextPosition(SwingConstants.CENTER);
		falssepass.setHorizontalAlignment(SwingConstants.CENTER);
		falssepass.setBounds(339, 201, 29, 29);
		contentPane.add(falssepass);
		
		lengh = new JLabel("");
		lengh.setHorizontalTextPosition(SwingConstants.CENTER);
		lengh.setHorizontalAlignment(SwingConstants.CENTER);
		lengh.setFont(new Font("Dialog", Font.BOLD, 15));
		lengh.setBounds(328, 208, 61, 20);
		contentPane.add(lengh);
		
		falseadd = new JLabel("");
		falseadd.setIcon(new ImageIcon("img\\sai.png"));
		falseadd.setVisible(false);
		falseadd.setBounds(339, 387, 29, 28);
		contentPane.add(falseadd);
		email(false);
		}
}
