import java.awt.*;
import java.awt.event.*;
import java.awt.print.*;
import java.sql.*;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

public class MiniStatement extends JFrame implements ActionListener {

    private final JButton exitButton = new JButton("Exit");
    private final JButton printButton = new JButton("Print");
    private final JLabel nameValue = valueLabel("Not available");
    private final JLabel emailValue = valueLabel("Not available");
    private final JLabel accountTypeValue = valueLabel("Not available");
    private final JLabel cardValue = valueLabel("Not available");
    private final JLabel statementDateValue = valueLabel(
            new SimpleDateFormat("dd MMM yyyy, hh:mm a").format(new Date()));
    private final JLabel balanceValue = new JLabel("Rs 0");
    private final DefaultTableModel transactionModel = new DefaultTableModel(
            new Object[] { "Date / Time", "Transaction", "Amount" }, 0) {
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JPanel receiptPanel = new JPanel(new BorderLayout(0, 12));
    private final DecimalFormat amountFormat = new DecimalFormat("#,##0");

    MiniStatement(String pin) {
        super("Mini Statement");

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(620, 760);
        setLocation(300, 80);
        setContentPane(createContent());

        loadAccountDetails(pin);
        loadTransactions(pin);

        setVisible(true);
    }

    private JPanel createContent() {
        JPanel content = new JPanel(new BorderLayout(0, 14));
        content.setBackground(new Color(245, 247, 250));
        content.setBorder(new EmptyBorder(18, 18, 18, 18));

        receiptPanel.setBackground(Color.WHITE);
        receiptPanel.setBorder(new CompoundBorder(
                new LineBorder(new Color(206, 212, 218)), new EmptyBorder(18, 20, 18, 20)));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel bankName = new JLabel("INDIAN BANK");
        bankName.setFont(new Font("SansSerif", Font.BOLD, 24));
        bankName.setForeground(new Color(17, 66, 122));
        JLabel title = new JLabel("MINI STATEMENT", SwingConstants.RIGHT);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        title.setForeground(new Color(75, 85, 99));
        header.add(bankName, BorderLayout.WEST);
        header.add(title, BorderLayout.EAST);

        JPanel details = new JPanel(new GridLayout(0, 2, 16, 8));
        details.setOpaque(false);
        details.setBorder(new CompoundBorder(
                new MatteBorder(1, 0, 1, 0, new Color(225, 229, 235)),
                new EmptyBorder(12, 0, 12, 0)));
        addDetail(details, "Account holder", nameValue);
        addDetail(details, "Email", emailValue);
        addDetail(details, "Account type", accountTypeValue);
        addDetail(details, "Card number", cardValue);
        addDetail(details, "Statement date", statementDateValue);
        addDetail(details, "Currency", valueLabel("INR"));

        JPanel top = new JPanel(new BorderLayout(0, 12));
        top.setOpaque(false);
        top.add(header, BorderLayout.NORTH);
        top.add(details, BorderLayout.CENTER);
        receiptPanel.add(top, BorderLayout.NORTH);

        JTable transactions = new JTable(transactionModel);
        transactions.setFont(new Font("SansSerif", Font.PLAIN, 12));
        transactions.setRowHeight(26);
        transactions.setShowVerticalLines(false);
        transactions.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        transactions.getTableHeader().setBackground(new Color(17, 66, 122));
        transactions.getTableHeader().setForeground(Color.WHITE);
        transactions.getColumnModel().getColumn(2).setCellRenderer(new RightAlignedRenderer());
        JScrollPane transactionsScroll = new JScrollPane(transactions);
        transactionsScroll.setBorder(new TitledBorder("Recent transactions"));
        receiptPanel.add(transactionsScroll, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(new EmptyBorder(12, 0, 0, 0));
        JLabel balanceLabel = new JLabel("CURRENT BALANCE");
        balanceLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        balanceValue.setFont(new Font("SansSerif", Font.BOLD, 18));
        balanceValue.setForeground(new Color(20, 105, 65));
        footer.add(balanceLabel, BorderLayout.WEST);
        footer.add(balanceValue, BorderLayout.EAST);
        receiptPanel.add(footer, BorderLayout.SOUTH);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        exitButton.addActionListener(this);
        printButton.addActionListener(this);
        actions.add(exitButton);
        actions.add(printButton);

        content.add(receiptPanel, BorderLayout.CENTER);
        content.add(actions, BorderLayout.SOUTH);
        return content;
    }

    private void loadAccountDetails(String pin) {
        String query = "SELECT s.name, s.email, s3.accounttype, l.cardnumber "
                + "FROM login l "
                + "LEFT JOIN signup s ON l.formno = s.formno "
                + "LEFT JOIN signup3 s3 ON l.formno = s3.formno "
                + "WHERE l.pin = ?";

        try {
            Conn connection = new Conn();
            PreparedStatement statement = connection.c.prepareStatement(query);
            statement.setString(1, pin);
            ResultSet result = statement.executeQuery();
            if (result.next()) {
                nameValue.setText(displayValue(result.getString("name")));
                emailValue.setText(displayValue(result.getString("email")));
                accountTypeValue.setText(displayValue(result.getString("accounttype")));
                cardValue.setText(maskCardNumber(result.getString("cardnumber")));
            }
            result.close();
            statement.close();
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void loadTransactions(String pin) {
        int balance = 0;
        try {
            Conn connection = new Conn();
            PreparedStatement statement = connection.c.prepareStatement(
                    "SELECT * FROM bank WHERE pin = ?");
            statement.setString(1, pin);
            ResultSet result = statement.executeQuery();

            while (result.next()) {
                String type = result.getString("type");
                int amount = Integer.parseInt(result.getString("amount"));
                boolean isDeposit = "Deposit".equals(type);
                balance += isDeposit ? amount : -amount;
                transactionModel.addRow(new Object[] {
                        displayValue(result.getString("date")),
                        displayValue(type),
                        (isDeposit ? "+ Rs " : "- Rs ") + amountFormat.format(amount)
                });
            }
            result.close();
            statement.close();
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        balanceValue.setText("Rs " + amountFormat.format(balance));
    }

    private void addDetail(JPanel panel, String label, JLabel value) {
        JPanel item = new JPanel(new BorderLayout(0, 2));
        item.setOpaque(false);
        JLabel caption = new JLabel(label.toUpperCase());
        caption.setFont(new Font("SansSerif", Font.BOLD, 10));
        caption.setForeground(new Color(107, 114, 128));
        item.add(caption, BorderLayout.NORTH);
        item.add(value, BorderLayout.CENTER);
        panel.add(item);
    }

    private static JLabel valueLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.PLAIN, 12));
        label.setForeground(new Color(31, 41, 55));
        return label;
    }

    private static String displayValue(String value) {
        return value == null || value.trim().isEmpty() ? "Not available" : value;
    }

    private static String maskCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 8) {
            return "Not available";
        }
        return cardNumber.substring(0, 4) + "-XXXX-XXXX-"
                + cardNumber.substring(cardNumber.length() - 4);
    }

