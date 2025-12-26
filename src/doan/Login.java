package doan;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.mysql.jdbc.PreparedStatement;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

import javax.swing.JCheckBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Cursor;
import java.awt.SystemColor;
import javax.swing.ImageIcon;
import java.awt.Toolkit;
import javax.swing.UIManager;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.Frame;
import javax.swing.JMenuBar;
import javax.swing.JMenu;

public class Login extends JFrame {

	private JPanel contentPane;
	static JTextField textuser;
	private JPasswordField pwdPassword;
	Connection conn;
	Statement stat;
	PreparedStatement pst;
	JLabel errouser;
	JLabel erropass;
	JComboBox comboBox;
	JLabel label_4,label_3;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login frame = new Login();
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
	/**
	 * Create the frame.
	 */
	public Login() {
		setUndecorated(true);
		setIconImage(Toolkit.getDefaultToolkit().getImage("img\\23.png"));
		setTitle("Login");
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 344, 508);
		contentPane = new JPanel();
		contentPane.setBackground(SystemColor.scrollbar);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		label_4 = new JLabel("");
		label_4.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				pwdPassword.setEchoChar((char)0);
				label_3.setVisible(true);
				label_4.setVisible(false);
			}
		});
		
		label_3 = new JLabel("");
		label_3.setVisible(false);
		label_3.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				pwdPassword.setEchoChar('*');
				label_4.setVisible(true);
				label_3.setVisible(false);
				
			}
		});
		label_3.setHorizontalAlignment(SwingConstants.CENTER);
		label_3.setHorizontalTextPosition(SwingConstants.CENTER);
		label_3.setIcon(new ImageIcon("img\\l.png"));
		label_3.setBounds(270, 308, 35, 34);
		contentPane.add(label_3);
		label_4.setIcon(new ImageIcon("img\\kh.png"));
		label_4.setHorizontalTextPosition(SwingConstants.CENTER);
		label_4.setHorizontalAlignment(SwingConstants.CENTER);
		label_4.setBounds(270, 308, 35, 35);
		contentPane.add(label_4);
		
		errouser = new JLabel("");
		errouser.setHorizontalAlignment(SwingConstants.CENTER);
		errouser.setBounds(36, 270, 259, 17);
		errouser.setBackground(Color.WHITE);
		errouser.setFont(new Font("Tahoma", Font.ITALIC, 11));
		errouser.setForeground(new Color(255, 51, 0));
		contentPane.add(errouser);
		
		textuser = new JTextField("Enter your Email");
		textuser.setEditable(false);
		textuser.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				textuser.setEditable(true);
				textuser.setText("");
				textuser.setFont(new Font("Times New Roman", Font.PLAIN, 15));
				textuser.setForeground(SystemColor.desktop);
			}
		});
		textuser.setBounds(92, 235, 203, 24);
		textuser.setBorder(null);
		textuser.setToolTipText("");
		textuser.setName("");
		textuser.setFont(new Font("Times New Roman", Font.ITALIC, 13));
		textuser.setSelectionColor(new Color(30, 144, 255));
		textuser.setDisabledTextColor(Color.WHITE);
		textuser.setForeground(SystemColor.scrollbar);
		textuser.setBackground(Color.WHITE);
		textuser.setSelectedTextColor(Color.WHITE);
		contentPane.add(textuser);
		textuser.setColumns(10);
		
		erropass = new JLabel("");
		erropass.setHorizontalAlignment(SwingConstants.CENTER);
		erropass.setBounds(36, 354, 259, 17);
		erropass.setBackground(Color.WHITE);
		erropass.setFont(new Font("Tahoma", Font.ITALIC, 11));
		erropass.setForeground(new Color(255, 51, 51));
		contentPane.add(erropass);
		
		pwdPassword = new JPasswordField();
		pwdPassword.setEditable(false);
		pwdPassword.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				pwdPassword.setEditable(true);
				pwdPassword.setEchoChar('*');
				pwdPassword.setFont(new Font("Times New Roman", Font.PLAIN, 15));
				pwdPassword.setText("");
				pwdPassword.setForeground(SystemColor.desktop);
			}
		});
		pwdPassword.setText("Enter your Password");
		pwdPassword.setFont(new Font("Times New Roman", Font.ITALIC, 13));
		pwdPassword.setEchoChar('*');
		pwdPassword.setEchoChar((char)0);
		pwdPassword.setBounds(92, 315, 176, 24);
		pwdPassword.setBorder(null);
		pwdPassword.setCaretColor(Color.BLACK);
		pwdPassword.setSelectionColor(new Color(30, 144, 255));
		pwdPassword.setDisabledTextColor(Color.GRAY);
		pwdPassword.setSelectedTextColor(new Color(255, 255, 255));
		pwdPassword.setForeground(SystemColor.scrollbar);
		pwdPassword.setBackground(Color.WHITE);
		contentPane.add(pwdPassword);
		
		JLabel label = new JLabel("-");
		label.setHorizontalAlignment(SwingConstants.CENTER);
		label.setBounds(296, 0, 18, 29);
		contentPane.add(label);
		label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		label.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				setState(JFrame.ICONIFIED);
			}
		});
		label.setForeground(new Color(34,112,147));
		label.setFont(new Font("Tahoma", Font.BOLD, 25));
		
		JLabel lblX = new JLabel("X");
		lblX.setBounds(320, 2, 18, 29);
		lblX.setForeground(new Color(34,112,147));
		lblX.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblX.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				System.exit(0);
			}
		});
		
		JLabel lbluers = new JLabel("");
		lbluers.setHorizontalAlignment(SwingConstants.CENTER);
		lbluers.setBounds(47, 223, 35, 45);
		lbluers.setIcon(new ImageIcon("img\\Picture8.png"));
		contentPane.add(lbluers);
		
		JLabel lblLogin_1 = new JLabel("Login");
		lblLogin_1.setBounds(58, 424, 231, 45);
		lblLogin_1.setHorizontalTextPosition(SwingConstants.CENTER);
		lblLogin_1.setIcon(new ImageIcon("img\\35.png"));
		lblLogin_1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblLogin_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				if (textuser.getText().trim().isEmpty() && pwdPassword.getText().trim().isEmpty()) {
					errouser.setText("UserName cannot be empty.");
					erropass.setText("Password cannot be empty.");
				} else if (textuser.getText().trim().isEmpty() ) {
					errouser.setText("UserName Is Empty");
					textuser.setText("");
				}else if (pwdPassword.getText().trim().isEmpty()) {
					erropass.setText("Password Is Empty");
					pwdPassword.setText("");
				} else if(textuser.getText().equals("admin")&& pwdPassword.getText().equals("123")) {	
					Teacher ts = new Teacher();
					ts.setVisible(true);
					ts.setLocationRelativeTo(null);
					ts.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
					dispose();
				}else {
					try {
						String type = comboBox.getSelectedItem().toString();
						connectDB();
						pst = (PreparedStatement) conn.prepareStatement("Select * From login where Email=? and Password=? and Usertype=?");
						pst.setString(1,textuser.getText());
						pst.setString(2,pwdPassword.getText());
						pst.setString(3,(String)comboBox.getSelectedItem().toString());
						ResultSet rs = pst.executeQuery();
						if (rs.next()) {
							JOptionPane.showMessageDialog(null,"Wellcome "+(String)comboBox.getSelectedItem().toString()+" ");
							if(comboBox.getSelectedIndex()==0) {
								Teacher ts = new Teacher();
								ts.setVisible(true);
								ts.setLocationRelativeTo(null);
								ts.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
								dispose();
							}else {
								ShowStudent st = new ShowStudent();
								st.setVisible(true);
								st.setLocationRelativeTo(null);
								st.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
								dispose();
							}
						} else {
							erropass.setText("UserName does not exist.");
							
						}
						pst.close();
						conn.close();
					} catch (Exception e2) {
						e2.printStackTrace();
					}
				}
			}
		});
		lblLogin_1.setForeground(Color.WHITE);
		lblLogin_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblLogin_1.setHorizontalAlignment(SwingConstants.CENTER);
		contentPane.add(lblLogin_1);
		lblX.setFont(new Font("Tahoma", Font.BOLD, 20));
		contentPane.add(lblX);
		
		JLabel lblRegister = new JLabel("Click  here to create a new account");
		lblRegister.setBounds(58, 476, 237, 32);
		lblRegister.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblRegister.setFont(new Font("Tahoma", Font.ITALIC, 11));
		lblRegister.setHorizontalAlignment(SwingConstants.CENTER);
		lblRegister.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				create cr = new create();
				cr.setVisible(true);
				cr.setLocationRelativeTo(null);
				cr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				dispose();
			}
		});
		contentPane.add(lblRegister);
		
		JLabel lblL = new JLabel("");
		lblL.setIconTextGap(6);
		lblL.setHorizontalAlignment(SwingConstants.CENTER);
		lblL.setBounds(0, 220, 344, 48);
		lblL.setIcon(new ImageIcon("img\\Picture11.png"));
		contentPane.add(lblL);
		
		JLabel lblpc = new JLabel("");
		lblpc.setHorizontalAlignment(SwingConstants.CENTER);
		lblpc.setBounds(89, 0, 148, 163);
		lblpc.setIcon(new ImageIcon("img\\Picture7.png"));
		contentPane.add(lblpc);
		
		JLabel label_2 = new JLabel("");
		label_2.setBounds(46, 308, 36, 34);
		label_2.setHorizontalAlignment(SwingConstants.CENTER);
		label_2.setIcon(new ImageIcon("img\\Picture9.png"));
		contentPane.add(label_2);
		
		JLabel label_1 = new JLabel("");
		label_1.setHorizontalAlignment(SwingConstants.CENTER);
		label_1.setBounds(0, 301, 344, 48);
		label_1.setIcon(new ImageIcon("img\\Picture11.png"));
		contentPane.add(label_1);
		
		JLabel lblLoginForm = new JLabel("Login Form");
		lblLoginForm.setBounds(89, 174, 148, 35);
		lblLoginForm.setForeground(new Color(34,112,147));
		lblLoginForm.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblLoginForm.setHorizontalAlignment(SwingConstants.CENTER);
		contentPane.add(lblLoginForm);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Teacher", "Student"}));
		comboBox.setBorder(null);
		comboBox.setFont(new Font("Times New Roman", Font.BOLD, 13));
		comboBox.setBackground(SystemColor.scrollbar);
		comboBox.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		comboBox.setForeground(new Color(34,112,147));
		comboBox.setBounds(170, 382, 116, 19);
		contentPane.add(comboBox);
	}
}
