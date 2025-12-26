package doan;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dialog;
import java.awt.EventQueue;
import java.awt.FileDialog;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Image;
import java.awt.SystemColor;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileSystemView;
import javax.swing.table.JTableHeader;
import javax.swing.tree.DefaultMutableTreeNode;

import com.mysql.jdbc.PreparedStatement;

import net.proteanit.sql.DbUtils;

import javax.swing.JTable;
import javax.swing.JScrollPane;

public class diem extends JFrame {

	private JPanel contentPane;
	static JTextField textname;
	static JTextField textclass;
	static JTextField textgender;
	static JTextField textcourse;
	static JTextField textemail;
	static JTextField textphone;
	static JTextField textidcard;
	static JTextField textbirth;
	static JTextField add;
	static JLabel id,img,anh;
	private String image,filename;
	private Connection conn;
	byte[] boid;
	private JTable table;
	private JScrollPane scrollPane;
	private Statement stat;
	private static PreparedStatement pst;
	private static ResultSet rs;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					diem frame = new diem();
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
	public byte[] reIcon() throws IOException {
			InputStream imgg=new FileInputStream(new File(filename));
			ByteArrayOutputStream bos = new ByteArrayOutputStream();
	        byte buf[] = new byte[1024];
	        for (int readNum; (readNum = imgg.read(buf)) != -1;) {
	            bos.write(buf, 0, readNum);
	        }
	        boid=bos.toByteArray();
		return boid;
	}
	public void Inserttable() {
		String s=ShowStudent.xem;
		try {
			connectDB();
			pst=(PreparedStatement) conn.prepareStatement("Select c.Subject,b.CC,b.BT,b.GK,b.CK,b.TB,b.DC,b.XL "
					+ "From manage a INNER JOIN point b on a.ID=b.ID INNER JOIN subject c on b.IDS=c.IDS where a.ID='"+s+"'");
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
	public diem() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("img\\23.png"));
		setUndecorated(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 901, 569);
		contentPane = new JPanel();
		contentPane.setBackground(SystemColor.control);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("img\\exit.png"));
		lblNewLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblNewLabel.setToolTipText("Close");
		lblNewLabel.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				dispose();
			}
		});
		
		lblNewLabel.setForeground(Color.RED);
		lblNewLabel.setFont(new Font("Vinhan", Font.BOLD, 25));
		lblNewLabel.setHorizontalTextPosition(SwingConstants.CENTER);
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(867, 0, 34, 35);
		contentPane.add(lblNewLabel);
		
		JLabel lblInformation = new JLabel("INFORMATION");
		lblInformation.setForeground(new Color(0, 128, 128));
		lblInformation.setFont(new Font("Vinhan", Font.BOLD, 35));
		lblInformation.setHorizontalAlignment(SwingConstants.CENTER);
		lblInformation.setBounds(139, 0, 649, 43);
		contentPane.add(lblInformation);
		
		img = new JLabel("");
		img.setHorizontalAlignment(SwingConstants.CENTER);
		img.setIcon(new ImageIcon("img\\person.png"));
		img.setBounds(23, 67, 141, 171);
		contentPane.add(img);
		
		JLabel lblNewLabel_1 = new JLabel("ID:");
		lblNewLabel_1.setForeground(new Color(0, 128, 128));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lblNewLabel_1.setBounds(191, 67, 74, 23);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblName = new JLabel("Name:");
		lblName.setForeground(new Color(0, 128, 128));
		lblName.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lblName.setBounds(191, 101, 74, 23);
		contentPane.add(lblName);
		
		textname = new JTextField();
		textname.setEditable(false);
		textname.setBackground(SystemColor.control);
		textname.setFont(new Font("Times New Roman", Font.BOLD, 17));
		textname.setColumns(10);
		textname.setBorder(null);
		textname.setBounds(288, 101, 214, 23);
		contentPane.add(textname);
		
		JLabel lblGender = new JLabel("Gender:");
		lblGender.setForeground(new Color(0, 128, 128));
		lblGender.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lblGender.setBounds(374, 135, 59, 23);
		contentPane.add(lblGender);
		
		textclass = new JTextField();
		textclass.setEditable(false);
		textclass.setBackground(SystemColor.control);
		textclass.setFont(new Font("Times New Roman", Font.BOLD, 17));
		textclass.setColumns(10);
		textclass.setBorder(null);
		textclass.setBounds(288, 135, 74, 23);
		contentPane.add(textclass);
		
		JLabel lblClass = new JLabel("Class:");
		lblClass.setForeground(new Color(0, 128, 128));
		lblClass.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lblClass.setBounds(191, 135, 45, 23);
		contentPane.add(lblClass);
		
		textgender = new JTextField();
		textgender.setEditable(false);
		textgender.setBackground(SystemColor.control);
		textgender.setFont(new Font("Times New Roman", Font.BOLD, 17));
		textgender.setColumns(10);
		textgender.setBorder(null);
		textgender.setBounds(438, 135, 64, 23);
		contentPane.add(textgender);
		
		JLabel lblPhone = new JLabel("Course:");
		lblPhone.setForeground(new Color(0, 128, 128));
		lblPhone.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lblPhone.setBounds(191, 203, 74, 23);
		contentPane.add(lblPhone);
		
		textcourse = new JTextField();
		textcourse.setEditable(false);
		textcourse.setBackground(SystemColor.control);
		textcourse.setFont(new Font("Times New Roman", Font.BOLD, 17));
		textcourse.setColumns(10);
		textcourse.setBorder(null);
		textcourse.setBounds(288, 203, 214, 23);
		contentPane.add(textcourse);
		
		JLabel lblEmail = new JLabel("Email:");
		lblEmail.setForeground(new Color(0, 128, 128));
		lblEmail.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lblEmail.setBounds(539, 67, 74, 23);
		contentPane.add(lblEmail);
		
		textemail = new JTextField();
		textemail.setEditable(false);
		textemail.setBackground(SystemColor.control);
		textemail.setFont(new Font("Times New Roman", Font.BOLD, 17));
		textemail.setColumns(10);
		textemail.setBorder(null);
		textemail.setBounds(636, 67, 214, 23);
		contentPane.add(textemail);
		
		JLabel label_2 = new JLabel("Phone:");
		label_2.setForeground(new Color(0, 128, 128));
		label_2.setFont(new Font("Tahoma", Font.PLAIN, 17));
		label_2.setBounds(539, 101, 74, 23);
		contentPane.add(label_2);
		
		textphone = new JTextField();
		textphone.setEditable(false);
		textphone.setBackground(SystemColor.control);
		textphone.setFont(new Font("Times New Roman", Font.BOLD, 17));
		textphone.setColumns(10);
		textphone.setBorder(null);
		textphone.setBounds(636, 101, 214, 23);
		contentPane.add(textphone);
		
		JLabel lblIdCard = new JLabel("ID Card:");
		lblIdCard.setForeground(new Color(0, 128, 128));
		lblIdCard.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lblIdCard.setBounds(539, 135, 74, 23);
		contentPane.add(lblIdCard);
		
		textidcard = new JTextField();
		textidcard.setEditable(false);
		textidcard.setBackground(SystemColor.control);
		textidcard.setFont(new Font("Times New Roman", Font.BOLD, 17));
		textidcard.setColumns(10);
		textidcard.setBorder(null);
		textidcard.setBounds(636, 135, 214, 23);
		contentPane.add(textidcard);
		
		JLabel lblBirth = new JLabel("Birth:");
		lblBirth.setForeground(new Color(0, 128, 128));
		lblBirth.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lblBirth.setBounds(191, 169, 74, 23);
		contentPane.add(lblBirth);
		
		textbirth = new JTextField();
		textbirth.setEditable(false);
		textbirth.setBackground(SystemColor.control);
		textbirth.setFont(new Font("Times New Roman", Font.BOLD, 17));
		textbirth.setColumns(10);
		textbirth.setBorder(null);
		textbirth.setBounds(288, 169, 214, 23);
		contentPane.add(textbirth);
		
		JLabel lblAddress = new JLabel("Address:");
		lblAddress.setForeground(new Color(0, 128, 128));
		lblAddress.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lblAddress.setBounds(539, 169, 74, 23);
		contentPane.add(lblAddress);
		
		add = new JTextField();
		add.setEditable(false);
		add.setBackground(SystemColor.control);
		add.setFont(new Font("Times New Roman", Font.BOLD, 17));
		add.setColumns(10);
		add.setBorder(null);
		add.setBounds(636, 169, 214, 23);
		contentPane.add(add);
		
		id = new JLabel("");
		id.setFont(new Font("Times New Roman", Font.BOLD, 17));
		id.setBounds(288, 67, 214, 23);
		contentPane.add(id);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(12, 272, 877, 285);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setBackground(SystemColor.scrollbar);
		table.setRowMargin(9);
		table.setFont(new Font("Tahoma", Font.PLAIN, 15));
		table.setSurrendersFocusOnKeystroke(true);
		table.setShowGrid(false);
		table.setFillsViewportHeight(true);
		table.setRowHeight(25);
		table.setAutoCreateRowSorter(true);
		table.setShowVerticalLines(false);
		table.setBorder(null);
        JTableHeader th = table.getTableHeader();
        th.setFont(new Font("Times New Roman", Font.BOLD,14));
        th.setBorder(null);
		scrollPane.setViewportView(table);
		Inserttable();
		
	}
}
