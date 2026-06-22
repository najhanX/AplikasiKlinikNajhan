package aplikasiklinik.view;

import aplikasiklinik.controller.LoginController;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginForm extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public LoginForm() {
        initComponents();
        new LoginController(this);
    }

    private void initComponents() {
        setTitle("Login Aplikasi Klinik");
        setSize(350, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblTitle = new JLabel("LOGIN APLIKASI KLINIK");
        lblTitle.setBounds(95, 20, 200, 25);
        add(lblTitle);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setBounds(40, 65, 100, 25);
        add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(140, 65, 150, 25);
        add(txtUsername);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(40, 100, 100, 25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(140, 100, 150, 25);
        add(txtPassword);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(140, 140, 100, 30);
        add(btnLogin);
    }

    public String getUsername() {
        return txtUsername.getText();
    }

    public String getPassword() {
        return new String(txtPassword.getPassword());
    }

    public JButton getBtnLogin() {
        return btnLogin;
    }
}