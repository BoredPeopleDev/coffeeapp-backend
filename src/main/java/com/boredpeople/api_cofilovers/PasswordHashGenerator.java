
package com.boredpeople.api_cofilovers;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import javax.swing.JPasswordField;
import javax.swing.JOptionPane;
import java.util.Arrays;

public class PasswordHashGenerator {

    public static void main(String[] args) {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        JPasswordField passwordField = new JPasswordField();

        int option = JOptionPane.showConfirmDialog(
                null,
                passwordField,
                "Introduce la contraseña",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        char[] password = passwordField.getPassword();

        try {
            String hash = encoder.encode(new String(password));

            System.out.println("Hash BCrypt generado:");
            System.out.println(hash);

        } finally {
            Arrays.fill(password, '\0');
            passwordField.setText("");
        }
    }
}
