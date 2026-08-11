import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import java.awt.print.*;

public class MiniStatement extends JFrame implements ActionListener{
 
    JButton b1, b2;
    JLabel l1, l3;

    MiniStatement(String pin){

        super("Mini Statement");
        getContentPane().setBackground(Color.WHITE);
        setSize(400,600);
        setLocation(20,20);
        setLayout(null);
        
        l1 = new JLabel();
        l1.setFont(new Font("Courier New", Font.PLAIN, 12));

        JScrollPane scroll = new JScrollPane(l1);
        scroll.setBounds(20,140,350,220);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        add(scroll);
        
        JLabel l2 = new JLabel("Indian Bank");
        l2.setBounds(150,20,200,20);
        add(l2);
        
        l3 = new JLabel();
        l3.setBounds(20,80,350,20);
        add(l3);
        
        JLabel l4 = new JLabel();
        l4.setBounds(20,380,300,20);
        add(l4);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from login where pin = '"+pin+"'");

            while(rs.next()){
                String card = rs.getString("cardnumber");
                l3.setText("Card Number: " + card.substring(0,4) + "XXXXXXXX" + card.substring(12));
            }

        }catch(Exception e){
            e.printStackTrace();
        }
        	 
        try{
            int balance = 0;

            Conn c1  = new Conn();
            ResultSet rs = c1.s.executeQuery("SELECT * FROM bank where pin = '"+pin+"'");
            
            String text = "<html>";
            
            while(rs.next()){

                text += rs.getString("date")+" &nbsp;&nbsp;&nbsp;&nbsp; "
                + rs.getString("type")+" &nbsp;&nbsp;&nbsp;&nbsp; "
                + rs.getString("amount")+"<br><br>";

                if(rs.getString("type").equals("Deposit")){
                    balance += Integer.parseInt(rs.getString("amount"));
                }else{
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }
            
            text += "</html>";

            l1.setText(text);

            l4.setText("Your current account balance is Rs "+balance);
            
        }catch(Exception e){
            e.printStackTrace();
        }
        
        b1 = new JButton("Exit");
        b1.setBounds(20,500,100,25);
        add(b1);

        b2 = new JButton("Print");
        b2.setBounds(150,500,100,25);
        add(b2);
        
        b1.addActionListener(this);
        b2.addActionListener(this);
        
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){

        if(ae.getSource() == b1){
            this.setVisible(false);
        }

        if(ae.getSource() == b2){

            try{

                PrinterJob job = PrinterJob.getPrinterJob();
                job.setJobName("Mini Statement");

                job.setPrintable(new Printable(){

                    public int print(Graphics graphics, PageFormat pageFormat, int pageIndex){

                        if(pageIndex > 0){
                            return Printable.NO_SUCH_PAGE;
                        }

                        Graphics2D g2 = (Graphics2D) graphics;

                        g2.translate(pageFormat.getImageableX(),
                                     pageFormat.getImageableY());

                        l1.setSize(350, l1.getPreferredSize().height);

                        MiniStatement.this.printAll(g2);

                        return Printable.PAGE_EXISTS;
                    }
                });

                if(job.printDialog()){
                    job.print();
                }

            }catch(Exception e){
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args){
        new MiniStatement("").setVisible(true);
    }
}