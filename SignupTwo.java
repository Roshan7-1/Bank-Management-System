import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class SignupTwo extends JFrame implements ActionListener {

    JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l12,l13;
    JButton b;
    JRadioButton r1,r2,r3,r4;
    JTextField t1,t2;
    JComboBox<String> c1,c2,c3,c4,c5;
    String formno;

    SignupTwo(String formno){

        this.formno = formno;

        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
        setLayout(null);

        // ===== Labels =====
        l1 = new JLabel("Page 2: Additional Details");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));

        l2 = new JLabel("Religion:");
        l3 = new JLabel("Category:");
        l4 = new JLabel("Income:");
        l5 = new JLabel("Educational Qualification:");
        l6 = new JLabel("Occupation:");
        l7 = new JLabel("PAN Number:");
        l8 = new JLabel("Aadhar Number:");
        l9 = new JLabel("Senior Citizen:");
        l10 = new JLabel("Existing Account:");
        l12 = new JLabel("Form No:");
        l13 = new JLabel(formno);

        JLabel[] labels = {l2,l3,l4,l5,l6,l7,l8,l9,l10};
        for(JLabel label : labels){
            label.setFont(new Font("Raleway", Font.BOLD, 18));
        }

        // ===== ComboBoxes =====
        c1 = new JComboBox<>(new String[]{"Hindu","Muslim","Sikh","Christian","Other"});
        c2 = new JComboBox<>(new String[]{"General","OBC","SC","ST","Other"});
        c3 = new JComboBox<>(new String[]{"Null","<1,50,000","<2,50,000","<5,00,000","Upto 10,00,000","Above 10,00,000"});
        c4 = new JComboBox<>(new String[]{"Non-Graduate","Graduate","Post-Graduate","Doctorate","Others"});
        c5 = new JComboBox<>(new String[]{"Salaried","Self-Employed","Business","Student","Retired","Others"});

        // ===== TextFields =====
        t1 = new JTextField();
        t2 = new JTextField();

        // ===== Radio Buttons =====
        r1 = new JRadioButton("Yes");
        r2 = new JRadioButton("No");
        r3 = new JRadioButton("Yes");
        r4 = new JRadioButton("No");

        ButtonGroup g1 = new ButtonGroup();
        g1.add(r1); g1.add(r2);

        ButtonGroup g2 = new ButtonGroup();
        g2.add(r3); g2.add(r4);

        r1.setBackground(Color.WHITE);
        r2.setBackground(Color.WHITE);
        r3.setBackground(Color.WHITE);
        r4.setBackground(Color.WHITE);

        // ===== Button =====
        b = new JButton("Next");
        b.setBackground(Color.BLACK);
        b.setForeground(Color.WHITE);
        b.addActionListener(this);

        // ===== Layout =====
        l12.setBounds(700,10,60,30); add(l12);
        l13.setBounds(760,10,100,30); add(l13);

        l1.setBounds(280,30,600,40); add(l1);

        l2.setBounds(100,120,200,30); add(l2);
        c1.setBounds(350,120,320,30); add(c1);

        l3.setBounds(100,170,200,30); add(l3);
        c2.setBounds(350,170,320,30); add(c2);

        l4.setBounds(100,220,200,30); add(l4);
        c3.setBounds(350,220,320,30); add(c3);

        l5.setBounds(100,270,250,30); add(l5);
        c4.setBounds(350,270,320,30); add(c4);

        l6.setBounds(100,320,200,30); add(l6);
        c5.setBounds(350,320,320,30); add(c5);

        l7.setBounds(100,370,200,30); add(l7);
        t1.setBounds(350,370,320,30); add(t1);

        l8.setBounds(100,420,200,30); add(l8);
        t2.setBounds(350,420,320,30); add(t2);

        l9.setBounds(100,470,200,30); add(l9);
        r1.setBounds(350,470,100,30); add(r1);
        r2.setBounds(460,470,100,30); add(r2);

        l10.setBounds(100,520,200,30); add(l10);
        r3.setBounds(350,520,100,30); add(r3);
        r4.setBounds(460,520,100,30); add(r4);

        b.setBounds(570,600,100,30); add(b);

        getContentPane().setBackground(Color.WHITE);

        setSize(850,700);
        setLocation(500,120);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){

        String religion = (String)c1.getSelectedItem();
        String category = (String)c2.getSelectedItem();
        String income = (String)c3.getSelectedItem();
        String education = (String)c4.getSelectedItem();
        String occupation = (String)c5.getSelectedItem();

        String pan = t1.getText().trim();
        String aadhar = t2.getText().trim();

        String scitizen = null;
        if(r1.isSelected()) scitizen = "Yes";
        else if(r2.isSelected()) scitizen = "No";

        String eaccount = null;
        if(r3.isSelected()) eaccount = "Yes";
        else if(r4.isSelected()) eaccount = "No";

        // ===== Validation =====
        if(pan.isEmpty()){
            JOptionPane.showMessageDialog(this,"PAN Number is Required");
            return;
        }

        if(aadhar.isEmpty()){
            JOptionPane.showMessageDialog(this,"Aadhar Number is Required");
            return;
        }

        if(scitizen == null){
            JOptionPane.showMessageDialog(this,"Select Senior Citizen Option");
            return;
        }

        if(eaccount == null){
            JOptionPane.showMessageDialog(this,"Select Existing Account Option");
            return;
        }

        try{
            Conn c = new Conn();

            String query = "insert into signuptwo values('"+formno+"','"+religion+"','"+category+"','"+income+"','"+education+"','"+occupation+"','"+pan+"','"+aadhar+"','"+scitizen+"','"+eaccount+"')";

            c.s.executeUpdate(query);

            JOptionPane.showMessageDialog(this,"Page 2 Data Saved Successfully!");

            setVisible(false);
            new SignupThree(formno);

        }catch(Exception ex){
            ex.printStackTrace();
        }
    }

    public static void main(String[] args){
        new SignupTwo("1234");
    }
}