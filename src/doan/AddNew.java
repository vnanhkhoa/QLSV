package doan;


import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.FileDialog;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.filechooser.FileSystemView;
import javax.swing.table.DefaultTableModel;
import javax.swing.tree.DefaultMutableTreeNode;

import com.mysql.jdbc.PreparedStatement;

import net.proteanit.sql.DbUtils;

import java.awt.Color;
import java.awt.SystemColor;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Image;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
import java.awt.Cursor;
import java.awt.Dialog;

import javax.swing.JTextField;
import javax.swing.JSeparator;
import javax.swing.JRadioButton;
import javax.swing.UIManager;
import java.util.Locale;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Toolkit;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.MouseWheelListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.KeyEvent;

public class AddNew extends JFrame {

	private JPanel contentPane;
	private JTextField idcard;
	private JTextField name;
	private JTextField birth;
	private JTextField class1;
	private JTextField address;
	private JTextField id;
	private JTextField phone;
	private JTextField email;
	private JTextField course;
	private JRadioButton rdbtnFemale;
	private JRadioButton rdbtnMale;
	private Connection conn;
	private Statement stat;
	private ButtonGroup br;
	JLabel lblimg;
	 String image;
	JLabel updataimg;
	private PreparedStatement pstm;
	private ResultSet rs;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddNew frame = new AddNew();
					frame.setLocationRelativeTo(null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	public void connect() {
		try {
			Class.forName("com.mysql.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "anhkhoa121");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	public ImageIcon reIcon(String path) {
		ImageIcon img = new ImageIcon(path);
		Image im = img.getImage().getScaledInstance(lblimg.getWidth(), lblimg.getHeight(), Image.SCALE_SMOOTH);
		ImageIcon anh = new ImageIcon(im);
		return anh;
	}
	public void filedialog() {
		try {
			FileDialog fd = new FileDialog(new Dialog(new Frame() ), "Open", FileDialog.LOAD);
			File file1 = null;
			FileSystemView fileSystemView = FileSystemView.getFileSystemView();
		    File[] roots = fileSystemView.getRoots();
		    for (File fileSystemRoot : roots) {
		        DefaultMutableTreeNode node = new DefaultMutableTreeNode(fileSystemRoot);
		        file1 = (File) node.getUserObject();
		        File[] files = fileSystemView.getFiles(file1, true); 
		    }
		    fd.setDirectory(file1.getAbsolutePath());
			  fd.setVisible(true);
			  String filename = fd.getDirectory()+fd.getFile();
			  image = filename;
			  lblimg.setIcon(reIcon(filename));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * Create the frame.
	 */
	public AddNew() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("img\\23.png"));
		setUndecorated(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 639, 506);
		contentPane = new JPanel();
		contentPane.addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseMoved(MouseEvent e) {
				updataimg.setVisible(false);
				lblimg.setEnabled(true);
			}
		});
		contentPane.setFont(new Font("Tahoma", Font.BOLD, 11));
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(UIManager.getBorder("RadioButton.border"));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 639, 98);
		panel.setBackground(new Color(0, 128, 128));
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblX = new JLabel("X");
		lblX.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblX.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				dispose();
			}
		});
		lblX.setForeground(SystemColor.text);
		lblX.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblX.setHorizontalAlignment(SwingConstants.CENTER);
		lblX.setBounds(615, 2, 24, 34);
		panel.add(lblX);
		
		JLabel lblClickHereTo = new JLabel("Click  here to add new");
		lblClickHereTo.setForeground(SystemColor.text);
		lblClickHereTo.setFont(new Font("Tahoma", Font.ITALIC, 11));
		lblClickHereTo.setHorizontalAlignment(SwingConstants.CENTER);
		lblClickHereTo.setBounds(205, 72, 209, 14);
		panel.add(lblClickHereTo);
		
		JLabel lblAddNew = new JLabel("Add New");
		lblAddNew.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblAddNew.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (id.equals("")||name.equals("")||birth.equals("")||class1.equals("")||address.equals("")||idcard.equals("")||phone.equals("")||email.equals("")) {
					JOptionPane.showMessageDialog(null,"Please enter full information");
				} else {
				try {
					File f=new File(image);
					FileInputStream imgg = new FileInputStream(f);
					String gt="";
					if(rdbtnMale.isSelected()) gt=rdbtnMale.getText();
					if(rdbtnFemale.isSelected()) gt =rdbtnFemale.getText();
					connect();
					pstm = (PreparedStatement) conn.prepareStatement("Insert into manage values(?,?,?,?,?,?,?,?,?,?,?)");
					pstm.setString(1, id.getText());
					pstm.setString(2, name.getText());
					pstm.setString(3, class1.getText());
					pstm.setString(4, gt);
					pstm.setString(5, birth.getText());
					pstm.setString(6, course.getText());
					pstm.setString(7, email.getText());
					pstm.setString(8, phone.getText());
					pstm.setString(9, idcard.getText());
					pstm.setString(10, address.getText());
					pstm.setBinaryStream(11,imgg,(int)f.length());
					int n = pstm.executeUpdate();
					if (n>0) {
						pstm = (PreparedStatement) conn.prepareStatement("Insert into point(ID,IDS) select a.ID,b.IDS from manage a,subject b where a.ID=?");
						pstm.setString(1, id.getText());
						pstm.executeUpdate();
						JOptionPane.showMessageDialog(null,"Add a new student");
						dispose();
						Show.Inserttable();
					}	
					else JOptionPane.showMessageDialog(null, "Add a new student failed ");
				} catch (Exception e2) {
//					JOptionPane.showMessageDialog(null,"This ID has been taken. Please try another." );
					e2.printStackTrace();
				}
			}
			}
		});
		lblAddNew.setForeground(Color.WHITE);
		lblAddNew.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblAddNew.setHorizontalAlignment(SwingConstants.CENTER);
		lblAddNew.setIcon(new ImageIcon("img\\25.png"));
		lblAddNew.setBounds(205, 2, 209, 75);
		panel.add(lblAddNew);
		br = new ButtonGroup();
		
		JLabel lblId = new JLabel("ID Card:");
		lblId.setBounds(242, 381, 103, 21);
		contentPane.add(lblId);
		lblId.setHorizontalAlignment(SwingConstants.LEFT);
		lblId.setForeground(new Color(0, 128, 128));
		lblId.setFont(new Font("Times New Roman", Font.BOLD, 17));
		
		idcard = new JTextField();
		idcard.setBounds(363, 379, 206, 20);
		contentPane.add(idcard);
		idcard.setFont(new Font("Tahoma", Font.PLAIN, 14));
		idcard.setCaretColor(new Color(0, 128, 128));
		idcard.setForeground(new Color(0, 128, 128));
		idcard.setBorder(null);
		idcard.setBackground(Color.WHITE);
		idcard.setColumns(10);
		
		JLabel lblName = new JLabel("Name:");
		lblName.setBounds(242, 178, 103, 21);
		contentPane.add(lblName);
		lblName.setHorizontalAlignment(SwingConstants.LEFT);
		lblName.setForeground(new Color(0, 128, 128));
		lblName.setFont(new Font("Times New Roman", Font.BOLD, 17));
		
		name = new JTextField();
		name.setBounds(363, 176, 206, 20);
		contentPane.add(name);
		name.setForeground(new Color(0, 128, 128));
		name.setFont(new Font("Tahoma", Font.PLAIN, 14));
		name.setColumns(10);
		name.setCaretColor(new Color(0, 128, 128));
		name.setBorder(null);
		name.setBackground(Color.WHITE);
		
		JLabel lblDateBrith = new JLabel("Brith:");
		lblDateBrith.setBounds(242, 278, 103, 21);
		contentPane.add(lblDateBrith);
		lblDateBrith.setHorizontalAlignment(SwingConstants.LEFT);
		lblDateBrith.setForeground(new Color(0, 128, 128));
		lblDateBrith.setFont(new Font("Times New Roman", Font.BOLD, 17));
		
		birth = new JTextField();
		birth.setBounds(363, 279, 206, 20);
		contentPane.add(birth);
		birth.setForeground(new Color(0, 128, 128));
		birth.setFont(new Font("Tahoma", Font.PLAIN, 14));
		birth.setColumns(10);
		birth.setCaretColor(new Color(0, 128, 128));
		birth.setBorder(null);
		birth.setBackground(Color.WHITE);
		
		JSeparator separator = new JSeparator();
		separator.setBackground(new Color(0, 128, 128));
		separator.setBounds(363, 400, 206, 2);
		contentPane.add(separator);
		separator.setForeground(new Color(0, 128, 128));
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBackground(new Color(0, 128, 128));
		separator_1.setBounds(363, 197, 206, 2);
		contentPane.add(separator_1);
		separator_1.setForeground(new Color(0, 128, 128));
		
		JSeparator separator_2 = new JSeparator();
		separator_2.setBackground(new Color(0, 128, 128));
		separator_2.setBounds(363, 299, 206, 2);
		contentPane.add(separator_2);
		separator_2.setForeground(new Color(0, 128, 128));
		
		JLabel lblGender = new JLabel("Gender:");
		lblGender.setBounds(242, 211, 103, 21);
		contentPane.add(lblGender);
		lblGender.setHorizontalAlignment(SwingConstants.LEFT);
		lblGender.setForeground(new Color(0, 128, 128));
		lblGender.setFont(new Font("Times New Roman", Font.BOLD, 17));
		
		br = new ButtonGroup();
		rdbtnMale = new JRadioButton("Male");
		rdbtnMale.setBounds(363, 208, 77, 26);
		contentPane.add(rdbtnMale);
		rdbtnMale.setHorizontalTextPosition(SwingConstants.RIGHT);
		rdbtnMale.setHorizontalAlignment(SwingConstants.CENTER);
		rdbtnMale.setBackground(Color.WHITE);
		rdbtnMale.setForeground(new Color(0, 128, 128));
		rdbtnMale.setFont(new Font("Times New Roman", Font.BOLD, 17));
		rdbtnMale.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
		rdbtnMale.setBorder(null);
		br.add(rdbtnMale);
		
		rdbtnFemale = new JRadioButton("Female");
		rdbtnFemale.setBounds(444, 208, 125, 26);
		contentPane.add(rdbtnFemale);
		rdbtnFemale.setHorizontalTextPosition(SwingConstants.RIGHT);
		rdbtnFemale.setHorizontalAlignment(SwingConstants.CENTER);
		rdbtnFemale.setForeground(new Color(0, 128, 128));
		rdbtnFemale.setFont(new Font("Times New Roman", Font.BOLD, 17));
		rdbtnFemale.setBorder(null);
		rdbtnFemale.setBackground(Color.WHITE);
		br.add(rdbtnFemale);
		
		JLabel lblClass = new JLabel("Class:");
		lblClass.setBounds(242, 244, 103, 21);
		contentPane.add(lblClass);
		lblClass.setHorizontalAlignment(SwingConstants.LEFT);
		lblClass.setForeground(new Color(0, 128, 128));
		lblClass.setFont(new Font("Times New Roman", Font.BOLD, 17));
		
		class1 = new JTextField();
		class1.setBounds(363, 246, 206, 20);
		contentPane.add(class1);
		class1.setForeground(new Color(0, 128, 128));
		class1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		class1.setColumns(10);
		class1.setCaretColor(new Color(0, 128, 128));
		class1.setBorder(null);
		class1.setBackground(Color.WHITE);
		
		JSeparator separator_3 = new JSeparator();
		separator_3.setBackground(new Color(0, 128, 128));
		separator_3.setBounds(363, 267, 206, 2);
		contentPane.add(separator_3);
		separator_3.setForeground(new Color(0, 128, 128));
		
		JLabel lblAddress = new JLabel("Address:");
		lblAddress.setBounds(242, 447, 103, 21);
		contentPane.add(lblAddress);
		lblAddress.setHorizontalAlignment(SwingConstants.LEFT);
		lblAddress.setForeground(new Color(0, 128, 128));
		lblAddress.setFont(new Font("Times New Roman", Font.BOLD, 17));
		
		address = new JTextField();
		address.setBounds(363, 446, 206, 20);
		contentPane.add(address);
		address.setForeground(new Color(0, 128, 128));
		address.setFont(new Font("Tahoma", Font.PLAIN, 14));
		address.setColumns(10);
		address.setCaretColor(new Color(0, 128, 128));
		address.setBorder(null);
		address.setBackground(Color.WHITE);
		
		JSeparator separator_4 = new JSeparator();
		separator_4.setBackground(new Color(0, 128, 128));
		separator_4.setBounds(363, 466, 206, 2);
		contentPane.add(separator_4);
		separator_4.setForeground(new Color(0, 128, 128));
		
		JLabel label_1 = new JLabel("ID:");
		label_1.setBounds(242, 142, 103, 22);
		contentPane.add(label_1);
		label_1.setHorizontalAlignment(SwingConstants.LEFT);
		label_1.setForeground(new Color(0, 128, 128));
		label_1.setFont(new Font("Times New Roman", Font.BOLD, 17));
		
		id = new JTextField();
		id.setDisabledTextColor(new Color(192, 192, 192));
		id.setBounds(363, 142, 206, 20);
		contentPane.add(id);
		id.setForeground(new Color(0, 128, 128));
		id.setFont(new Font("Tahoma", Font.PLAIN, 14));
		id.setColumns(10);
		id.setCaretColor(new Color(0, 128, 128));
		id.setBorder(null);
		id.setBackground(Color.WHITE);
		
		JSeparator separator_5 = new JSeparator();
		separator_5.setBackground(new Color(0, 128, 128));
		separator_5.setBounds(363, 163, 206, 2);
		contentPane.add(separator_5);
		separator_5.setForeground(new Color(0, 128, 128));
		
		JLabel lblPhone = new JLabel("Phone:");
		lblPhone.setBounds(242, 414, 103, 21);
		contentPane.add(lblPhone);
		lblPhone.setHorizontalAlignment(SwingConstants.LEFT);
		lblPhone.setForeground(new Color(0, 128, 128));
		lblPhone.setFont(new Font("Times New Roman", Font.BOLD, 17));
		
		phone = new JTextField();
		phone.setBounds(363, 412, 206, 20);
		contentPane.add(phone);
		phone.setForeground(new Color(0, 128, 128));
		phone.setFont(new Font("Tahoma", Font.PLAIN, 14));
		phone.setColumns(10);
		phone.setCaretColor(new Color(0, 128, 128));
		phone.setBorder(null);
		phone.setBackground(Color.WHITE);
		
		JSeparator separator_6 = new JSeparator();
		separator_6.setBackground(new Color(0, 128, 128));
		separator_6.setBounds(363, 433, 206, 2);
		contentPane.add(separator_6);
		separator_6.setForeground(new Color(0, 128, 128));
		
		JLabel lblEmail = new JLabel("Email:");
		lblEmail.setBounds(242, 346, 103, 21);
		contentPane.add(lblEmail);
		lblEmail.setHorizontalAlignment(SwingConstants.LEFT);
		lblEmail.setForeground(new Color(0, 128, 128));
		lblEmail.setFont(new Font("Times New Roman", Font.BOLD, 17));
		
		email = new JTextField();
		email.setBounds(363, 344, 206, 20);
		contentPane.add(email);
		email.setForeground(new Color(0, 128, 128));
		email.setFont(new Font("Tahoma", Font.PLAIN, 14));
		email.setColumns(10);
		email.setCaretColor(new Color(0, 128, 128));
		email.setBorder(null);
		email.setBackground(Color.WHITE);
		
		JSeparator separator_7 = new JSeparator();
		separator_7.setBackground(new Color(0, 128, 128));
		separator_7.setBounds(363, 365, 206, 2);
		contentPane.add(separator_7);
		separator_7.setForeground(new Color(0, 128, 128));
		
		JLabel lblInformation = new JLabel("Information");
		lblInformation.setBounds(150, 104, 315, 26);
		contentPane.add(lblInformation);
		lblInformation.setForeground(new Color(0, 128, 128));
		lblInformation.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblInformation.setHorizontalAlignment(SwingConstants.CENTER);
		
		course = new JTextField();
		course.setBounds(363, 311, 206, 20);
		contentPane.add(course);
		course.setForeground(new Color(0, 128, 128));
		course.setFont(new Font("Tahoma", Font.PLAIN, 14));
		course.setColumns(10);
		course.setCaretColor(new Color(0, 128, 128));
		course.setBorder(null);
		course.setBackground(Color.WHITE);
		
		JSeparator separator_8 = new JSeparator();
		separator_8.setBackground(new Color(0, 128, 128));
		separator_8.setBounds(363, 332, 206, 2);
		contentPane.add(separator_8);
		separator_8.setForeground(new Color(0, 128, 128));
		
		updataimg = new JLabel("");
		updataimg.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		updataimg.setVisible(false);
		updataimg.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				filedialog();
				updataimg.setVisible(false);
			}
		});
		updataimg.setHorizontalTextPosition(SwingConstants.CENTER);
		updataimg.setHorizontalAlignment(SwingConstants.CENTER);
		updataimg.setIcon(new ImageIcon("img\\anh.png"));
		updataimg.setBounds(64, 211, 77, 39);
		contentPane.add(updataimg);
		
		lblimg = new JLabel("");
		lblimg.setDisplayedMnemonic(KeyEvent.VK_STOP);
		lblimg.addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseMoved(MouseEvent arg0) {
				updataimg.setVisible(true);
				lblimg.setEnabled(false);
			}
		});
		lblimg.setIcon(new ImageIcon("img\\person.png"));
		lblimg.setHorizontalTextPosition(SwingConstants.CENTER);
		lblimg.setHorizontalAlignment(SwingConstants.CENTER);
		lblimg.setBackground(Color.WHITE);
		lblimg.setBounds(32, 143, 140, 175);
		contentPane.add(lblimg);
		
		JLabel lblCourse = new JLabel("Course:");
		lblCourse.setHorizontalAlignment(SwingConstants.LEFT);
		lblCourse.setForeground(new Color(0, 128, 128));
		lblCourse.setFont(new Font("Times New Roman", Font.BOLD, 17));
		lblCourse.setBounds(242, 311, 103, 21);
		contentPane.add(lblCourse);
	}
}
