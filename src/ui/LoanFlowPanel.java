package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.RoundRectangle2D;
import java.util.LinkedHashMap;
import java.util.Map;

public class LoanFlowPanel extends JPanel {

    private String currentStateName = "DRAFT";

    private static final String[] MAIN_FLOW = {
            "DRAFT", "SUBMITTED", "UNDER_REVIEW", "APPROVED", "DISBURSED", "COMPLETED"
    };

    private static final Map<String, StateVisual> VISUALS = new LinkedHashMap<>();

    static {
        VISUALS.put("DRAFT", new StateVisual("Borrador", new Color(0xB3, 0x9D, 0xDB)));
        VISUALS.put("SUBMITTED", new StateVisual("Enviada", new Color(0xCE, 0x93, 0xD8)));
        VISUALS.put("UNDER_REVIEW", new StateVisual("En Revisi\u00f3n", new Color(0xAB, 0x47, 0xBC)));
        VISUALS.put("APPROVED", new StateVisual("Aprobada", new Color(0x8E, 0x6A, 0xC8)));
        VISUALS.put("DISBURSED", new StateVisual("Desembolsado", new Color(0x7E, 0x57, 0xC2)));
        VISUALS.put("COMPLETED", new StateVisual("Liquidado", new Color(0x6A, 0x1B, 0x9A)));
        VISUALS.put("REJECTED", new StateVisual("Rechazada", new Color(0xC2, 0x62, 0x7A)));
    }

    private static final int BOX_W = 115;
    private static final int BOX_H = 38;
    private static final int GAP_H = 22;
    private static final int GAP_V = 50;

    public LoanFlowPanel() {
        setPreferredSize(new Dimension(850, 195));
        setBackground(new Color(0xF3, 0xE5, 0xF5));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(0xD1, 0xC4, 0xE9)),
                        " Diagrama de Flujo de Estados del Cr\u00e9dito ",
                        javax.swing.border.TitledBorder.CENTER,
                        javax.swing.border.TitledBorder.TOP,
                        new Font("Segoe UI", Font.BOLD, 13),
                        new Color(0x6A, 0x1B, 0x9A)
                ),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
    }

    public void setCurrentState(String stateName) {
        this.currentStateName = stateName;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);

        Insets ins = getInsets();
        int available = getWidth() - ins.left - ins.right;
        int totalW = MAIN_FLOW.length * BOX_W + (MAIN_FLOW.length - 1) * GAP_H;
        int startX = ins.left + (available - totalW) / 2;
        int row0Y = ins.top + 25;
        int row1Y = row0Y + BOX_H + GAP_V;

        int[][] centers = new int[MAIN_FLOW.length][2];

        for (int i = 0; i < MAIN_FLOW.length; i++) {
            int x = startX + i * (BOX_W + GAP_H);
            centers[i][0] = x + BOX_W / 2;
            centers[i][1] = row0Y + BOX_H / 2;
            drawBox(g2, x, row0Y, MAIN_FLOW[i]);
        }

        g2.setStroke(new BasicStroke(2f));
        for (int i = 0; i < MAIN_FLOW.length - 1; i++) {
            int fromX = startX + i * (BOX_W + GAP_H) + BOX_W;
            int toX = startX + (i + 1) * (BOX_W + GAP_H);
            int y = row0Y + BOX_H / 2;
            drawArrow(g2, fromX + 2, y, toX - 2, y, new Color(0x9C, 0x7E, 0xB8));
        }

        int rejX = centers[2][0] - BOX_W / 2;
        drawBox(g2, rejX, row1Y, "REJECTED");

        g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND,
                10f, new float[]{6f, 4f}, 0f));
        Color rejColor = new Color(0xC2, 0x62, 0x7A, 140);

        drawArrow(g2, centers[0][0], row0Y + BOX_H + 2,
                centers[2][0], row1Y - 2, rejColor);
        drawArrow(g2, centers[1][0], row0Y + BOX_H + 2,
                centers[2][0], row1Y - 2, rejColor);
        drawArrow(g2, centers[2][0], row0Y + BOX_H + 2,
                centers[2][0], row1Y - 2, rejColor);

        g2.dispose();
    }

    private void drawBox(Graphics2D g2, int x, int y, String stateName) {
        StateVisual v = VISUALS.get(stateName);
        boolean current = stateName.equals(currentStateName);
        RoundRectangle2D rect = new RoundRectangle2D.Float(x, y, BOX_W, BOX_H, 14, 14);

        if (current) {
            g2.setColor(new Color(v.color.getRed(), v.color.getGreen(), v.color.getBlue(), 55));
            g2.fill(new RoundRectangle2D.Float(x - 4, y - 4, BOX_W + 8, BOX_H + 8, 18, 18));
            g2.setColor(new Color(v.color.getRed(), v.color.getGreen(), v.color.getBlue(), 25));
            g2.fill(new RoundRectangle2D.Float(x - 8, y - 8, BOX_W + 16, BOX_H + 16, 22, 22));
        }

        g2.setColor(current ? v.color : new Color(v.color.getRed(), v.color.getGreen(), v.color.getBlue(), 75));
        g2.fill(rect);

        g2.setStroke(new BasicStroke(current ? 2.5f : 1.2f));
        g2.setColor(current ? v.color.darker() : new Color(0xD1, 0xC4, 0xE9));
        g2.draw(rect);

        g2.setFont(new Font("Segoe UI", current ? Font.BOLD : Font.PLAIN, 11));
        g2.setColor(current ? Color.WHITE : new Color(0x4A, 0x2C, 0x5E));
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(v.label,
                x + (BOX_W - fm.stringWidth(v.label)) / 2,
                y + (BOX_H + fm.getAscent() - fm.getDescent()) / 2);
    }

    private void drawArrow(Graphics2D g2, int x1, int y1, int x2, int y2, Color c) {
        g2.setColor(c);
        g2.drawLine(x1, y1, x2, y2);
        double angle = Math.atan2(y2 - y1, x2 - x1);
        int sz = 7;
        AffineTransform old = g2.getTransform();
        g2.translate(x2, y2);
        g2.rotate(angle);
        g2.fillPolygon(new int[]{0, -sz, -sz}, new int[]{0, -sz / 2, sz / 2}, 3);
        g2.setTransform(old);
    }

    private static class StateVisual {
        final String label;
        final Color color;

        StateVisual(String label, Color color) {
            this.label = label;
            this.color = color;
        }
    }
}
