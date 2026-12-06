package org.example.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;

public class DrawPanel extends JPanel {

    private static final int SCENE_WIDTH = 800;
    private static final int SCENE_HEIGHT = 600;
    private double sunAngle = 0;

    private final FerrisWheel ferrisWheel =
            new FerrisWheel(235, 260, 125);

    private final Carousel carousel =
            new Carousel(590, 420);

    private final Fountain fountain =
            new Fountain(400, 510);

    private final Cloud[] clouds = {
            new Cloud(50, 50, 0.6),
            new Cloud(320, 100, 0.9),
            new Cloud(550, 35, 0.4)
    };

    public DrawPanel() {
        setBackground(new Color(180, 220, 250));

        // Таймер для непрерывной анимации объектов
        Timer timer = new Timer(40, e -> {
            ferrisWheel.update();
            carousel.update();
            fountain.update();

            for (Cloud cloud : clouds) {
                cloud.update();
            }

            // Вращение солнечных лучей
            sunAngle += 0.008;

            if (sunAngle >= 2 * Math.PI) {
                sunAngle -= 2 * Math.PI;
            }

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

// Облака на заднем плане
        for (Cloud cloud : clouds) {
            cloud.draw(g2);
        }

        drawTrees(g2);

        ferrisWheel.draw(g2);
        carousel.draw(g2);

        drawBenches(g2);
        drawLamps(g2);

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

        int x = 705;
        int y = 95;
        int radius = 35;

        g2.setColor(new Color(255, 195, 50));

        g2.setStroke(new BasicStroke(
                4,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
        ));

        // Плавное изменение длины лучей с небольшой задержкой
        for (int i = 0; i < 12; i++) {

            double angle = i * 2 * Math.PI / 12;

            // Небольшой сдвиг, чтобы лучи двигались не одинаково
            double length = 60 + 10 * Math.sin(sunAngle * 4 + angle * 0.35);

            int x1 = x + (int) (43 * Math.cos(angle));
            int y1 = y + (int) (43 * Math.sin(angle));

            int x2 = x + (int) (length * Math.cos(angle));
            int y2 = y + (int) (length * Math.sin(angle));

            g2.drawLine(x1, y1, x2, y2);
        }

        // Само солнце
        g2.setColor(new Color(255, 220, 80));
        g2.fillOval(
                x - radius,
                y - radius,
                radius * 2,
                radius * 2
        );
    }

    private void drawTrees(Graphics2D g2) {
        drawTree(g2, 55, 350);
        drawTree(g2, 145, 370);
        drawTree(g2, 405, 340);
        drawTree(g2, 650, 360);
        drawTree(g2, 745, 380);
    }

    private void drawTree(Graphics2D g2, int x, int y) {

        // Ствол дерева
        g2.setColor(new Color(130, 85, 45));
        g2.fillRoundRect(x - 9, y, 18, 70, 5, 5);

        // Основная крона
        g2.setColor(new Color(45, 130, 55));
        g2.fillOval(x - 45, y - 25, 65, 65);
        g2.fillOval(x - 20, y - 25, 65, 65);
        g2.fillOval(x - 35, y - 55, 70, 75);

        // Верхняя часть кроны
        g2.setColor(new Color(80, 165, 70));
        g2.fillOval(x - 35, y - 30, 50, 50);
        g2.fillOval(x - 10, y - 35, 45, 50);
        g2.fillOval(x - 25, y - 50, 50, 50);
    }

    private void drawBenches(Graphics2D g2) {
        drawBench(g2, 140, 510);
        drawBench(g2, 660, 510);
    }

    private void drawBench(Graphics2D g2, int x, int y) {

        // Ножки скамейки
        g2.setColor(new Color(70, 70, 70));
        g2.fillRect(x - 30, y, 7, 25);
        g2.fillRect(x + 23, y, 7, 25);

        // Спинка
        g2.setColor(new Color(145, 90, 50));
        g2.fillRoundRect(x - 40, y - 25, 80, 18, 5, 5);

        // Сиденье
        g2.setColor(new Color(175, 115, 65));
        g2.fillRoundRect(x - 45, y, 90, 10, 4, 4);

        // Крепления спинки
        g2.setColor(new Color(70, 70, 70));
        g2.setStroke(new BasicStroke(3));

        g2.drawLine(x - 30, y - 7, x - 30, y);
        g2.drawLine(x + 30, y - 7, x + 30, y);
    }

    private void drawLamps(Graphics2D g2) {
        drawLamp(g2, 280, 495);
        drawLamp(g2, 520, 495);
    }

    private void drawLamp(Graphics2D g2, int x, int y) {

        // Столб фонаря
        g2.setColor(new Color(65, 65, 70));
        g2.fillRect(x - 3, y - 70, 6, 70);

        // Основание
        g2.fillRoundRect(x - 10, y - 5, 20, 8, 4, 4);

        // Светильник
        g2.setColor(new Color(255, 230, 130));
        g2.fillOval(x - 12, y - 90, 24, 24);

        g2.setColor(new Color(65, 65, 70));
        g2.setStroke(new BasicStroke(2));
        g2.drawOval(x - 12, y - 90, 24, 24);

        // Крыша фонаря
        int[] lampX = {x - 15, x, x + 15};
        int[] lampY = {y - 88, y - 102, y - 88};

        g2.fillPolygon(lampX, lampY, 3);
    }
}