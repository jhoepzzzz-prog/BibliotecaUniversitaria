package biblioteca.ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;
import javax.swing.plaf.basic.BasicButtonUI;

final class Estilos {

    static final Color AZUL = new Color(30, 64, 115);
    static final Color FONDO = new Color(246, 248, 252);
    static final Color CLARO = new Color(232, 240, 252);
    static final Color TEXTO = new Color(30, 41, 59);

    static JLabel titulo(String s) {
        JLabel l = new JLabel(s);
        l.setFont(new Font("SansSerif", Font.BOLD, 24));
        l.setForeground(AZUL);
        return l;
    }

    static JButton boton(String s) {
        JButton b = new JButton(s);

        b.setUI(new BasicButtonUI());
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBackground(AZUL);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));

        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                b.setBackground(new Color(45, 95, 160));
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                b.setBackground(AZUL);
            }
        });

        return b;
    }

    static void tabla(JTable t) {

        t.setRowHeight(34);
        t.setFont(new Font("SansSerif", Font.PLAIN, 13));
        t.setForeground(TEXTO);
        t.setBackground(Color.WHITE);
        t.setSelectionBackground(CLARO);
        t.setSelectionForeground(AZUL);
        t.setFillsViewportHeight(true);
        t.setShowVerticalLines(false);
        t.setGridColor(new Color(220, 225, 235));

        JTableHeader h = t.getTableHeader();

        h.setPreferredSize(new Dimension(0, 38));
        h.setReorderingAllowed(false);

        h.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value,
                    boolean selected, boolean focus,
                    int row, int column) {

                super.getTableCellRendererComponent(
                    table, value, selected, focus, row, column);

                setBackground(AZUL);
                setForeground(Color.WHITE);
                setOpaque(true);
                setFont(new Font("SansSerif", Font.BOLD, 13));
                setHorizontalAlignment(SwingConstants.CENTER);
                setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

                return this;
            }
        });
    }

    private Estilos() {}
}
