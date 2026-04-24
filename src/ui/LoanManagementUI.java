package ui;

import model.LoanApplication;
import state.LoanState;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.format.DateTimeFormatter;

public class LoanManagementUI extends JFrame implements LoanApplication.LoanObserver {

    private static final Color PRIMARY_DARK = new Color(0x6A, 0x1B, 0x9A);
    private static final Color PRIMARY_LIGHT = new Color(0xCE, 0x93, 0xD8);
    private static final Color BG = new Color(0xF3, 0xE5, 0xF5);
    private static final Color CARD = new Color(0xFA, 0xF0, 0xFC);
    private static final Color TEXT_1 = new Color(0x38, 0x00, 0x6B);
    private static final Color TEXT_2 = new Color(0x7B, 0x5E, 0x8A);
    private static final Color BORDER = new Color(0xD1, 0xC4, 0xE9);

    private static final Font F_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font F_SUB = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font F_SEC = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font F_LBL = new Font("Segoe UI", Font.BOLD, 12);
    private static final Font F_VAL = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font F_STATE = new Font("Segoe UI", Font.BOLD, 16);
    private static final Font F_LOG = new Font("Consolas", Font.PLAIN, 12);

    private JLabel stateLabel;
    private JPanel stateDot;
    private JTextArea logArea;
    private LoanFlowPanel flowPanel;

    private JButton btnSubmit, btnReview, btnApprove, btnReject;
    private JButton btnDisburse, btnComplete, btnCancel, btnNew;

    private JLabel vId, vName, vType, vAmount, vRate, vTerm, vMonthly, vDate;

    private LoanApplication currentLoan;
    private int counter = 1;

    public LoanManagementUI() {
        setupWindow();
        buildUI();
        createNewLoan();
        setVisible(true);
    }

