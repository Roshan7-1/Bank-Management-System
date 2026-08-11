import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JButton login, signup, clear;
    JTextField cardTextField;
    JPasswordField pinTextField;

    Login() {

        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null);

        // ===== LOGO =====
        ImageIcon i1 = new ImageIcon(
                ClassLoader.getSystemResource("icons/logo.jpg")
        );
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel label = new JLabel(i3);
        label.setBounds(70, 10, 100, 100);
        add(label);

        // ===== TITLE =====
        JLabel text = new JLabel("Welcome to ATM");
        text.setFont(new Font("Raleway", Font.BOLD, 30));
        text.setBounds(200, 40, 400, 40);
        add(text);

        // ===== CARD NUMBER =====
        JLabel cardno = new JLabel("Card No:");
        cardno.setFont(new Font("Raleway", Font.BOLD, 20));
        cardno.setBounds(120, 150, 150, 30);
        add(cardno);

        cardTextField = new JTextField();
        cardTextField.setBounds(300, 150, 230, 30);
        add(cardTextField);

        // ===== PIN =====
        JLabel pin = new JLabel("PIN:");
        pin.setFont(new Font("Raleway", Font.BOLD, 20));
        pin.setBounds(120, 220, 150, 30);
        add(pin);

        pinTextField = new JPasswordField();
        pinTextField.setBounds(300, 220, 230, 30);
        add(pinTextField);

        // ===== BUTTONS =====
        login = new JButton("SIGN IN");
        login.setBounds(300, 300, 100, 30);
        login.addActionListener(this);
        add(login);

        clear = new JButton("CLEAR");
        clear.setBounds(430, 300, 100, 30);
        clear.addActionListener(this);
        add(clear);

        signup = new JButton("SIGN UP");
        signup.setBounds(300, 350, 230, 30);
        signup.addActionListener(this);
        add(signup);

        getContentPane().setBackground(Color.WHITE);

        setSize(800, 480);
        setLocation(350, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == clear) {
            cardTextField.setText("");
            pinTextField.setText("");
        }

        else if (ae.getSource() == login) {

            String card = cardTextField.getText();
            String pin = new String(pinTextField.getPassword());

            if (card.equals("") || pin.equals("")) {
                JOptionPane.showMessageDialog(null, "Please Enter Card Number and PIN");
            } 
            else {
                try {
                    Conn c = new Conn();

                    String query = "select * from login where cardnumber='" 
                                    + card + "' and pin='" + pin + "'";

                    ResultSet rs = c.s.executeQuery(query);

                    if (rs.next()) {
                        setVisible(false);
                        new Transactions(pin).setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog(null, "Incorrect Card Number or PIN");
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        else if (ae.getSource() == signup) {
            setVisible(false);
            new SignupOne();
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}