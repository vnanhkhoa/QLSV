package doan;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.JTableHeader;

import com.mysql.jdbc.PreparedStatement;

import net.proteanit.sql.DbUtils;

import java.awt.Color;
import java.awt.SystemColor;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JSeparator;
import javax.swing.JComboBox;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.Icon;

import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Insets;

import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.Toolkit;
import java.beans.VetoableChangeListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.beans.PropertyChangeEvent;
import java.awt.event.MouseMotionAdapter;
import javax.swing.JPopupMenu;
import java.awt.Component;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.event.AncestorListener;
import javax.swing.event.AncestorEvent;

public class Show extends JFrame {

	private JPanel contentPane;
	private JTextField seach;
	static JTable tableinfor;
	private JComboBox comboBox;
	private static Connection conn;
	private Statement stat;
	private static PreparedStatement pst;
	private static ResultSet rs;
	String xem = null;
	private JMenuItem infor;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Show frame = new Show();
					frame.setLocationRelativeTo(null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	public static void connectDB() {
		try {
			Class.forName("com.mysql.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "anhkhoa121");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	public static void Inserttable() {
		try {
			connectDB();
			pst=(PreparedStatement) conn.prepareStatement("Select * From manage");
			rs = pst.executeQuery();
			tableinfor.setModel(DbUtils.resultSetToTableModel(rs));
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
	public Show() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("img\\23.png"));
		connectDB();
		setUndecorated(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 950, 502);
		contentPane = new JPanel();
		contentPane.setBackground(SystemColor.scrollbar);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 950, 102);
		panel.setBackground(new Color(0, 128, 128));
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel label = new JLabel("");
		label.setIcon(new ImageIcon("img\\Picture27.png"));
		label.setBounds(341, 28, 33, 20);
		panel.add(label);
		
		comboBox = new JComboBox();
		comboBox.setBorder(null);
		comboBox.setForeground(new Color(0, 128, 128));
		comboBox.setFont(new Font("Times New Roman", Font.BOLD, 15));
		comboBox.setBackground(SystemColor.scrollbar);
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"ID", "Name", "Gender", "Birth", "Email", "Address", "Class", "Course"}));
		comboBox.setBounds(473, 70, 120, 20);
		panel.add(comboBox);
		
		JSeparator separator = new JSeparator();
		separator.setForeground(Color.WHITE);
		separator.setBackground(Color.WHITE);
		separator.setBounds(371, 48, 223, 2);
		panel.add(separator);
		
