package calculadora;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Color;

public class Calc extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtVisor;
	private double num1=0.0, num2=0.0;
	private double result = 0;
	private char op;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Calc frame = new Calc();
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
	public Calc() {
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 331, 402);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(32, 32, 32));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		txtVisor = new JTextField();
		txtVisor.setForeground(new Color(255, 255, 255));
		txtVisor.setBackground(new Color(32, 32, 32));
		txtVisor.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txtVisor.setBounds(10, 32, 295, 58);
		contentPane.add(txtVisor);
		txtVisor.setColumns(10);

		JButton btn7 = new JButton("7");
		btn7.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btn7.setForeground(new Color(255, 255, 255));
		btn7.setBackground(new Color(0, 0, 98));
		btn7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtVisor.setText(txtVisor.getText()+"7");
			}
		});
		btn7.setBounds(10, 101, 50, 50);
		contentPane.add(btn7);

		JButton btn8 = new JButton("8");
		btn8.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btn8.setForeground(new Color(255, 255, 255));
		btn8.setBackground(new Color(0, 0, 98));
		btn8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtVisor.setText(txtVisor.getText()+"8");
			}
		});
		btn8.setBounds(70, 101, 50, 50);
		contentPane.add(btn8);

		JButton btn9 = new JButton("9");
		btn9.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btn9.setForeground(new Color(255, 255, 255));
		btn9.setBackground(new Color(0, 0, 98));
		btn9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtVisor.setText(txtVisor.getText()+"9");
			}
		});
		btn9.setBounds(130, 101, 50, 50);
		contentPane.add(btn9);

		JButton btn4 = new JButton("4");
		btn4.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btn4.setForeground(new Color(255, 255, 255));
		btn4.setBackground(new Color(0, 0, 98));
		btn4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtVisor.setText(txtVisor.getText()+"4");
			}
		});
		btn4.setBounds(10, 162, 50, 50);
		contentPane.add(btn4);

		JButton btn5 = new JButton("5");
		btn5.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btn5.setForeground(new Color(255, 255, 255));
		btn5.setBackground(new Color(0, 0, 98));
		btn5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtVisor.setText(txtVisor.getText()+"5");
			}
		});
		btn5.setBounds(70, 162, 50, 50);
		contentPane.add(btn5);

		JButton btn6 = new JButton("6");
		btn6.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btn6.setForeground(new Color(255, 255, 255));
		btn6.setBackground(new Color(0, 0, 98));
		btn6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtVisor.setText(txtVisor.getText()+"6");
			}
		});
		btn6.setBounds(130, 162, 50, 50);
		contentPane.add(btn6);

		JButton btnPonto = new JButton(".");
		btnPonto.setForeground(new Color(255, 255, 255));
		btnPonto.setBackground(new Color(0, 0, 98));
		btnPonto.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtVisor.setText(txtVisor.getText()+".");
			}
		});
		btnPonto.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnPonto.setBounds(10, 284, 50, 50);
		contentPane.add(btnPonto);

		JButton btn0 = new JButton("0");
		btn0.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btn0.setForeground(new Color(255, 255, 255));
		btn0.setBackground(new Color(0, 0, 98));
		btn0.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtVisor.setText(txtVisor.getText()+"0");
			}
		});
		btn0.setBounds(70, 284, 50, 50);
		contentPane.add(btn0);

		JButton btnCE = new JButton("CE");
		btnCE.setFont(new Font("Tahoma", Font.PLAIN, 13));
		btnCE.setForeground(new Color(255, 255, 255));
		btnCE.setBackground(new Color(0, 0, 98));
		btnCE.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtVisor.setText("");
				op = '+';
				num1 = 0.0;
				num2 = 0.0;
				result = 0.0;
			}
		});
		btnCE.setBounds(130, 284, 50, 50);
		contentPane.add(btnCE);

		JButton btn1 = new JButton("1");
		btn1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btn1.setForeground(new Color(255, 255, 255));
		btn1.setBackground(new Color(0, 0, 98));
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {				
				txtVisor.setText(txtVisor.getText()+"1");
			}
		});
		btn1.setBounds(10, 223, 50, 50);
		contentPane.add(btn1);

		JButton btn2 = new JButton("2");
		btn2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btn2.setForeground(new Color(255, 255, 255));
		btn2.setBackground(new Color(0, 0, 98));
		btn2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtVisor.setText(txtVisor.getText()+"2");
			}
		});
		btn2.setBounds(70, 223, 50, 50);
		contentPane.add(btn2);

		JButton btn3 = new JButton("3");
		btn3.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btn3.setForeground(new Color(255, 255, 255));
		btn3.setBackground(new Color(0, 0, 98));
		btn3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtVisor.setText(txtVisor.getText()+"3");
			}
		});
		btn3.setBounds(130, 223, 50, 50);
		contentPane.add(btn3);

		JButton btnSoma = new JButton("+");
		btnSoma.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnSoma.setForeground(new Color(255, 255, 255));
		btnSoma.setBackground(new Color(0, 0, 98));
		btnSoma.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try { 
					num1 = Double.parseDouble(txtVisor.getText());

					op = '+';
					txtVisor.setText("");
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null,"Erro: " + ex.getMessage());
					txtVisor.setText("");
				}
			}
		});
		btnSoma.setBounds(198, 101, 50, 50);
		contentPane.add(btnSoma);

		JButton btnSub = new JButton("-");
		btnSub.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnSub.setForeground(new Color(255, 255, 255));
		btnSub.setBackground(new Color(0, 0, 98));
		btnSub.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try { 
					num1 = Double.parseDouble(txtVisor.getText());

					op = '-';
					txtVisor.setText("");
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null,"Erro: " + ex.getMessage());
					txtVisor.setText("");
				}
			}
		});
		btnSub.setBounds(198, 162, 50, 50);
		contentPane.add(btnSub);

		JButton btnVezes = new JButton("x");
		btnVezes.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnVezes.setForeground(new Color(255, 255, 255));
		btnVezes.setBackground(new Color(0, 0, 98));
		btnVezes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try { 
					num1 = Double.parseDouble(txtVisor.getText());

					op = 'x';
					txtVisor.setText("");
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null,"Erro: " + ex.getMessage());
					txtVisor.setText("");
				}
			}
		});
		btnVezes.setBounds(198, 223, 50, 50);
		contentPane.add(btnVezes);

		JButton btnDiv = new JButton("/");
		btnDiv.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnDiv.setForeground(new Color(255, 255, 255));
		btnDiv.setBackground(new Color(0, 0, 98));
		btnDiv.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try { 
					num1 = Double.parseDouble(txtVisor.getText());

					op = '/';
					txtVisor.setText("");
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null,"Erro: " + ex.getMessage());
					txtVisor.setText("");
				}
			}
		});
		btnDiv.setBounds(198, 284, 50, 50);
		contentPane.add(btnDiv);

		JButton btnIgual = new JButton("=");
		btnIgual.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnIgual.setForeground(new Color(255, 255, 255));
		btnIgual.setBackground(new Color(0, 0, 98));
		btnIgual.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				try { 
					num2 = Double.parseDouble(txtVisor.getText());
					switch (op) {
					case '+': 		
						result = num1+num2;
						txtVisor.setText(String.valueOf(result));
						break;
					case '-': 		
						result = num1-num2;
						txtVisor.setText(String.valueOf(result));
						break;
					case 'x': 		
						result = num1*num2;
						txtVisor.setText(String.valueOf(result));
						break;
					case '/': 		
						result = num1/num2;
						txtVisor.setText(String.valueOf(result));
						break;
					default: 
						JOptionPane.showMessageDialog(null, "operação inválida");
						break;
					}

				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null,"Erro: " + ex.getMessage());
					txtVisor.setText("");
				}
			}
		});
		btnIgual.setBounds(255, 223, 50, 111);
		contentPane.add(btnIgual);

		JButton btnClear = new JButton("C");
		btnClear.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnClear.setForeground(new Color(255, 255, 255));
		btnClear.setBackground(new Color(0, 0, 98));
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtVisor.setText("");
			}
		});
		btnClear.setBounds(255, 162, 50, 50);
		contentPane.add(btnClear);

		JButton btnN = new JButton("+/-");
		btnN.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btnN.setForeground(new Color(255, 255, 255));
		btnN.setBackground(new Color(0, 0, 98));
		btnN.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double v1= Double.parseDouble(txtVisor.getText());
				txtVisor.setText(String.valueOf(v1*-1)); 

			}
		});
		btnN.setBounds(255, 101, 50, 50);
		contentPane.add(btnN);

	}
}
