package com.smartev;

import com.formdev.flatlaf.FlatLightLaf;
import java.awt.*;
import java.awt.geom.Path2D;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/** Tema light FlatLaf dan komponen bersama. */
public final class Theme {
    private Theme() { }
    public static final Color PRIMARY = Color.decode("#8ACFF8");
    public static final Color PRIMARY_LIGHT = Color.decode("#EAF6FE");
    public static final Color PRIMARY_DARK = Color.decode("#235C7E");
    public static final Color BACKGROUND = Color.decode("#F5F8FB");
    public static final Color SURFACE = Color.WHITE;
    public static final Color SIDEBAR = SURFACE;
    public static final Color SURFACE_LIGHT = Color.decode("#F1F6FA");
    public static final Color TEXT = Color.decode("#203447");
    public static final Color TEXT_SECONDARY = Color.decode("#5C7082");
    public static final Color TEXT_MUTED = TEXT_SECONDARY;
    public static final Color BORDER = Color.decode("#E3EBF2");
    public static final Color SUCCESS = Color.decode("#168164");
    public static final Color WARNING = Color.decode("#956100");
    public static final Color DANGER = Color.decode("#BD4053");
    public static final Color INFO = PRIMARY_DARK;
    public static final String FONT_NAME = "Segoe UI";
    public static final Font FONT_REGULAR = new Font(FONT_NAME, Font.PLAIN, 13);
    public static final Font FONT_MEDIUM = FONT_REGULAR.deriveFont(14f);
    public static final Font FONT_BOLD = new Font(FONT_NAME, Font.BOLD, 13);
    public static final Font FONT_TITLE = FONT_BOLD.deriveFont(25f);
    public static final Font FONT_SUBTITLE = FONT_BOLD.deriveFont(16f);

    public static void install() {
        if (!FlatLightLaf.setup()) throw new IllegalStateException("Tema FlatLaf gagal dimuat.");
        UIManager.put("defaultFont", FONT_REGULAR);
        UIManager.put("Component.arc", 18);
        UIManager.put("Button.arc", 22);
        UIManager.put("TextComponent.arc", 18);
        UIManager.put("Component.focusColor", PRIMARY);
        UIManager.put("Component.borderColor", BORDER);
        UIManager.put("Button.background", SURFACE_LIGHT);
        UIManager.put("Button.foreground", TEXT);
        UIManager.put("Button.margin", new Insets(10, 18, 10, 18));
        UIManager.put("ComboBox.padding", new Insets(8, 12, 8, 12));
        UIManager.put("TextField.margin", new Insets(10, 12, 10, 12));
        UIManager.put("ScrollPane.smoothScrolling", true);
        UIManager.put("ScrollBar.width", 12);
        UIManager.put("ScrollBar.showButtons", false);
        UIManager.put("ScrollBar.thumbArc", 999);
        UIManager.put("ScrollBar.trackArc", 999);
        UIManager.put("ScrollBar.thumbInsets", new Insets(2, 3, 2, 3));
        UIManager.put("ScrollBar.trackInsets", new Insets(2, 4, 2, 4));
        UIManager.put("ScrollBar.track", BACKGROUND);
        UIManager.put("ScrollBar.thumb", Color.decode("#BDD3E2"));
        UIManager.put("ScrollBar.hoverThumbColor", PRIMARY);
        UIManager.put("ScrollBar.pressedThumbColor", PRIMARY_DARK);
        UIManager.put("TableHeader.separatorColor", BORDER);
        UIManager.put("TableHeader.bottomSeparatorColor", BORDER);
        UIManager.put("Table.showVerticalLines", false);
        UIManager.put("Table.showHorizontalLines", false);
        for (String key : new String[]{"Label.font", "Button.font", "TextField.font",
                "ComboBox.font", "Table.font", "TableHeader.font"}) UIManager.put(key, FONT_REGULAR);
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("Panel.background", SURFACE);
        UIManager.put("TextField.background", SURFACE);
        UIManager.put("TextField.foreground", TEXT);
        UIManager.put("ComboBox.background", SURFACE);
        UIManager.put("ComboBox.foreground", TEXT);
        UIManager.put("Table.selectionBackground", PRIMARY_LIGHT);
        UIManager.put("Table.selectionForeground", TEXT);
    }
    public static Border createPadding(int t, int l, int b, int r) {
        return BorderFactory.createEmptyBorder(t, l, b, r);
    }
    public static Border createLineBorder() { return BorderFactory.createLineBorder(BORDER); }
    public static JLabel label(String text, Font font, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(color);
        return label;
    }
    public static JPanel panel(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setOpaque(false);
        return panel;
    }
    public static JPanel card() {
        return new RoundedPanel();
    }

