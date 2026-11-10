package org.example.ui;

import java.awt.*;

public class FerrisWheel implements Drawable {

    private final int x;
    private final int y;
    private final int radius;

    private double angle = 0;

    private static final int CABIN_COUNT = 8;

    public FerrisWheel(int x, int y, int radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    // Постоянное вращение колеса
    public void update() {
        angle += 0.012;

        if (angle >= 2 * Math.PI) {
            angle -= 2 * Math.PI;
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        drawSupports(g2);
        drawWheel(g2);
        drawCabins(g2);
        drawCenter(g2);
    }

    private void drawSupports(Graphics2D g2) {
        g2.setColor(new Color(90, 90, 100));
        g2.setStroke(new BasicStroke(8));

        g2.drawLine(x, y, x - 65, y + radius + 40);
        g2.drawLine(x, y, x + 65, y + radius + 40);

        g2.setStroke(new BasicStroke(5));
        g2.drawLine(
                x - 65, y + radius + 40,
                x + 65, y + radius + 40
        );
    }

    private void drawWheel(Graphics2D g2) {
        g2.setColor(new Color(210, 70, 70));
        g2.setStroke(new BasicStroke(5));

        g2.drawOval(
                x - radius,
                y - radius,
                radius * 2,
                radius * 2
        );

        int innerRadius = radius - 15;

        g2.setStroke(new BasicStroke(2));

        g2.drawOval(
                x - innerRadius,
                y - innerRadius,
                innerRadius * 2,
                innerRadius * 2
        );

        // Спицы вращаются вместе с колесом
        for (int i = 0; i < CABIN_COUNT; i++) {
            double a = angle + i * 2 * Math.PI / CABIN_COUNT;

            int endX = x + (int) (radius * Math.cos(a));
            int endY = y + (int) (radius * Math.sin(a));

            g2.drawLine(x, y, endX, endY);
        }
    }

    private void drawCabins(Graphics2D g2) {
        Color[] colors = {
                new Color(240, 100, 100),
                new Color(100, 170, 240),
                new Color(250, 210, 80),
                new Color(100, 200, 130)
        };

        // Движение кабинок по окружности
        for (int i = 0; i < CABIN_COUNT; i++) {
            double a = angle + i * 2 * Math.PI / CABIN_COUNT;

            int cabinX = x + (int) (radius * Math.cos(a));
            int cabinY = y + (int) (radius * Math.sin(a));

            g2.setColor(Color.DARK_GRAY);
            g2.setStroke(new BasicStroke(2));
            g2.drawLine(cabinX, cabinY, cabinX, cabinY + 10);

            g2.setColor(colors[i % colors.length]);
            g2.fillRoundRect(
                    cabinX - 18, cabinY + 10,
                    36, 28, 8, 8
            );

            g2.setColor(Color.DARK_GRAY);
            g2.drawRoundRect(
                    cabinX - 18, cabinY + 10,
                    36, 28, 8, 8
            );

            g2.setColor(new Color(220, 240, 255));
            g2.fillRect(cabinX - 12, cabinY + 15, 24, 10);
        }
    }

    private void drawCenter(Graphics2D g2) {
        g2.setColor(new Color(250, 200, 70));
        g2.fillOval(x - 12, y - 12, 24, 24);

        g2.setColor(Color.DARK_GRAY);
        g2.setStroke(new BasicStroke(2));
        g2.drawOval(x - 12, y - 12, 24, 24);
    }
}