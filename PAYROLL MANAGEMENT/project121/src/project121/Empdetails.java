package project121;

import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Empdetails extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel txtid;
	private JTextField txtname;
	private JTextField txtempid;
	private JTextField txtdname;
	private JTextField txtdob;
	private JTextField txtbn;
	private JTextField txttime;
	private JTextField txtjoin;
	private JTextField txtgen;
	private JTextField txtpn;
	private JTextField txtaddress;
	private JTextField txtan;
	private JTextField txtsal;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Empdetails frame = new Empdetails();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Empdetails() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//setBounds(100, 100, 928, 535);
		setSize(950,600);
		txtid = new JPanel();
		txtid.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(txtid);
		txtid.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Emp Name");
		lblNewLabel.setBounds(36, 63, 115, 29);
		lblNewLabel.setFont(new Font("Century Gothic", Font.PLAIN, 13));
		txtid.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Emp Id");
		lblNewLabel_1.setFont(new Font("Century", Font.ITALIC, 13));
		lblNewLabel_1.setBounds(36, 113, 78, 13);
		txtid.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Dept");
		lblNewLabel_2.setFont(new Font("Century", Font.ITALIC, 13));
		lblNewLabel_2.setBounds(43, 143, 71, 13);
		txtid.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Emp DOB");
		lblNewLabel_3.setFont(new Font("Century", Font.ITALIC, 13));
		lblNewLabel_3.setBounds(36, 166, 78, 29);
		txtid.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Date of Joining");
		lblNewLabel_4.setFont(new Font("Century", Font.ITALIC, 13));
		lblNewLabel_4.setBounds(456, 69, 99, 18);
		txtid.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Gender");
		lblNewLabel_5.setFont(new Font("Century", Font.ITALIC, 13));
		lblNewLabel_5.setBounds(456, 113, 78, 13);
		txtid.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Phone No");
		lblNewLabel_6.setFont(new Font("Century", Font.ITALIC, 13));
		lblNewLabel_6.setBounds(456, 143, 74, 13);
		txtid.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("Address");
		lblNewLabel_7.setFont(new Font("Century Gothic", Font.ITALIC, 13));
		lblNewLabel_7.setBounds(456, 173, 68, 13);
		txtid.add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel(" Hour\r\n Per Day");
		lblNewLabel_8.setBackground(new Color(240, 240, 240));
		lblNewLabel_8.setFont(new Font("Century Gothic", Font.ITALIC, 13));
		lblNewLabel_8.setBounds(36, 254, 99, 29);
		txtid.add(lblNewLabel_8);
		
		JLabel lblNewLabel_10 = new JLabel(" salary ");
		lblNewLabel_10.setFont(new Font("Century Gothic", Font.ITALIC, 13));
		lblNewLabel_10.setBounds(456, 262, 52, 13);
		txtid.add(lblNewLabel_10);
		
		JLabel lblNewLabel_11 = new JLabel("Bank Name");
		lblNewLabel_11.setFont(new Font("Century Gothic", Font.ITALIC, 13));
		lblNewLabel_11.setBounds(36, 217, 78, 13);
		txtid.add(lblNewLabel_11);
		
		JLabel lblNewLabel_12 = new JLabel("Bank account no");
		lblNewLabel_12.setFont(new Font("Century Gothic", Font.ITALIC, 13));
		lblNewLabel_12.setBounds(454, 217, 120, 13);
		txtid.add(lblNewLabel_12);
		
		txtname = new JTextField();
		txtname.setFont(new Font("Century Gothic", Font.ITALIC, 13));
		txtname.setBounds(161, 68, 211, 19);
		txtid.add(txtname);
		txtname.setColumns(10);
		
		txtempid = new JTextField();
		txtempid.setBounds(161, 111, 211, 19);
		txtid.add(txtempid);
		txtempid.setColumns(10);
		
		txtdname = new JTextField();
		txtdname.setBounds(161, 141, 211, 19);
		txtid.add(txtdname);
		txtdname.setColumns(10);
		
		txtdob = new JTextField();
		txtdob.setBounds(161, 172, 211, 19);
		txtid.add(txtdob);
		txtdob.setColumns(10);
		
		txtbn = new JTextField();
		txtbn.setBackground(new Color(255, 255, 255));
		txtbn.setFont(new Font("Century Gothic", Font.ITALIC, 13));
		txtbn.setBounds(159, 211, 213, 19);
		txtid.add(txtbn);
		txtbn.setColumns(10);
		
		txttime = new JTextField();
		txttime.setBounds(161, 261, 211, 19);
		txtid.add(txttime);
		txttime.setColumns(10);
		
		txtjoin = new JTextField();
		txtjoin.setBounds(631, 70, 223, 19);
		txtid.add(txtjoin);
		txtjoin.setColumns(10);
		
		txtgen = new JTextField();
		txtgen.setFont(new Font("Century Gothic", Font.ITALIC, 13));
		txtgen.setColumns(10);
		txtgen.setBounds(631, 99, 223, 19);
		txtid.add(txtgen);
		
		txtpn = new JTextField();
		txtpn.setColumns(10);
		txtpn.setBounds(631, 128, 223, 19);
		txtid.add(txtpn);
		
		txtaddress = new JTextField();
		txtaddress.setColumns(10);
		txtaddress.setBounds(631, 172, 223, 19);
		txtid.add(txtaddress);
		
		txtan = new JTextField();
		txtan.setColumns(10);
		txtan.setBounds(631, 216, 223, 19);
		txtid.add(txtan);
		
		txtsal = new JTextField();
		txtsal.setColumns(10);
		txtsal.setBounds(631, 261, 223, 19);
		txtid.add(txtsal);
		
		JButton btnNewButton = new JButton("Submit");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try
				{
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/payroll","root","vignesh");
					PreparedStatement ps=con.prepareStatement("insert into payroll1 values(?,?,?,?,?,?,?,?,?,?,?,?)");
					ps.setString(1,txtempid.getText());
					ps.setString(2, txtname.getText());
					ps.setString(3, txtgen.getText());
					ps.setString(4, txtdob.getText());
					ps.setString(5, txtpn.getText());
					ps.setString(6, txtaddress.getText());
					ps.setString(7, txtdname.getText());
					ps.setString(8, txtjoin.getText());
					ps.setString(9, txtbn.getText());
					ps.setString(10, txtan.getText());
					ps.setString(11, txtsal.getText());
					ps.setString(12, txttime.getText());
					ps.executeUpdate();
					System.out.println("1 row has inserted");
				}
				catch(Exception e1)
				{
					e1.printStackTrace();
					System.out.println("Driver has loaded successfully");
		
				}
				JOptionPane.showConfirmDialog(null, "Are you sure to store data! ");
			}
		});
		btnNewButton.setFont(new Font("Century Gothic", Font.ITALIC, 13));
		btnNewButton.setBounds(228, 358, 85, 21);
		txtid.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Cancle");
		btnNewButton_1.setFont(new Font("Century Gothic", Font.ITALIC, 12));
		btnNewButton_1.setBounds(577, 360, 85, 21);
		txtid.add(btnNewButton_1);
	}
}
