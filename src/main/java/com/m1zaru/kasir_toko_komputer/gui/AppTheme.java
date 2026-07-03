package com.m1zaru.kasir_toko_komputer.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import org.kordamp.ikonli.swing.FontIcon;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;

public class AppTheme {

    public static final Color BG_DARK        = new Color(0x0D, 0x1B, 0x2A);
    public static final Color BG_CARD        = new Color(0x16, 0x21, 0x3E);
    public static final Color BG_CARD2       = new Color(0x1A, 0x29, 0x4A);
    public static final Color ACCENT         = new Color(0x6C, 0x63, 0xFF);
    public static final Color ACCENT_HOVER   = new Color(0x86, 0x7F, 0xFF);
    public static final Color ACCENT2        = new Color(0x0F, 0x9B, 0x8A);
    public static final Color ACCENT2_HOVER  = new Color(0x17, 0xC3, 0xB2);
    public static final Color DANGER         = new Color(0xFF, 0x4D, 0x6D);
    public static final Color DANGER_HOVER   = new Color(0xFF, 0x70, 0x8A);
    public static final Color WARNING        = new Color(0xFF, 0xBE, 0x0B);
    public static final Color SUCCESS        = new Color(0x06, 0xD6, 0x7E);
    public static final Color TEXT_PRIMARY   = new Color(0xF0, 0xF4, 0xFF);
    public static final Color TEXT_MUTED     = new Color(0x8A, 0x97, 0xB5);
    public static final Color BORDER_COLOR   = new Color(0x2A, 0x3A, 0x5C);
    public static final Color TABLE_ROW_ODD  = new Color(0x12, 0x1E, 0x35);
    public static final Color TABLE_ROW_EVEN = new Color(0x16, 0x26, 0x42);
    public static final Color TABLE_SELECT   = new Color(0x6C, 0x63, 0xFF, 0x80);

    public static final Font FONT_TITLE   = new Font("SansSerif", Font.BOLD,  24);
    public static final Font FONT_HEADING = new Font("SansSerif", Font.BOLD,  16);
    public static final Font FONT_BODY    = new Font("SansSerif", Font.PLAIN, 13);
    public static final Font FONT_SMALL   = new Font("SansSerif", Font.PLAIN, 11);
    public static final Font FONT_LABEL   = new Font("SansSerif", Font.BOLD,  13);
    public static final Font FONT_MONO    = new Font("Monospaced", Font.PLAIN, 13);

    public static FontIcon icon(FontAwesomeSolid ikon, int size, Color color) {
        return FontIcon.of(ikon, size, color);
    }

    public static JLabel makeLabel(String text, Font font, Color color) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(font);
        lbl.setForeground(color);
        return lbl;
    }

    public static JTextField makeTextField(int columns) {
        JTextField tf = new JTextField(columns);
        tf.setFont(FONT_BODY);
        tf.setBackground(BG_CARD2);
        tf.setForeground(TEXT_PRIMARY);
        tf.setCaretColor(ACCENT);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        return tf;
    }

    public static JPasswordField makePasswordField(int columns) {
        JPasswordField pf = new JPasswordField(columns);
        pf.setFont(FONT_BODY);
        pf.setBackground(BG_CARD2);
        pf.setForeground(TEXT_PRIMARY);
        pf.setCaretColor(ACCENT);
        pf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        return pf;
    }

    public static JButton makePrimaryButton(String text) {
        return makeStyledButton(text, ACCENT, ACCENT_HOVER, TEXT_PRIMARY);
    }

    public static JButton makeSuccessButton(String text) {
        return makeStyledButton(text, ACCENT2, ACCENT2_HOVER, TEXT_PRIMARY);
    }

    public static JButton makeDangerButton(String text) {
        return makeStyledButton(text, DANGER, DANGER_HOVER, TEXT_PRIMARY);
    }

    public static JButton makeSecondaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_LABEL);
        btn.setForeground(TEXT_MUTED);
        btn.setBackground(BG_CARD2);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                btn.setBackground(BG_CARD);
                btn.setForeground(TEXT_PRIMARY);
            }
            @Override public void mouseExited(MouseEvent e) {
                btn.setBackground(BG_CARD2);
                btn.setForeground(TEXT_MUTED);
            }
        });
        return btn;
    }

    private static JButton makeStyledButton(String text, Color bg, Color bgHover, Color fg) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(FONT_LABEL);
        btn.setForeground(fg);
        btn.setBackground(bg);
        btn.setBorder(BorderFactory.createEmptyBorder(11, 24, 11, 24));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { btn.setBackground(bgHover); btn.repaint(); }
            @Override public void mouseExited(MouseEvent e)  { btn.setBackground(bg); btn.repaint(); }
        });
        return btn;
    }

    public static JPanel makeCardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BG_CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1),
                BorderFactory.createEmptyBorder(16, 20, 16, 20)
        ));
        return panel;
    }

    public static void styleTable(JTable table) {
        table.setBackground(BG_CARD);
        table.setForeground(TEXT_PRIMARY);
        table.setFont(FONT_BODY);
        table.setRowHeight(34);
        table.setGridColor(BORDER_COLOR);
        table.setSelectionBackground(ACCENT);
        table.setSelectionForeground(TEXT_PRIMARY);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.getTableHeader().setBackground(new Color(0x0A, 0x14, 0x22));
        table.getTableHeader().setForeground(ACCENT);
        table.getTableHeader().setFont(FONT_LABEL);
        table.getTableHeader().setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, ACCENT));
    }

    public static JScrollPane makeScrollPane(Component view) {
        JScrollPane sp = new JScrollPane(view);
        sp.setBackground(BG_CARD);
        sp.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1));
        sp.getViewport().setBackground(BG_CARD);
        sp.getVerticalScrollBar().setBackground(BG_CARD2);
        sp.getHorizontalScrollBar().setBackground(BG_CARD2);
        return sp;
    }

    public static JSeparator makeSeparator() {
        JSeparator sep = new JSeparator();
        sep.setForeground(BORDER_COLOR);
        sep.setBackground(BORDER_COLOR);
        return sep;
    }

    public static JPanel transparentPanel(LayoutManager layout) {
        JPanel p = new JPanel(layout);
        p.setOpaque(false);
        return p;
    }

    public static <T> JComboBox<T> makeComboBox() {
        JComboBox<T> cb = new JComboBox<>();
        cb.setFont(FONT_BODY);
        cb.setBackground(BG_CARD2);
        cb.setForeground(TEXT_PRIMARY);
        cb.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        return cb;
    }
}
