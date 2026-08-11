import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;

public class SignupThree extends JFrame implements ActionListener{
    
    JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12;
    JRadioButton r1,r2,r3,r4;
    JButton b1,b2;
    JCheckBox c1,c2,c3,c4,c5,c6,c7;
    String formno;

    SignupThree(String formno){
        this.formno = formno;

        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 3");
        setLayout(null);

        l1 = new JLabel("Page 3: Account Details");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));

        l2 = new JLabel("Account Type:");
        l2.setFont(new Font("Raleway", Font.BOLD, 18));

        l3 = new JLabel("Card Number:");
        l3.setFont(new Font("Raleway", Font.BOLD, 18));

        l4 = new JLabel("XXXX-XXXX-XXXX-4184");
        l4.setFont(new Font("Raleway", Font.BOLD, 18));

        l7 = new JLabel("PIN:");
        l7.setFont(new Font("Raleway", Font.BOLD, 18));

        l8 = new JLabel("XXXX");
        l8.setFont(new Font("Raleway", Font.BOLD, 18));

        l10 = new JLabel("Services Required:");
        l10.setFont(new Font("Raleway", Font.BOLD, 18));

        l11 = new JLabel("Form No:");
        l11.setFont(new Font("Raleway", Font.BOLD, 14));

        l12 = new JLabel(formno);
        l12.setFont(new Font("Raleway", Font.BOLD, 14));

        // Radio Buttons
        r1 = new JRadioButton("Saving Account");
        r2 = new JRadioButton("Fixed Deposit Account");
        r3 = new JRadioButton("Current Account");
        r4 = new JRadioButton("Recurring Deposit Account");

        ButtonGroup group = new ButtonGroup();
        group.add(r1); group.add(r2); group.add(r3); group.add(r4);

        r1.setBackground(Color.WHITE);
        r2.setBackground(Color.WHITE);
        r3.setBackground(Color.WHITE);
        r4.setBackground(Color.WHITE);

        // Checkboxes
        c1 = new JCheckBox("ATM Card");
        c2 = new JCheckBox("Internet Banking");
        c3 = new JCheckBox("Mobile Banking");
        c4 = new JCheckBox("EMAIL Alerts");
        c5 = new JCheckBox("Cheque Book");
        c6 = new JCheckBox("E-Statement");
        c7 = new JCheckBox("I declare that the above details are correct", true);

        JCheckBox[] checks = {c1,c2,c3,c4,c5,c6,c7};
        for(JCheckBox c : checks){
            c.setBackground(Color.WHITE);
        }

        // Buttons
        b1 = new JButton("Submit");
        b2 = new JButton("Cancel");

        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);

        b1.addActionListener(this);
        b2.addActionListener(this);

        // ===== Layout =====

        l11.setBounds(700,10,70,30); add(l11);
        l12.setBounds(770,10,80,30); add(l12);

        l1.setBounds(280,40,400,40); add(l1);
        l2.setBounds(100,120,200,30); add(l2);

        r1.setBounds(100,160,200,30); add(r1);
        r2.setBounds(350,160,250,30); add(r2);
        r3.setBounds(100,200,200,30); add(r3);
        r4.setBounds(350,200,250,30); add(r4);

        l3.setBounds(100,260,200,30); add(l3);
        l4.setBounds(350,260,250,30); add(l4);

        l7.setBounds(100,300,200,30); add(l7);
        l8.setBounds(350,300,200,30); add(l8);

        l10.setBounds(100,350,200,30); add(l10);

        c1.setBounds(100,390,200,30); add(c1);
        c2.setBounds(350,390,200,30); add(c2);
        c3.setBounds(100,430,200,30); add(c3);
        c4.setBounds(350,430,200,30); add(c4);
        c5.setBounds(100,470,200,30); add(c5);
        c6.setBounds(350,470,200,30); add(c6);

        c7.setBounds(100,520,600,30); add(c7);

        b1.setBounds(250,600,100,30); add(b1);
        b2.setBounds(420,600,100,30); add(b2);

        getContentPane().setBackground(Color.WHITE);

        setSize(850,750);
        setLocation(500,120);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){

        if(ae.getSource() == b2){
            System.exit(0);
        }

        String atype = null;

        if(r1.isSelected()) atype = "Saving Account";
        else if(r2.isSelected()) atype = "Fixed Deposit Account";
        else if(r3.isSelected()) atype = "Current Account";
        else if(r4.isSelected()) atype = "Recurring Deposit Account";

        if(atype == null){
            JOptionPane.showMessageDialog(this, "Please select Account Type");
            return;
        }

        Random ran = new Random();
        long card = Math.abs((ran.nextLong() % 90000000L) + 5040936000000000L);
        String cardno = "" + card;

        int pinNum = ran.nextInt(9000) + 1000;
        String pin = "" + pinNum;

        String facility = "";
        if(c1.isSelected()) facility += " ATM Card";
        if(c2.isSelected()) facility += " Internet Banking";
        if(c3.isSelected()) facility += " Mobile Banking";
        if(c4.isSelected()) facility += " Email Alerts";
        if(c5.isSelected()) facility += " Cheque Book";
        if(c6.isSelected()) facility += " E-Statement";

        try{
            Conn c = new Conn();

            String q1 = "insert into signup3 values('"+formno+"','"+atype+"','"+cardno+"','"+pin+"','"+facility+"')";
            String q2 = "insert into login values('"+formno+"','"+cardno+"','"+pin+"')";

            c.s.executeUpdate(q1);
            c.s.executeUpdate(q2);

            JOptionPane.showMessageDialog(this,
                    "Account Created Successfully\n Card Number: " + cardno + "\n PIN: " + pin);

            // If Deposit class exists keep this
            // new Deposit(pin).setVisible(true);

            setVisible(false);

        }catch(Exception ex){
            ex.printStackTrace();
        }
    }

    public static void main(String[] args){
        new SignupThree("1234");
    }
}