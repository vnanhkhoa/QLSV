package doan;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.SystemColor;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.ComponentOrientation;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.awt.Toolkit;

public class Teacher extends JFrame {

	private JPanel contentPane;
	private JLabel lblStudent;
	JLabel lbldate;
	JLabel lbltime;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Teacher frame = new Teacher();
					frame.setLocationRelativeTo(null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	public void clock() {
		Thread clock = new Thread() {
			public void run() {
				try {
					while(true) {
					Calendar cal = new GregorianCalendar();
					int day = cal.get(Calendar.DAY_OF_MONTH);
					int month = cal.get(Calendar.MONTH);
					int year = cal.get(Calendar.YEAR);
					
					int se = cal.get(Calendar.SECOND);
					int min = cal.get(Calendar.MINUTE);
					int h = cal.get(Calendar.HOUR_OF_DAY);
					lbldate.setText(""+day+"/"+(month+1)+"/"+year+"");
					lbltime.setText(""+(h)+":"+min+":"+se+"");
					sleep(1000);
					}
				} catch (Exception e) {
					System.out.println(e);
				}
				
			}
		};
		clock.start();
		
	}
	/**
	 * Create the frame.
	 */
	public Teacher() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\hungcuong\\\u1EA3nh\\23.png"));
		setUndecorated(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 589, 456);
		contentPane = new JPanel();
		contentPane.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
		contentPane.setForeground(new Color(0, 128, 128));
		contentPane.setBackground(SystemColor.scrollbar);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 128, 128));
		panel.setBounds(0, 0, 589, 102);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Management");
		lblNewLabel.setForeground(SystemColor.text);
		lblNewLabel.setBackground(SystemColor.text);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(195, 24, 188, 52);
		panel.add(lblNewLabel);
		
		JLabel lblX = new JLabel("X");
		lblX.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblX.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				System.exit(0);
			}
		});
		lblX.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblX.setForeground(SystemColor.window);
		lblX.setHorizontalAlignment(SwingConstants.CENTER);
		lblX.setBounds(561, 0, 28, 39);
		panel.add(lblX);
		
		JLabel label = new JLabel("-");
		label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		label.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				setState(JFrame.ICONIFIED);
			}
		});
		label.setHorizontalAlignment(SwingConstants.CENTER);
		label.setForeground(Color.WHITE);
		label.setFont(new Font("Tahoma", Font.BOLD, 25));
		label.setBounds(533, 0, 28, 39);
		panel.add(label);
		
		JLabel label_1 = new JLabel("");
		label_1.setHorizontalAlignment(SwingConstants.CENTER);
		label_1.setIcon(new ImageIcon("C:\\Users\\hungcuong\\\u1EA3nh\\Picture18.png"));
		label_1.setBounds(0, 0, 124, 102);
		panel.add(label_1);
		
		lbldate = new JLabel("");
		lbldate.setHorizontalAlignment(SwingConstants.RIGHT);
		lbldate.setForeground(new Color(255, 255, 255));
		lbldate.setBounds(480, 62, 103, 14);
		panel.add(lbldate);
		
		lbltime = new JLabel("");
		lbltime.setBounds(505, 77, 78, 14);
		panel.add(lbltime);
		lbltime.setHorizontalAlignment(SwingConstants.RIGHT);
		lbltime.setForeground(Color.WHITE);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(SystemColor.text);
		panel_1.setBounds(137, 161, 101, 102);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		lblStudent = new JLabel("Student");
		lblStudent.setBounds(0, 0, 101, 102);
		panel_1.add(lblStudent);
		lblStudent.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblStudent.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				Show ts = new Show();
				ts.setVisible(true);
				ts.setLocationRelativeTo(null);
				ts.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				dispose();
			}
			
		});
		lblStudent.setBackground(SystemColor.text);
		lblStudent.setHorizontalTextPosition(SwingConstants.CENTER);
		lblStudent.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblStudent.setHorizontalAlignment(SwingConstants.CENTER);
		lblStudent.setIcon(new ImageIcon("C:\\Users\\hungcuong\\\u1EA3nh\\Picture2.png"));
		lblStudent.setForeground(new Color(0, 128, 128));
		lblStudent.setFont(new Font("Tahoma", Font.BOLD, 13));
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(SystemColor.textHighlightText);
		panel_2.setLayout(null);
		panel_2.setBounds(347, 161, 101, 102);
		contentPane.add(panel_2);
		
		JLabel lblUpdate = new JLabel("Point");
		lblUpdate.setBounds(0, 0, 101, 102);
		panel_2.add(lblUpdate);
		lblUpdate.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				updatetc ts = new updatetc();
				ts.setVisible(true);
				ts.setLocationRelativeTo(null);
				ts.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				dispose();
				
			}
		});
		lblUpdate.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblUpdate.setBackground(Color.WHITE);
		lblUpdate.setIcon(new ImageIcon("C:\\Users\\hungcuong\\\u1EA3nh\\2.png"));
		lblUpdate.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblUpdate.setHorizontalTextPosition(SwingConstants.CENTER);
		lblUpdate.setHorizontalAlignment(SwingConstants.CENTER);
		lblUpdate.setForeground(new Color(0, 128, 128));
		lblUpdate.setFont(new Font("Tahoma", Font.BOLD, 13));
		
		JPanel panel_4 = new JPanel();
		panel_4.setBackground(Color.WHITE);
		panel_4.setLayout(null);
		panel_4.setBounds(347, 305, 101, 102);
		contentPane.add(panel_4);
		
		JLabel lblSearch = new JLabel("Logout");
		lblSearch.setBounds(0, 0, 101, 102);
		panel_4.add(lblSearch);
		lblSearch.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblSearch.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Login lg = new Login();
				lg.setVisible(true);
				lg.setLocationRelativeTo(null);
				lg.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				dispose();
			}
		});
		lblSearch.setIcon(new ImageIcon("C:\\Users\\hungcuong\\\u1EA3nh\\Picture25.png"));
		lblSearch.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblSearch.setHorizontalTextPosition(SwingConstants.CENTER);
		lblSearch.setHorizontalAlignment(SwingConstants.CENTER);
		lblSearch.setForeground(new Color(0, 128, 128));
		lblSearch.setFont(new Font("Tahoma", Font.BOLD, 13));
		
		JPanel panel_6 = new JPanel();
		panel_6.setLayout(null);
		panel_6.setBackground(Color.WHITE);
		panel_6.setBounds(137, 305, 101, 102);
		contentPane.add(panel_6);
		
		JLabel lblAdmin = new JLabel("Admin");
		lblAdmin.setBounds(0, 0, 101, 102);
		panel_6.add(lblAdmin);
		lblAdmin.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				admin ts = new admin();
				ts.setVisible(true);
				ts.setLocationRelativeTo(null);
				ts.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				dispose();
			}
		});
		lblAdmin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblAdmin.setIcon(new ImageIcon("C:\\Users\\hungcuong\\\u1EA3nh\\Picture16.png"));
		lblAdmin.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblAdmin.setHorizontalTextPosition(SwingConstants.CENTER);
		lblAdmin.setHorizontalAlignment(SwingConstants.CENTER);
		lblAdmin.setForeground(new Color(0, 128, 128));
		lblAdmin.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblAdmin.setBackground(Color.WHITE);
		clock();
	}
}
