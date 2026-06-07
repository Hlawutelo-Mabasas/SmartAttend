package util;

import javax.swing.*;
import java.awt.*;

public class UIStyle {

    public static final Color PRIMARY = new Color(0, 102, 204);
    public static final Color SUCCESS = new Color(0, 153, 76);
    public static final Color ERROR = new Color(204, 0, 0);

    public static void styleButton(JButton b, Color c) {
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
    }

    public static void styleField(JTextField f) {
        f.setBorder(BorderFactory.createLineBorder(Color.GRAY));
    }

    public static void error(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void success(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Success", JOptionPane.INFORMATION_MESSAGE);
    }
}