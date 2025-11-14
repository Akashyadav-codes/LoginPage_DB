import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginPageDB extends JFrame implements ActionListener {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton, resetButton;
    private JLabel messageLabel;

    // Database info
    private final String DB_URL = "jdbc:mysql://localhost:3306/login_db";
    private final String DB_USER = "root";  // default user in XAMPP
    private final String DB_PASS = "";      // leave empty if no password

    public LoginPageDB() {
        setTitle("Login Page (Database)");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));
        setLocationRelativeTo(null);

        JLabel userLabel = new JLabel("Username:");
        usernameField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        passwordField = new JPasswordField();

        loginButton = new JButton("Login");
        loginButton.addActionListener(this);

        resetButton = new JButton("Reset");
        resetButton.addActionListener(this);

        messageLabel = new JLabel("");
        messageLabel.setForeground(Color.RED);

        add(userLabel); add(usernameField);
        add(passLabel); add(passwordField);
        add(loginButton); add(resetButton);
        add(new JLabel("")); add(messageLabel);

        // ✅ Check database connection at startup
        if (testDatabaseConnection()) {
            JOptionPane.showMessageDialog(this, "✅ Database connected successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "⚠️ Database connection failed! Check XAMPP/MySQL settings.");
        }

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (checkLogin(username, password)) {
                messageLabel.setForeground(Color.GREEN);
                messageLabel.setText("✅ Login Successful!");
                JOptionPane.showMessageDialog(this, "Welcome " + username + "!");
            } else {
                messageLabel.setForeground(Color.RED);
                messageLabel.setText("❌ Invalid username or password!");
            }
        } else if (e.getSource() == resetButton) {
            usernameField.setText("");
            passwordField.setText("");
            messageLabel.setText("");
        }
    }

    // ✅ Function to test DB connection on startup
    private boolean testDatabaseConnection() {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
            return conn != null;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean checkLogin(String username, String password) {
        boolean result = false;
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
            String sql = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                result = true;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }
        return result;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginPageDB());
    }
}
