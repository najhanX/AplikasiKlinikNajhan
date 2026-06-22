package aplikasiklinik.controller;

import aplikasiklinik.dao.UserDAO;
import aplikasiklinik.view.LoginForm;
import aplikasiklinik.view.MenuUtama;
import javax.swing.JOptionPane;

public class LoginController {

    private LoginForm view;
    private UserDAO userDAO;

    public LoginController(LoginForm view) {
        this.view = view;
        this.userDAO = new UserDAO();

        this.view.getBtnLogin().addActionListener(e -> prosesLogin());
    }

    private void prosesLogin() {
        String username = view.getUsername();
        String password = view.getPassword();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Username dan password wajib diisi!");
            return;
        }

        boolean loginBerhasil = userDAO.cekLogin(username, password);

        if (loginBerhasil) {
            JOptionPane.showMessageDialog(view, "Login berhasil!");

            new MenuUtama().setVisible(true);
            view.dispose();

        } else {
            JOptionPane.showMessageDialog(view, "Username atau password salah!");
        }
    }
}