package doan;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.SystemColor;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.awt.Cursor;
import java.awt.Toolkit;

public class student extends JFrame {

	private JPanel contentPane;
	JLabel lbldate,labeltime;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					student frame = new student();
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
					labeltime.setText(""+(h)+":"+min+":"+se+"");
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
	public student() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\hungcuong\\\u1EA3nh\\23.png"));
		setUndecorated(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 618, 434);
		contentPane = new JPanel();
		contentPane.setBackground(SystemColor.scrollbar);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 128, 128));
		panel.setBounds(0, 0, 618, 105);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblManagement = new JLabel("Management");
		lblManagement.setHorizontalAlignment(SwingConstants.CENTER);
		lblManagement.setForeground(SystemColor.text);
		lblManagement.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblManagement.setBounds(216, 33, 220, 38);
		panel.add(lblManagement);
		
		JLabel lblX = new JLabel("X");
		lblX.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblX.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				System.exit(0);
			}
		});
		lblX.setHorizontalAlignment(SwingConstants.CENTER);
		lblX.setForeground(Color.WHITE);
		lblX.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblX.setBounds(590, 0, 28, 38);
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
		label.setBounds(552, 0, 28, 38);
		panel.add(label);
		
		JLabel label_1 = new JLabel("");
		label_1.setHorizontalAlignment(SwingConstants.CENTER);
		label_1.setIcon(new ImageIcon("C:\\Users\\hungcuong\\\u1EA3nh\\Picture20.png"));
		label_1.setBounds(0, 0, 125, 105);
		panel.add(label_1);
		
		lbldate = new JLabel("");
		lbldate.setFont(new Font("Tahoma", Font.BOLD, 12));
		lbldate.setHorizontalAlignment(SwingConstants.RIGHT);
		lbldate.setForeground(new Color(255, 255, 255));
		lbldate.setBounds(522, 69, 89, 14);
		panel.add(lbldate);
		
		labeltime = new JLabel("");
		labeltime.setHorizontalAlignment(SwingConstants.RIGHT);
		labeltime.setForeground(Color.WHITE);
		labeltime.setFont(new Font("Tahoma", Font.BOLD, 12));
		labeltime.setBounds(532, 84, 79, 14);
		panel.add(labeltime);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(134, 153, 97, 91);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblStudent = new JLabel("Student");
		lblStudent.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblStudent.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				ShowStudent lg = new ShowStudent();
				lg.setVisible(true);
				lg.setLocationRelativeTo(null);
				lg.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				dispose();
			}
		});
		lblStudent.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblStudent.setIcon(new ImageIcon("C:\\Users\\hungcuong\\\u1EA3nh\\Picture2.png"));
		lblStudent.setForeground(new Color(0, 128, 128));
		lblStudent.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblStudent.setHorizontalTextPosition(SwingConstants.CENTER);
		lblStudent.setHorizontalAlignment(SwingConstants.CENTER);
		lblStudent.setBounds(0, 0, 97, 91);
		panel_1.add(lblStudent);
		
		JPanel panel_2 = new JPanel();
		panel_2.setLayout(null);
		panel_2.setBounds(365, 153, 97, 91);
		contentPane.add(panel_2);
		
		JLabel lblUpdate = new JLabel("Update");
		lblUpdate.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblUpdate.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				updatestudent lg = new updatestudent();
				lg.setVisible(true);
				lg.setLocationRelativeTo(null);
				lg.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				dispose();
			}
		});
		lblUpdate.setIcon(new ImageIcon("C:\\Users\\hungcuong\\\u1EA3nh\\2.png"));
		lblUpdate.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblUpdate.setHorizontalTextPosition(SwingConstants.CENTER);
		lblUpdate.setHorizontalAlignment(SwingConstants.CENTER);
		lblUpdate.setForeground(new Color(0, 128, 128));
		lblUpdate.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblUpdate.setBounds(0, 0, 97, 91);
		panel_2.add(lblUpdate);
		
		JPanel panel_3 = new JPanel();
		panel_3.setLayout(null);
		panel_3.setBounds(134, 314, 97, 91);
		contentPane.add(panel_3);
		
		JLabel lblSo = new JLabel("Point");
		lblSo.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblSo.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				point lg = new point();
				lg.setVisible(true);
				lg.setLocationRelativeTo(null);
				lg.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				dispose();
			}
		});
		lblSo.setIcon(new ImageIcon("C:\\Users\\hungcuong\\\u1EA3nh\\Picture23.png"));
		lblSo.setVerticalTextPosition(SwingConstants.BOTTOM);
		lblSo.setHorizontalTextPosition(SwingConstants.CENTER);
		lblSo.setHorizontalAlignment(SwingConstants.CENTER);
		lblSo.setForeground(new Color(0, 128, 128));
		lblSo.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblSo.setBounds(0, 0, 97, 91);
		panel_3.add(lblSo);
		
		JPanel panel_4 = new JPanel();
		panel_4.setLayout(null);
		panel_4.setBounds(365, 314, 97, 91);
		contentPane.add(panel_4);
		
		JLabel lblSearch = new JLabel("Logout");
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
		lblSearch.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblSearch.setBounds(0, 0, 97, 91);
		panel_4.add(lblSearch);
		clock();
	}

}
