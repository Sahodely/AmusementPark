package org.example.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;

public class DrawPanel extends JPanel {

    private static final int SCENE_WIDTH = 800;
    private static final int SCENE_HEIGHT = 600;

    private final FerrisWheel ferrisWheel =
            new FerrisWheel(235, 260, 125);

    private final Carousel carousel =
            new Carousel(590, 420);

    private final Fountain fountain =
            new Fountain(400, 510);

    public DrawPanel() {
        setBackground(new Color(180, 220, 250));

        // Таймер для непрерывной анимации
        Timer timer = new Timer(40, e -> {
            ferrisWheel.update();
            carousel.update();
            fountain.update();
            repaint();
        });

        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g.create();

        double scale = Math.min(
                getWidth() / (double) SCENE_WIDTH,
                getHeight() / (double) SCENE_HEIGHT
        );

        g2.translate(
                (getWidth() - SCENE_WIDTH * scale) / 2,
                (getHeight() - SCENE_HEIGHT * scale) / 2
        );

        g2.scale(scale, scale);
        g2.clipRect(0, 0, SCENE_WIDTH, SCENE_HEIGHT);

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        drawSky(g2);
        drawGround(g2);
        drawPath(g2);
        drawSun(g2);
        drawTrees(g2);

        ferrisWheel.draw(g2);
        carousel.draw(g2);
        fountain.draw(g2);

        g2.dispose();
    }

    private void drawSky(Graphics2D g2) {
        GradientPaint sky = new GradientPaint(
                0, 0, new Color(150, 210, 250),
                0, 400, new Color(220, 240, 255)
        );

        g2.setPaint(sky);
        g2.fillRect(0, 0, SCENE_WIDTH, 430);
    }

    private void drawGround(Graphics2D g2) {
        g2.setColor(new Color(110, 180, 90));
        g2.fillRect(0, 400, SCENE_WIDTH, 200);
    }

    private void drawPath(Graphics2D g2) {
        Path2D path = new Path2D.Double();

        path.moveTo(300, 600);
        path.curveTo(320, 520, 360, 470, 400, 420);
        path.curveTo(440, 470, 480, 520, 520, 600);
        path.closePath();

        g2.setColor(new Color(220, 205, 175));
        g2.fill(path);
    }

    private void drawSun(Graphics2D g2) {
        g2.setColor(new Color(255, 220, 80));
        g2.fillOval(670, 60, 70, 70);
    }

    private void drawTrees(Graphics2D g2) {
        drawTree(g2, 70, 350);
        drawTree(g2, 160, 370);
        drawTree(g2, 650, 360);
        drawTree(g2, 730, 380);
    }

    private void drawTree(Graphics2D g2, int x, int y) {
        g2.setColor(new Color(115, 75, 45));
        g2.fillRect(x - 8, y, 16, 70);

        g2.setColor(new Color(60, 145, 70));

        g2.fillOval(x - 35, y - 45, 70, 70);
        g2.fillOval(x - 50, y - 20, 70, 65);
        g2.fillOval(x - 20, y - 20, 70, 65);
    }
}