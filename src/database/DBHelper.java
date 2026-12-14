package database;

import java.awt.Component;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class DBHelper {
    private static CallableStatement prepare(Connection con, String procedure, Object... params) throws SQLException {
        StringBuilder sql = new StringBuilder("{CALL " + procedure + "(");
        for (int i = 0; i < params.length; i++) {
            sql.append(i == 0 ? "?" : ", ?");
        }
        sql.append(")}");
        CallableStatement cs = con.prepareCall(sql.toString());
        for (int i = 0; i < params.length; i++) {
            cs.setObject(i + 1, params[i]);
        }
        return cs;
    }

    public static void execute(String procedure, Object... params) throws SQLException {
        try (Connection con = DatabaseConnection.getConnection();
                CallableStatement cs = prepare(con, procedure, params)) {
            cs.execute();
        }
    }

    public static int insert(String procedure, Object... params) throws SQLException {
        Object id = getValue(procedure, params);
        return id == null ? -1 : ((Number) id).intValue();
    }

    public static Object getValue(String procedure, Object... params) throws SQLException {
        Object[] row = getRow(procedure, params);
        return row == null ? null : row[0];
    }

    public static Object[] getRow(String procedure, Object... params) throws SQLException {
        try (Connection con = DatabaseConnection.getConnection();
                CallableStatement cs = prepare(con, procedure, params);
                ResultSet rs = cs.executeQuery()) {
            if (!rs.next()) {
                return null;
            }
            int columns = rs.getMetaData().getColumnCount();
            Object[] row = new Object[columns];
            for (int i = 0; i < columns; i++) {
                row[i] = rs.getObject(i + 1);
            }
            return row;
        }
    }

    public static void loadTable(JTable table, String procedure, Object... params) throws SQLException {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        try (Connection con = DatabaseConnection.getConnection();
                CallableStatement cs = prepare(con, procedure, params);
                ResultSet rs = cs.executeQuery()) {
            int columns = Math.min(rs.getMetaData().getColumnCount(), model.getColumnCount());
            while (rs.next()) {
                Object[] row = new Object[model.getColumnCount()];
                for (int i = 0; i < columns; i++) {
                    row[i] = rs.getObject(i + 1);
                }
                model.addRow(row);
            }
        }
    }

    public static DefaultTableModel getTableModel(String procedure, Object... params) throws SQLException {
        DefaultTableModel model = new DefaultTableModel();
        try (Connection con = DatabaseConnection.getConnection();
                CallableStatement cs = prepare(con, procedure, params);
                ResultSet rs = cs.executeQuery()) {
            ResultSetMetaData meta = rs.getMetaData();
            for (int i = 1; i <= meta.getColumnCount(); i++) {
                model.addColumn(meta.getColumnLabel(i));
            }
            while (rs.next()) {
                Object[] row = new Object[meta.getColumnCount()];
                for (int i = 0; i < row.length; i++) {
                    row[i] = rs.getObject(i + 1);
                }
                model.addRow(row);
            }
        }
        return model;
    }

    public static void filterTable(JTable table, String keyword) {
        TableRowSorter<javax.swing.table.TableModel> sorter = new TableRowSorter<>(table.getModel());
        table.setRowSorter(sorter);
        if (keyword != null && !keyword.trim().isEmpty()) {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(keyword.trim())));
        }
    }

    public static Object selectedValue(JTable table, int column) {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) {
            return null;
        }
        int modelRow = table.convertRowIndexToModel(viewRow);
        return table.getModel().getValueAt(modelRow, column);
    }

    public static void loadCombo(JComboBox<String> combo, String placeholder, String procedure) throws SQLException {
        combo.removeAllItems();
        combo.addItem(placeholder);
        try (Connection con = DatabaseConnection.getConnection();
                CallableStatement cs = prepare(con, procedure);
                ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                combo.addItem(rs.getInt(1) + " - " + rs.getString(2));
            }
        }
    }

    public static Integer comboId(JComboBox<String> combo) {
        Object item = combo.getSelectedItem();
        if (item == null || combo.getSelectedIndex() <= 0 || !item.toString().contains(" - ")) {
            return null;
        }
        return Integer.valueOf(item.toString().split(" - ")[0].trim());
    }

    public static void selectComboId(JComboBox<String> combo, Object id) {
        combo.setSelectedIndex(0);
        if (id == null) {
            return;
        }
        for (int i = 1; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).startsWith(id + " - ")) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    public static String comboText(JComboBox<String> combo) {
        Object item = combo.getSelectedItem();
        if (item == null || item.toString().startsWith("Select")) {
            return null;
        }
        return item.toString();
    }

    public static void selectComboText(JComboBox<String> combo, Object text) {
        if (text != null) {
            combo.setSelectedItem(text.toString());
        }
    }

    public static java.sql.Date toDate(String text, String fieldName) {
        if (text == null || text.trim().isEmpty()) {
            return null;
        }
        try {
            return java.sql.Date.valueOf(text.trim());
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException(fieldName + " must be written as YYYY-MM-DD (for example 2026-12-11).");
        }
    }

    public static java.math.BigDecimal toNumber(String text, String fieldName) {
        if (text == null || text.trim().isEmpty()) {
            return null;
        }
        try {
            return new java.math.BigDecimal(text.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(fieldName + " must be a number.");
        }
    }

    public static String textOrNull(String text) {
        return text == null || text.trim().isEmpty() ? null : text.trim();
    }

    public static void showError(Component parent, Exception ex) {
        String message;
        if (ex instanceof SQLIntegrityConstraintViolationException) {
            String m = ex.getMessage();
            if (m.contains("Duplicate")) {
                message = "This record already exists (a unique value is duplicated).\n\n" + m;
            } else if (m.contains("foreign key")) {
                message = "This record is used by other records, or a selected item does not exist.\n\n" + m;
            } else {
                message = m;
            }
        } else if (ex instanceof SQLException) {
            message = "Database error:\n" + ex.getMessage();
        } else {
            message = ex.getMessage();
        }
        JOptionPane.showMessageDialog(parent, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void showMessage(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message);
    }

    public static boolean confirm(Component parent, String question) {
        return JOptionPane.showConfirmDialog(parent, question, "Confirm", JOptionPane.YES_NO_OPTION)
                == JOptionPane.YES_OPTION;
    }
}
