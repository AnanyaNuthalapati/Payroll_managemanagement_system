package project121;


import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class login extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtuser;
	private JTextField txtpwd;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					login frame = new login();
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
	public login() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("User Name");
		lblNewLabel.setBounds(51, 30, 91, 27);
		lblNewLabel.setFont(new Font("Century", Font.ITALIC, 13));
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Password");
		lblNewLabel_1.setBounds(52, 67, 65, 25);
		lblNewLabel_1.setFont(new Font("Century", Font.ITALIC, 13));
		contentPane.add(lblNewLabel_1);
		
		txtuser = new JTextField();
		txtuser.setBounds(161, 35, 96, 19);
		contentPane.add(txtuser);
		txtuser.setColumns(10);
		
		txtpwd = new JTextField();
		txtpwd.setBounds(161, 73, 96, 19);
		contentPane.add(txtpwd);
		txtpwd.setColumns(10);
		
		JButton btnNewButton = new JButton("Login");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(txtuser.getText().equals("Vignesh"))
					if(txtpwd.getText().equals("Sajid"))
					{
						JOptionPane.showMessageDialog(null, "Wlcome");
						Empdetails ed=new Empdetails();
						ed.setVisible(true);
					}
					else
					{
						JOptionPane.showMessageDialog(null,"Check Your UserName And Password Onces");
					}
			}
		});
		btnNewButton.setBounds(110, 131, 85, 21);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Cancle");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnNewButton_1.setBounds(245, 131, 85, 21);
		contentPane.add(btnNewButton_1);
	}
}