    /** Bean publik agar card rounded dapat ditampilkan oleh GUI Builder. */
    public static class RoundedPanel extends JPanel {
        public RoundedPanel() {
            super(new BorderLayout(0, 16));
            setOpaque(false);
            setBorder(createPadding(24, 24, 28, 24));
        }
        @Override protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(new Color(32, 52, 71, 7));
            g.fillRoundRect(1, 5, getWidth() - 2, getHeight() - 6, 44, 44);
            g.setColor(SURFACE);
            g.fillRoundRect(1, 1, getWidth() - 3, getHeight() - 7, 44, 44);
            g.setColor(new Color(227, 235, 242, 150));
            g.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 7, 44, 44);
            g.dispose();
        }
    }

    /** Ikon status dialog, tersedia juga di preview GUI Builder. */
    public static class StatusIcon extends JLabel {
        public StatusIcon() { super("!", SwingConstants.CENTER); }
        @Override protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color color = getForeground();
            g.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 22));
            g.fillOval(0, 0, getWidth() - 1, getHeight() - 1);
            g.dispose();
            super.paintComponent(graphics);
        }
    }
    public static JButton button(String title, boolean primary) {
        JButton button = new JButton(title);
        button.setFont(FONT_BOLD);
        button.setBackground(primary ? PRIMARY : SURFACE_LIGHT);
        button.setForeground(primary ? PRIMARY_DARK : TEXT);
        button.setMargin(new Insets(10, 18, 10, 18));
        button.putClientProperty("FlatLaf.style", java.util.Map.of(
                "borderColor", primary ? PRIMARY : BORDER,
                "hoverBackground", primary ? Color.decode("#B2E0FC") : PRIMARY_LIGHT,
                "pressedBackground", primary ? Color.decode("#70BEEB") : PRIMARY));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }
    public static JPanel page(String description) {
        JPanel page = panel(new BorderLayout(0, 20));
        page.setBorder(createPadding(22, 26, 26, 26));
        JPanel heading = panel(new BorderLayout(12, 0));
        heading.add(label(description, FONT_REGULAR, TEXT_SECONDARY), BorderLayout.CENTER);
        heading.add(label("DATA DEMO", FONT_BOLD.deriveFont(11f), PRIMARY_DARK), BorderLayout.EAST);
        page.add(heading, BorderLayout.NORTH);
        return page;
    }
    public static JPanel stats(String... values) {
        JPanel row = panel(new GridLayout(1, values.length / 3, 14, 0));
        for (int i = 0; i < values.length; i += 3) {
            JPanel card = card();
            card.setLayout(new BorderLayout(0, 9));
            card.add(label(values[i], FONT_REGULAR, TEXT_SECONDARY), BorderLayout.NORTH);
            card.add(label(values[i + 1], FONT_TITLE, TEXT), BorderLayout.CENTER);
            card.add(label(values[i + 2], FONT_REGULAR.deriveFont(11f), PRIMARY_DARK), BorderLayout.SOUTH);
            row.add(card);
        }
        return row;
    }
    public static JScrollPane scroll(Component content) {
        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(BACKGROUND);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);
        return scroll;
    }
    public static JTable table(String[] columns, Object[][] rows) {
        JTable table = new JTable(new DefaultTableModel(rows, columns) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
            @Override public Class<?> getColumnClass(int column) {
                for (int row = 0; row < getRowCount(); row++) {
                    Object value = getValueAt(row, column);
                    if (value != null) return value.getClass();
                }
                return Object.class;
            }
        });
        table.setRowHeight(46);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setForeground(TEXT);
        table.setBackground(SURFACE);
        table.setFillsViewportHeight(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true);
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setPreferredSize(new Dimension(0, 40));
        table.getTableHeader().setFont(FONT_BOLD.deriveFont(11f));
        table.getTableHeader().setBackground(SURFACE_LIGHT);
        table.getTableHeader().setForeground(TEXT_SECONDARY);
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean selected, boolean focus, int row, int col) {
                super.getTableCellRendererComponent(t, value, selected, focus, row, col);
                setHorizontalAlignment(value instanceof Number ? SwingConstants.RIGHT : SwingConstants.LEFT);
                if (!focus) setBorder(createPadding(0, 10, 0, 10));
                if (!selected) {
                    setBackground(row % 2 == 0 ? SURFACE : BACKGROUND);
                    setForeground(TEXT);
                    if ("Online".equals(value) || "Selesai".equals(value)) setForeground(SUCCESS);
                    if ("Maintenance".equals(value) || "Berlangsung".equals(value)) setForeground(WARNING);
                    if ("Offline".equals(value)) setForeground(DANGER);
                }
                return this;
            }
        };
        table.setDefaultRenderer(Object.class, renderer);
        table.setDefaultRenderer(Number.class, renderer);
        return table;
    }
    public static JPanel tableCard(String title, JTable table, Component actions) {
        JPanel card = card();
        JPanel heading = panel(new BorderLayout(10, 0));
        heading.add(label(title, FONT_SUBTITLE, TEXT), BorderLayout.WEST);
        if (actions != null) heading.add(actions, BorderLayout.EAST);
        card.add(heading, BorderLayout.NORTH);
        JScrollPane scroll = scroll(table);
        scroll.getViewport().setBackground(SURFACE);
        card.add(scroll, BorderLayout.CENTER);
        return card;
    }
    public static JTextField search(String name) {
        JTextField field = new JTextField(16);
        field.setToolTipText(name);
        field.getAccessibleContext().setAccessibleName(name);
        field.putClientProperty("JTextField.placeholderText", name);
        return field;
    }
    public static void filter(JTable table, JTextField search, JComboBox<String> status, int column) {
        @SuppressWarnings("unchecked")
        TableRowSorter<DefaultTableModel> sorter = (TableRowSorter<DefaultTableModel>) table.getRowSorter();
        Runnable update = () -> {
            RowFilter<DefaultTableModel, Integer> text = RowFilter.regexFilter("(?iu)" + Pattern.quote(search.getText().trim()));
            RowFilter<DefaultTableModel, Integer> state = RowFilter.regexFilter(
                    status.getSelectedIndex() == 0 ? ".*" : "^" + Pattern.quote((String) status.getSelectedItem()) + "$", column);
            sorter.setRowFilter(RowFilter.andFilter(java.util.List.of(text, state)));
        };
        search.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { update.run(); }
            public void removeUpdate(DocumentEvent e) { update.run(); }
            public void changedUpdate(DocumentEvent e) { update.run(); }
        });
        status.addActionListener(e -> update.run());
    }
    public static void detail(Component parent, JTable table) {
        int row = table.getSelectedRow();
        if (row < 0) { Dialog.warning(parent, "Pilih satu baris terlebih dahulu."); return; }
        StringBuilder text = new StringBuilder("Data contoh, belum terhubung ke database.<br><br>");
        for (int col = 0; col < table.getColumnCount(); col++)
            text.append(table.getColumnName(col)).append(": ").append(table.getValueAt(row, col)).append("<br>");
        Dialog.info(parent, text.toString());
    }
    public static String csv(JTable table) {
        StringBuilder csv = new StringBuilder("\uFEFF");
        for (int row = -1; row < table.getRowCount(); row++) {
            for (int col = 0; col < table.getColumnCount(); col++) {
                if (col > 0) csv.append(',');
                String value = String.valueOf(row == -1 ? table.getColumnName(col) : table.getValueAt(row, col));
                if (value.matches("^[=+@\\-\\t\\r].*")) value = "'" + value;
                csv.append('"').append(value.replace("\"", "\"\"")).append('"');
            }
            csv.append("\r\n");
        }
        return csv.toString();
    }
    public static void export(Component parent, JTable table) {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new java.io.File("smartev-demo-" + LocalDate.now() + ".csv"));
        if (chooser.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) return;
        java.io.File file = chooser.getSelectedFile();
        if (file.exists() && !Dialog.confirm(parent, "File sudah ada. Timpa file ini?")) return;
        try {
            Files.writeString(file.toPath(), csv(table), StandardCharsets.UTF_8);
            Dialog.success(parent, "Data demo berhasil diekspor ke CSV.");
        } catch (IOException ex) {
            Dialog.error(parent, "File tidak dapat disimpan. Periksa lokasi dan izin file.");
        }
    }
    public static String today() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy", java.util.Locale.forLanguageTag("id-ID")));
    }

    public static class Chart extends JPanel {
        private final boolean bars;
        private int[] values;
        public Chart() { this(false, 18, 24, 16, 32, 20, 28, 30); }
        public Chart(boolean bars, int... values) {
            this.bars = bars;
            this.values = values.clone();
            setOpaque(false);
            setPreferredSize(new Dimension(260, 210));
            getAccessibleContext().setAccessibleName("Grafik data demo: " + java.util.Arrays.toString(values));
        }
        public void setValues(int... values) {
            this.values = values.length == 0 ? new int[] {0} : values.clone();
            getAccessibleContext().setAccessibleName("Grafik data database: " + java.util.Arrays.toString(this.values));
            repaint();
        }
        @Override protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setFont(FONT_REGULAR.deriveFont(10f));
            int left = 38, top = 12, w = Math.max(1, getWidth() - 50), h = Math.max(1, getHeight() - 42);
            int max = java.util.Arrays.stream(values).max().orElse(1);
            max = Math.max(10, ((max + 49) / 50) * 50);
            for (int i = 0; i <= 4; i++) {
                int y = top + i * h / 4;
                g.setColor(BORDER); g.drawLine(left, y, left + w, y);
                g.setColor(TEXT_SECONDARY); g.drawString(String.valueOf(max - i * max / 4), 0, y + 4);
            }
            Path2D line = new Path2D.Double();
            for (int i = 0; i < values.length; i++) {
                int x = left + w * (2 * i + 1) / (2 * values.length);
                int y = top + h - values[i] * h / max;
                if (bars) {
                    g.setColor(PRIMARY); g.fillRoundRect(x - w / 25, y, Math.max(4, w / 13), top + h - y, 6, 6);
                } else if (i == 0) line.moveTo(x, y); else line.lineTo(x, y);
                g.setColor(TEXT_SECONDARY);
                g.drawString(new String[]{"Sen", "Sel", "Rab", "Kam", "Jum", "Sab", "Min"}[i % 7], x - 10, top + h + 22);
            }
            if (!bars && values.length > 0) {
                Path2D fill = (Path2D) line.clone();
                fill.lineTo(left + w * (2 * values.length - 1) / (2 * values.length), top + h);
                fill.lineTo(left + w / (2 * values.length), top + h); fill.closePath();
                g.setPaint(new GradientPaint(0, top, PRIMARY, 0, top + h, SURFACE)); g.fill(fill);
                g.setColor(PRIMARY_DARK); g.setStroke(new BasicStroke(2f)); g.draw(line);
                for (int i = 0; i < values.length; i++) {
                    int x = left + w * (2 * i + 1) / (2 * values.length);
                    int y = top + h - values[i] * h / max;
                    g.fillOval(x - 3, y - 3, 6, 6);
                }
            }
            g.dispose();
        }
    }
}
