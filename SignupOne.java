import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;

public class SignupOne extends JFrame implements ActionListener {

    JTextField t1, t2, t3, t4, t5, t6, t7;
    JRadioButton r1, r2, r3, r4, r5;
    JButton b;
    JDateChooser dateChooser;

    Random ran = new Random();
    long first4 = (Math.abs(ran.nextLong()) % 9000L) + 1000L;
    String first = "" + first4;

    SignupOne() {

        setTitle("NEW ACCOUNT APPLICATION FORM");
        setLayout(null);

        JLabel l1 = new JLabel("APPLICATION FORM NO. " + first);
        l1.setFont(new Font("Raleway", Font.BOLD, 30));
        l1.setBounds(140, 20, 600, 40);
        add(l1);

        JLabel l2 = new JLabel("Page 1: Personal Details");
        l2.setFont(new Font("Raleway", Font.BOLD, 20));
        l2.setBounds(290, 80, 600, 30);
        add(l2);

        // Name
        JLabel l3 = new JLabel("Name:");
        l3.setBounds(100, 140, 200, 30);
        add(l3);

        t1 = new JTextField();
        t1.setBounds(300, 140, 400, 30);
        add(t1);

        // Father's Name
        JLabel l4 = new JLabel("Father's Name:");
        l4.setBounds(100, 190, 200, 30);
        add(l4);

        t2 = new JTextField();
        t2.setBounds(300, 190, 400, 30);
        add(t2);

        // DOB
        JLabel l5 = new JLabel("Date of Birth:");
        l5.setBounds(100, 240, 200, 30);
        add(l5);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(300, 240, 400, 30);
        dateChooser.setDateFormatString("dd-MM-yyyy");
        add(dateChooser);

        // Gender
        JLabel l6 = new JLabel("Gender:");
        l6.setBounds(100, 290, 200, 30);
        add(l6);

        r1 = new JRadioButton("Male");
        r2 = new JRadioButton("Female");

        r1.setBounds(300, 290, 100, 30);
        r2.setBounds(450, 290, 100, 30);

        r1.setOpaque(false);
        r2.setOpaque(false);

        ButtonGroup groupgender = new ButtonGroup();
        groupgender.add(r1);
        groupgender.add(r2);

        add(r1);
        add(r2);

        // Email
        JLabel l7 = new JLabel("Email:");
        l7.setBounds(100, 340, 200, 30);
        add(l7);

        t3 = new JTextField();
        t3.setBounds(300, 340, 400, 30);
        add(t3);

        // Marital Status
        JLabel l8 = new JLabel("Marital Status:");
        l8.setBounds(100, 390, 200, 30);
        add(l8);

        r3 = new JRadioButton("Married");
        r4 = new JRadioButton("Unmarried");
        r5 = new JRadioButton("Other");

        r3.setBounds(300, 390, 100, 30);
        r4.setBounds(450, 390, 100, 30);
        r5.setBounds(600, 390, 100, 30);

        r3.setOpaque(false);
        r4.setOpaque(false);
        r5.setOpaque(false);

        ButtonGroup groupstatus = new ButtonGroup();
        groupstatus.add(r3);
        groupstatus.add(r4);
        groupstatus.add(r5);

        add(r3);
        add(r4);
        add(r5);

        // Address
        JLabel l9 = new JLabel("Address:");
        l9.setBounds(100, 440, 200, 30);
        add(l9);

        t4 = new JTextField();
        t4.setBounds(300, 440, 400, 30);
        add(t4);

        // City
        JLabel l10 = new JLabel("City:");
        l10.setBounds(100, 490, 200, 30);
        add(l10);

        t5 = new JTextField();
        t5.setBounds(300, 490, 400, 30);
        add(t5);

        // Pin
        JLabel l11 = new JLabel("Pin Code:");
        l11.setBounds(100, 540, 200, 30);
        add(l11);

        t6 = new JTextField();
        t6.setBounds(300, 540, 400, 30);
        add(t6);

        // State
        JLabel l12 = new JLabel("State:");
        l12.setBounds(100, 590, 200, 30);
        add(l12);

        t7 = new JTextField();
        t7.setBounds(300, 590, 400, 30);
        add(t7);

        // Button
        b = new JButton("Next");
        b.setBounds(620, 660, 100, 35);
        b.setBackground(Color.BLACK);
        b.setForeground(Color.WHITE);
        add(b);

        b.addActionListener(this);

        getContentPane().setBackground(Color.WHITE);
        setSize(850, 800);
        setLocation(500, 120);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        String name = t1.getText().trim();
        String fname = t2.getText().trim();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText().trim();

        String gender = null;
        if (r1.isSelected()) gender = "Male";
        else if (r2.isSelected()) gender = "Female";

        String email = t3.getText().trim();

        String marital = null;
        if (r3.isSelected()) marital = "Married";
        else if (r4.isSelected()) marital = "Unmarried";
        else if (r5.isSelected()) marital = "Other";

        String address = t4.getText().trim();
        String city = t5.getText().trim();
        String pin = t6.getText().trim();
        String state = t7.getText().trim();

        try {

            if (name.equals("")) {
                JOptionPane.showMessageDialog(this, "Name is Required");
                return;
            }

            if (fname.equals("")) {
                JOptionPane.showMessageDialog(this, "Father's Name is Required");
                return;
            }

            if (dob.equals("")) {
                JOptionPane.showMessageDialog(this, "Date of Birth is Required");
                return;
            }

            if (gender == null) {
                JOptionPane.showMessageDialog(this, "Please Select Gender");
                return;
            }

            if (email.equals("") || !email.contains("@") || !email.contains(".")) {
                JOptionPane.showMessageDialog(this, "Enter Valid Email Address");
                return;
            }

            if (marital == null) {
                JOptionPane.showMessageDialog(this, "Please Select Marital Status");
                return;
            }

            if (address.equals("")) {
                JOptionPane.showMessageDialog(this, "Address is Required");
                return;
            }

            if (city.equals("")) {
                JOptionPane.showMessageDialog(this, "City is Required");
                return;
            }

            if (!pin.matches("\\d{6}")) {
                JOptionPane.showMessageDialog(this, "Pin Code must be 6 digits");
                return;
            }

            if (state.equals("")) {
                JOptionPane.showMessageDialog(this, "State is Required");
                return;
            }

            Conn c = new Conn();

            String query = "insert into signup values('" + first + "','" + name + "','" + fname + "','" +
                    dob + "','" + gender + "','" + email + "','" + marital + "','" +
                    address + "','" + city + "','" + pin + "','" + state + "')";

            c.s.executeUpdate(query);

            JOptionPane.showMessageDialog(this, "Form Submitted Successfully!");

            setVisible(false);
            new SignupTwo(first);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        new SignupOne();
    }
}