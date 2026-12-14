package models;

import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.AbstractButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.UIManager;

public class UITheme {
    public static void installLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            System.out.println("Could not set the look and feel: " + ex.getMessage());
        }
    }

    public static void polish(JFrame frame) {
        polishChildren(frame.getContentPane());
    }

    private static void polishChildren(Container parent) {
        for (Component c : parent.getComponents()) {
            if (c instanceof AbstractButton || c instanceof JComboBox) {
                c.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            } else if (c instanceof JLabel && "Forgot password?".equals(((JLabel) c).getText())) {
                c.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            } else if (c instanceof JTable) {
                ((JTable) c).getTableHeader().setReorderingAllowed(false);
            }
            if (c instanceof Container) {
                polishChildren((Container) c);
            }
        }
    }

    public static void showCurrentDate(JLabel label) {
        label.setText(new SimpleDateFormat("EEEE, dd MMMM yyyy").format(new Date()));
    }
}