		seach = new JTextField();
		seach.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent arg0) {
				try {
					connectDB();
					String type = (String)comboBox.getSelectedItem();
					String query = "Select * From manage where "+type+" LIKE  '%"+seach.getText()+"%'";
					pst = (PreparedStatement) conn.prepareStatement(query);
					rs = pst.executeQuery();
					tableinfor.setModel(DbUtils.resultSetToTableModel(rs));
					pst.close();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
		seach.setCaretColor(new Color(255, 255, 255));
		seach.setForeground(new Color(255, 255, 255));
		seach.setBackground(new Color(0, 128, 128));
		seach.setBorder(null);
		seach.setBounds(371, 28, 223, 20);
		panel.add(seach);
		seach.setColumns(10);
		
		JLabel lblX = new JLabel("X");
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
		lblX.setBounds(917, 0, 33, 33);
		panel.add(lblX);
		
		JLabel label_1 = new JLabel("-");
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
		label_1.setBounds(885, 0, 26, 33);
		panel.add(label_1);
		
		JLabel lblHome = new JLabel("Back");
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
		lblHome.setIcon(new ImageIcon("img\\back.png"));
		lblHome.setHorizontalTextPosition(SwingConstants.CENTER);
		lblHome.setForeground(new Color(255, 255, 255));
		lblHome.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblHome.setHorizontalAlignment(SwingConstants.CENTER);
		lblHome.setBounds(0, 0, 56, 62);
		panel.add(lblHome);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(0, 104, 950, 398);
		contentPane.add(scrollPane);
		
		JPopupMenu popupMenu = new JPopupMenu();
		popupMenu.setBackground(SystemColor.control);
		popupMenu.setBorder(null);
		scrollPane.add(popupMenu);
		tableinfor = new JTable() {
			public boolean isCellEditable(int row , int col) {
				return false;
			}
		};
		tableinfor.setSelectionBackground(SystemColor.controlShadow);
		tableinfor.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		tableinfor.setBackground(SystemColor.controlHighlight);
		
		tableinfor.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				 infor in = new infor();
				 int[] selectedRow = tableinfor.getSelectedRows();
				    for (int i = 0; i < selectedRow.length; i++) {
				      	xem = (String) tableinfor.getValueAt(selectedRow[i],0).toString();
				    }
				if (e.getClickCount()% 2 == 0  && e.getButton()==MouseEvent.BUTTON1) {
				     try {
				    	 connectDB();
						  in.setVisible(true);
						  in.setLocationRelativeTo(null);
							PreparedStatement pst = (PreparedStatement) conn.prepareStatement("Select * from manage where ID='"+xem+"'");
							ResultSet rs = pst.executeQuery();
							while (rs.next()) {
								in.id.setText(rs.getString("ID"));
								in.textname.setText(rs.getString("Name"));
								in.textclass.setText(rs.getString("Class"));
								in.textgender.setText(rs.getString("Gender"));
								in.textbirth.setText(rs.getString("Birth"));
								in.textcourse.setText(rs.getString("Course"));
								in.textidcard.setText(rs.getString("IDCard"));
								in.textphone.setText(rs.getString("Phone"));
								in.textemail.setText(rs.getString("Email"));
								in.add.setText(rs.getString("Address"));
								byte[] boid = rs.getBytes("Image");
								ImageIcon img = new ImageIcon(boid);
								Image im = img.getImage().getScaledInstance(in.img.getWidth(), in.img.getHeight(), Image.SCALE_SMOOTH);
								ImageIcon anh = new ImageIcon(im);
								in.img.setIcon(anh);							
							}
							pst.close(); 
						} catch (Exception e1) {
							// TODO: handle exception
						}
				}
			}
			@Override
			public void mouseReleased(MouseEvent e) {
			    if (e.getButton()==MouseEvent.BUTTON3) {
			    	int r = tableinfor.rowAtPoint(e.getPoint());
					tableinfor.setRowSelectionInterval(r, r);
					xem = (String) tableinfor.getValueAt(r,0).toString();
					if (e.isPopupTrigger() && e.getComponent() instanceof JTable) {
						popupMenu.show(tableinfor,e.getX(), e.getY());
					}
				}
				
			}
		});
		
		
		
		
		JMenuItem mntmInforation = new JMenuItem("Update");
		mntmInforation.setHorizontalAlignment(SwingConstants.LEFT);
		mntmInforation.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			 infor in = new infor();
		     try {
		    	 connectDB();
				  in.setVisible(true);
				  in.setLocationRelativeTo(null);
					PreparedStatement pst = (PreparedStatement) conn.prepareStatement("Select * from manage where ID='"+xem+"'");
					ResultSet rs = pst.executeQuery();
					
					while (rs.next()) {
						in.id.setText(rs.getString("ID"));
						in.textname.setText(rs.getString("Name"));
						in.textclass.setText(rs.getString("Class"));
						in.textgender.setText(rs.getString("Gender"));
						in.textbirth.setText(rs.getString("Birth"));
						in.textcourse.setText(rs.getString("Course"));
						in.textidcard.setText(rs.getString("IDCard"));
						in.textphone.setText(rs.getString("Phone"));
						in.textemail.setText(rs.getString("Email"));
						in.add.setText(rs.getString("Address"));
						byte[] boid = rs.getBytes("Image");
						ImageIcon img = new ImageIcon(boid);
						Image im = img.getImage().getScaledInstance(in.img.getWidth(), in.img.getHeight(), Image.SCALE_SMOOTH);
						ImageIcon anh = new ImageIcon(im);
						in.img.setIcon(anh);							
					}
					pst.close(); 
				} catch (Exception e1) {
					// TODO: handle exception
				}
		}
			
		});
		mntmInforation.setFont(new Font("Dialog", Font.BOLD, 13));
		mntmInforation.setForeground(Color.BLACK);
		mntmInforation.setBorder(new MatteBorder(0, 0, 2, 0, (Color) new Color(255, 255, 255)));
		mntmInforation.setIcon(new ImageIcon("img\\edit.png"));
		mntmInforation.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		popupMenu.add(mntmInforation);
		
		JMenuItem mntmAddNew = new JMenuItem("Create");
		mntmAddNew.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				AddNew ts = new AddNew();
				ts.setVisible(true);
				ts.setLocationRelativeTo(null);
				ts.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			}
		});
		mntmAddNew.setHorizontalAlignment(SwingConstants.LEFT);
		mntmAddNew.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		mntmAddNew.setFont(new Font("Dialog", Font.BOLD, 13));
		mntmAddNew.setForeground(Color.BLACK);
		mntmAddNew.setBorder(new MatteBorder(0, 0, 2, 0, (Color) new Color(255, 255, 255)));
		mntmAddNew.setIcon(new ImageIcon("img\\create.png"));
		popupMenu.add(mntmAddNew);
		
		JMenuItem mntmDelete = new JMenuItem("Delete");
		mntmDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int y =JOptionPane.showConfirmDialog(null, "Delete ID:"+xem+"");
				if (y==JOptionPane.OK_OPTION) {
					try {
						connectDB();
						stat =conn.createStatement();
						int n =stat.executeUpdate("delete from manage where ID='"+xem+"'");
						if(n>0) {
							Inserttable();
						}
						else JOptionPane.showMessageDialog(null, "Fail");
						conn.close();
						stat.close();
					} catch (Exception e2) {
						// TODO: handle exception
						e2.printStackTrace();
					}
					
				}
			}
		});
		mntmDelete.setHorizontalAlignment(SwingConstants.LEFT);
		mntmDelete.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		mntmDelete.setFont(new Font("Dialog", Font.BOLD, 13));
		mntmDelete.setForeground(Color.BLACK);
		mntmDelete.setIcon(new ImageIcon("img\\delete.png"));
		popupMenu.add(mntmDelete);
		
		tableinfor.setSurrendersFocusOnKeystroke(true);
		tableinfor.setShowGrid(false);
		tableinfor.setFillsViewportHeight(true);
        tableinfor.setRowHeight(25);
        tableinfor.setAutoCreateRowSorter(true);
        tableinfor.setShowVerticalLines(false);
        tableinfor.setBorder(null);
        JTableHeader th = tableinfor.getTableHeader();
        th.setFont(new Font("Times New Roman", Font.BOLD,14));
        th.setBorder(null);
		scrollPane.setViewportView(tableinfor);
		 Inserttable();
		
	}
	
}