    private void setupWindow() {
        setTitle("Sistema Bancario de Cr\u00e9ditos - Patr\u00f3n State");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 780);
        setMinimumSize(new Dimension(950, 680));
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG);

        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) { }
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(BG);
        root.add(buildHeader(), BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout(12, 12));
        body.setBackground(BG);
        body.setBorder(new EmptyBorder(12, 16, 12, 16));
        body.add(buildLeft(), BorderLayout.WEST);
        body.add(buildCenter(), BorderLayout.CENTER);

        root.add(body, BorderLayout.CENTER);
        root.add(buildLog(), BorderLayout.SOUTH);
        setContentPane(root);
    }

    private JPanel buildHeader() {
        JPanel h = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2.setPaint(new GradientPaint(0, 0, PRIMARY_DARK, getWidth(), 0, PRIMARY_LIGHT));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        h.setPreferredSize(new Dimension(0, 72));
        h.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel t1 = new JLabel("\ud83c\udfe6  Sistema Bancario de Gesti\u00f3n de Cr\u00e9ditos");
        t1.setFont(F_TITLE);
        t1.setForeground(Color.WHITE);

        JLabel t2 = new JLabel("Caso de Estudio: Patr\u00f3n de Dise\u00f1o State \u2014 Ciclo de Vida de una Solicitud de Cr\u00e9dito");
        t2.setFont(F_SUB);
        t2.setForeground(new Color(255, 255, 255, 200));

        JPanel tp = new JPanel(new GridLayout(2, 1, 0, 2));
        tp.setOpaque(false);
        tp.add(t1);
        tp.add(t2);
        h.add(tp, BorderLayout.CENTER);
        return h;
    }

    private JPanel buildLeft() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(CARD);
        p.setPreferredSize(new Dimension(300, 0));
        p.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER, 1, true),
                new EmptyBorder(16, 16, 16, 16)));

        JLabel sec = new JLabel("\ud83d\udcca  Informaci\u00f3n de la Solicitud");
        sec.setFont(F_SEC);
        sec.setForeground(PRIMARY_DARK);
        sec.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(sec);
        p.add(Box.createVerticalStrut(12));
        p.add(makeSep());
        p.add(Box.createVerticalStrut(10));

        vId = addRow(p, "N\u00ba Solicitud:");
        vName = addRow(p, "Solicitante:");
        vType = addRow(p, "Tipo de Cr\u00e9dito:");
        vAmount = addRow(p, "Monto Solicitado:");
        vRate = addRow(p, "Tasa de Inter\u00e9s:");
        vTerm = addRow(p, "Plazo:");
        vMonthly = addRow(p, "Cuota Mensual:");
        vDate = addRow(p, "Fecha Solicitud:");

        p.add(Box.createVerticalStrut(14));
        p.add(makeSep());
        p.add(Box.createVerticalStrut(10));

        JLabel stSec = new JLabel("Estado Actual");
        stSec.setFont(F_SEC);
        stSec.setForeground(PRIMARY_DARK);
        stSec.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(stSec);
        p.add(Box.createVerticalStrut(8));

        JPanel sp = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        sp.setOpaque(false);
        sp.setAlignmentX(Component.LEFT_ALIGNMENT);
        sp.setMaximumSize(new Dimension(280, 30));

        stateDot = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillOval(2, 2, 14, 14);
            }
        };
        stateDot.setOpaque(false);
        stateDot.setPreferredSize(new Dimension(18, 18));

        stateLabel = new JLabel("Borrador");
        stateLabel.setFont(F_STATE);

        sp.add(stateDot);
        sp.add(stateLabel);
        p.add(sp);
        p.add(Box.createVerticalGlue());
        return p;
    }

    private JLabel addRow(JPanel parent, String label) {
        JPanel row = new JPanel(new BorderLayout(4, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(280, 24));

        JLabel lbl = new JLabel(label);
        lbl.setFont(F_LBL);
        lbl.setForeground(TEXT_2);

        JLabel val = new JLabel("-");
        val.setFont(F_VAL);
        val.setForeground(TEXT_1);
        val.setHorizontalAlignment(SwingConstants.RIGHT);

        row.add(lbl, BorderLayout.WEST);
        row.add(val, BorderLayout.CENTER);
        parent.add(row);
        parent.add(Box.createVerticalStrut(5));
        return val;
    }

    private JPanel buildCenter() {
        JPanel p = new JPanel(new BorderLayout(0, 12));
        p.setOpaque(false);
        flowPanel = new LoanFlowPanel();
        p.add(flowPanel, BorderLayout.NORTH);
        p.add(buildActions(), BorderLayout.CENTER);
        return p;
    }

    private JPanel buildActions() {
        JPanel card = new JPanel(new BorderLayout(0, 10));
        card.setBackground(CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER, 1, true),
                new EmptyBorder(16, 16, 16, 16)));

        JLabel t = new JLabel("\u26a1  Acciones Disponibles");
        t.setFont(F_SEC);
        t.setForeground(PRIMARY_DARK);
        card.add(t, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(3, 3, 10, 10));
        grid.setOpaque(false);
        grid.setBorder(new EmptyBorder(8, 0, 0, 0));

        btnSubmit = styledBtn("Enviar Solicitud", new Color(0xBA, 0x68, 0xC8));
        btnReview = styledBtn("Iniciar Revisi\u00f3n", new Color(0xAB, 0x47, 0xBC));
        btnApprove = styledBtn("Aprobar Cr\u00e9dito", new Color(0x8E, 0x6A, 0xC8));
        btnReject = styledBtn("Rechazar Cr\u00e9dito", new Color(0xC2, 0x62, 0x7A));
        btnDisburse = styledBtn("Desembolsar Fondos", new Color(0x7E, 0x57, 0xC2));
        btnComplete = styledBtn("Registrar Liquidaci\u00f3n", new Color(0x9C, 0x7E, 0xD6));
        btnCancel = styledBtn("Cancelar Solicitud", new Color(0xB0, 0x5C, 0x84));
        btnNew = styledBtn("Nueva Solicitud", new Color(0x6A, 0x1B, 0x9A));

        btnSubmit.addActionListener(e -> currentLoan.submit());
        btnReview.addActionListener(e -> currentLoan.review());
        btnApprove.addActionListener(e -> currentLoan.approve());
        btnReject.addActionListener(e -> currentLoan.reject());
        btnDisburse.addActionListener(e -> currentLoan.disburse());
        btnComplete.addActionListener(e -> currentLoan.complete());
        btnCancel.addActionListener(e -> currentLoan.cancel());
        btnNew.addActionListener(e -> createNewLoan());

        grid.add(btnSubmit);
        grid.add(btnReview);
        grid.add(btnApprove);
        grid.add(btnReject);
        grid.add(btnDisburse);
        grid.add(btnComplete);
        grid.add(btnCancel);
        grid.add(btnNew);
        grid.add(new JLabel());

        card.add(grid, BorderLayout.CENTER);

        JLabel leg = new JLabel(
                "<html><i style='color:#7B5E8A;font-size:10px;'>"
                + "Los botones se activan seg\u00fan las transiciones v\u00e1lidas del estado actual."
                + "</i></html>");
        leg.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        leg.setForeground(TEXT_2);
        card.add(leg, BorderLayout.SOUTH);

        return card;
    }

    private JButton styledBtn(String text, Color base) {
        JButton b = new JButton(text) {
            private boolean hover = false;
            {
                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        if (isEnabled()) { hover = true; repaint(); }
                    }
                    @Override
                    public void mouseExited(MouseEvent e) {
                        hover = false; repaint();
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color bg = !isEnabled() ? new Color(0xE8, 0xDA, 0xEF) : hover ? base.darker() : base;
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);

                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                g2.setColor(isEnabled() ? Color.WHITE : new Color(0xA0, 0x8C, 0xAF));
                g2.drawString(getText(),
                        (getWidth() - fm.stringWidth(getText())) / 2,
                        (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
                g2.dispose();
            }
        };
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setPreferredSize(new Dimension(170, 38));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JPanel buildLog() {
        JPanel p = new JPanel(new BorderLayout(0, 4));
        p.setBackground(BG);
        p.setBorder(new EmptyBorder(0, 16, 12, 16));
        p.setPreferredSize(new Dimension(0, 175));

        JLabel t = new JLabel("  \ud83d\udcdd  Historial de Eventos y Transiciones");
        t.setFont(F_SEC);
        t.setForeground(PRIMARY_DARK);
        p.add(t, BorderLayout.NORTH);

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(F_LOG);
        logArea.setBackground(new Color(0x2D, 0x1B, 0x3D));
        logArea.setForeground(new Color(0xE1, 0xBE, 0xE7));
        logArea.setCaretColor(new Color(0xE1, 0xBE, 0xE7));
        logArea.setMargin(new Insets(10, 10, 10, 10));
        logArea.setLineWrap(true);
        logArea.setWrapStyleWord(true);

        JScrollPane sp = new JScrollPane(logArea);
        sp.setBorder(new LineBorder(new Color(0x4A, 0x2C, 0x5E), 1, true));
        p.add(sp, BorderLayout.CENTER);
        return p;
    }

    private JSeparator makeSep() {
        JSeparator s = new JSeparator(SwingConstants.HORIZONTAL);
        s.setForeground(BORDER);
        s.setAlignmentX(Component.LEFT_ALIGNMENT);
        s.setMaximumSize(new Dimension(280, 2));
        return s;
    }

    private void createNewLoan() {
        String[][] data = {
                {"Personal", "25000000", "18.5", "36"},
                {"Hipotecario", "180000000", "12.0", "180"},
                {"Vehicular", "55000000", "15.2", "60"},
                {"Empresarial", "350000000", "14.8", "48"},
                {"Libre Inversi\u00f3n", "15000000", "22.0", "24"},
        };

        int i = (counter - 1) % data.length;
        String id = String.format("CRD-%04d", counter);

        if (currentLoan != null) currentLoan.removeObserver(this);

        currentLoan = new LoanApplication(id, "Andr\u00e9s Felipe Rodr\u00edguez",
                data[i][0], Double.parseDouble(data[i][1]),
                Double.parseDouble(data[i][2]), Integer.parseInt(data[i][3]));
        currentLoan.addObserver(this);
        counter++;
        refreshUI();
    }

    @Override
    public void onLoanUpdated(LoanApplication loan) {
        SwingUtilities.invokeLater(this::refreshUI);
    }

    private void refreshUI() {
        if (currentLoan == null) return;
        LoanState st = currentLoan.getCurrentState();

        vId.setText(currentLoan.getApplicationId());
        vName.setText(currentLoan.getApplicantName());
        vType.setText(currentLoan.getLoanType());
        vAmount.setText(String.format("$%,.0f", currentLoan.getRequestedAmount()));
        vRate.setText(String.format("%.1f%% anual", currentLoan.getInterestRate()));
        vTerm.setText(currentLoan.getTermMonths() + " meses");
        vMonthly.setText(String.format("$%,.0f", currentLoan.getMonthlyPayment()));
        vDate.setText(currentLoan.getApplicationDate().format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));

        stateLabel.setText(st.getDisplayName());
        stateLabel.setForeground(st.getStateColor());
        stateDot.setBackground(st.getStateColor());
        stateDot.repaint();

        flowPanel.setCurrentState(st.getStateName());
        updateButtons(st.getStateName());

        StringBuilder sb = new StringBuilder();
        for (String e : currentLoan.getLogEntries()) sb.append(e).append("\n");
        logArea.setText(sb.toString());
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    private void updateButtons(String s) {
        btnSubmit.setEnabled(false);
        btnReview.setEnabled(false);
        btnApprove.setEnabled(false);
        btnReject.setEnabled(false);
        btnDisburse.setEnabled(false);
        btnComplete.setEnabled(false);
        btnCancel.setEnabled(false);

        switch (s) {
            case "DRAFT":
                btnSubmit.setEnabled(true);
                btnCancel.setEnabled(true);
                break;
            case "SUBMITTED":
                btnReview.setEnabled(true);
                btnCancel.setEnabled(true);
                break;
            case "UNDER_REVIEW":
                btnApprove.setEnabled(true);
                btnReject.setEnabled(true);
                break;
            case "APPROVED":
                btnDisburse.setEnabled(true);
                break;
            case "DISBURSED":
                btnComplete.setEnabled(true);
                break;
        }
    }
}
