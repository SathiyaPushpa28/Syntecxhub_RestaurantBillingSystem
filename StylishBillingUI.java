import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;

public class StylishBillingUI {

    public static void main(String[] args) {
        new LoginPage();
    }
}

// 🔐 LOGIN PAGE
class LoginPage extends JFrame implements ActionListener {

    JTextField userField;
    JPasswordField passField;

    LoginPage() {
        setTitle("Login");
        setSize(350, 250);
        setLayout(null);
        getContentPane().setBackground(new Color(255, 228, 225));

        JLabel title = new JLabel("Login Page");
        title.setBounds(120, 20, 150, 30);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title);

        JLabel l1 = new JLabel("Username:");
        l1.setBounds(50, 70, 100, 25);
        add(l1);

        userField = new JTextField();
        userField.setBounds(150, 70, 120, 25);
        add(userField);

        JLabel l2 = new JLabel("Password:");
        l2.setBounds(50, 110, 100, 25);
        add(l2);

        passField = new JPasswordField();
        passField.setBounds(150, 110, 120, 25);
        add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(110, 160, 100, 30);
        loginBtn.setBackground(new Color(255, 99, 71));
        loginBtn.setForeground(Color.WHITE);
        add(loginBtn);

        loginBtn.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String user = userField.getText();
        String pass = new String(passField.getPassword());

        if (user.equals("admin") && pass.equals("1234")) {
            JOptionPane.showMessageDialog(this, "Login Successful!");
            new BillingUI();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Login!");
        }
    }
}

// 🍽️ BILLING UI
class BillingUI extends JFrame implements ActionListener {

    JComboBox<String> itemBox;
    JTextField qtyField;
    JTextArea billArea;
    JButton addBtn, billBtn, resetBtn;

    int total = 0;

    BillingUI() {
        setTitle("🍽️ Restaurant Billing System");
        setSize(500, 600);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 222, 179));

        JLabel title = new JLabel("Restaurant Billing System");
        title.setBounds(110, 20, 300, 30);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title);

        // Dropdown
        itemBox = new JComboBox<>(new String[]{
                "🍔 Burger - ₹100",
                "🍕 Pizza - ₹200",
                "🥪 Sandwich - ₹80"
        });
        itemBox.setBounds(130, 80, 220, 30);
        add(itemBox);

        // Quantity
        JLabel qtyLabel = new JLabel("Quantity:");
        qtyLabel.setBounds(80, 130, 100, 25);
        add(qtyLabel);

        qtyField = new JTextField();
        qtyField.setBounds(180, 130, 100, 25);
        add(qtyField);

        // Buttons
        addBtn = new JButton("Add Item");
        addBtn.setBounds(90, 180, 120, 35);
        add(addBtn);

        billBtn = new JButton("Generate Bill");
        billBtn.setBounds(220, 180, 140, 35);
        billBtn.setBackground(new Color(255, 99, 71));
        billBtn.setForeground(Color.WHITE);
        add(billBtn);

        resetBtn = new JButton("Reset");
        resetBtn.setBounds(180, 220, 100, 30);
        add(resetBtn);

        // Bill Area
        billArea = new JTextArea();
        billArea.setBounds(50, 270, 380, 250);
        billArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        billArea.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        add(billArea);

        // Image (put food.png in project folder)
        ImageIcon img = new ImageIcon("food.png");
        JLabel imgLabel = new JLabel(img);
        imgLabel.setBounds(380, 10, 80, 80);
        add(imgLabel);

        // Events
        addBtn.addActionListener(this);
        billBtn.addActionListener(this);

        resetBtn.addActionListener(e -> {
            qtyField.setText("");
            billArea.setText("");
            total = 0;
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {
            int qty = qtyField.getText().isEmpty() ? 0 : Integer.parseInt(qtyField.getText());

            String item = (String) itemBox.getSelectedItem();
            int price = 0;

            if (item.contains("Burger")) price = 100;
            else if (item.contains("Pizza")) price = 200;
            else if (item.contains("Sandwich")) price = 80;

            int cost = qty * price;

            if (e.getSource() == addBtn) {
                total += cost;
                billArea.append(item + " x " + qty + " = ₹" + cost + "\n");
            }

            if (e.getSource() == billBtn) {

                double gst = total * 0.05;
                double discount = (total > 500) ? total * 0.10 : 0;
                double finalAmount = total + gst - discount;

                billArea.append("\n----------------------\n");
                billArea.append("Date: " + LocalDateTime.now() + "\n");
                billArea.append("Total: ₹" + total + "\n");
                billArea.append("GST: ₹" + gst + "\n");
                billArea.append("Discount: ₹" + discount + "\n");
                billArea.append("Final: ₹" + finalAmount + "\n");
                billArea.append("----------------------\n");
                billArea.append("🙏 Thank You!\n");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Enter valid quantity!");
        }
    }
}