    public void actionPerformed(ActionEvent event) {
        if (event.getSource() == exitButton) {
            dispose();
        } else if (event.getSource() == printButton) {
            printReceipt();
        }
    }

    private void printReceipt() {
        try {
            PrinterJob job = PrinterJob.getPrinterJob();
            job.setJobName("Mini Statement");
            job.setPrintable(new Printable() {
                public int print(Graphics graphics, PageFormat pageFormat, int pageIndex) {
                    if (pageIndex > 0) {
                        return Printable.NO_SUCH_PAGE;
                    }
                    Graphics2D graphics2D = (Graphics2D) graphics.create();
                    graphics2D.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
                    double scale = Math.min(pageFormat.getImageableWidth() / receiptPanel.getWidth(),
                            pageFormat.getImageableHeight() / receiptPanel.getHeight());
                    graphics2D.scale(scale, scale);
                    receiptPanel.printAll(graphics2D);
                    graphics2D.dispose();
                    return Printable.PAGE_EXISTS;
                }
            });
            if (job.printDialog()) {
                job.print();
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private static class RightAlignedRenderer extends javax.swing.table.DefaultTableCellRenderer {
        RightAlignedRenderer() {
            setHorizontalAlignment(SwingConstants.RIGHT);
        }
    }

    public static void main(String[] args) {
        new MiniStatement("");
    }
}
