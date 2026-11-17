package org.example.ui;

import java.awt.*;

public class Carousel implements Drawable {

    private final int x;
    private final int y;

    private double angle = 0;

    private static final int HORSE_COUNT = 6;

    public Carousel(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Циклическое вращение карусели
    public void update() {
        angle += 0.025;

        if (angle >= 2 * Math.PI) {
            angle -= 2 * Math.PI;
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        Graphics2D g = (Graphics2D) g2.create();

        drawPlatform(g);
        drawHorses(g, false);
        drawCenter(g);
        drawHorses(g, true);
        drawRoof(g);

        g.dispose();
    }

    private void drawPlatform(Graphics2D g2) {
        g2.setColor(new Color(170, 80, 65));
        g2.fillOval(x - 110, y - 10, 220, 45);

        g2.setColor(new Color(240, 190, 100));
        g2.fillOval(x - 110, y - 20, 220, 45);

        g2.setColor(Color.DARK_GRAY);
        g2.setStroke(new BasicStroke(2));
        g2.drawOval(x - 110, y - 20, 220, 45);
    }

    private void drawCenter(Graphics2D g2) {
        g2.setColor(new Color(230, 190, 80));
        g2.fillRect(x - 9, y - 125, 18, 135);

        g2.setColor(Color.DARK_GRAY);
        g2.drawRect(x - 9, y - 125, 18, 135);
    }

    private void drawRoof(Graphics2D g2) {
        int[] roofX = {x - 120, x, x + 120};
        int[] roofY = {y - 115, y - 190, y - 115};

        g2.setColor(new Color(220, 70, 70));
        g2.fillPolygon(roofX, roofY, 3);

        g2.setColor(new Color(255, 220, 120));

        int[] stripeX = {x - 50, x, x + 50};
        int[] stripeY = {y - 115, y - 190, y - 115};

        g2.fillPolygon(stripeX, stripeY, 3);

        g2.setColor(new Color(180, 55, 55));
        g2.fillOval(x - 120, y - 125, 240, 25);

        g2.setColor(Color.DARK_GRAY);
        g2.setStroke(new BasicStroke(2));
        g2.drawPolygon(roofX, roofY, 3);

        g2.setColor(new Color(250, 210, 80));
        g2.fillOval(x - 7, y - 204, 14, 14);
    }

    private void drawHorses(Graphics2D g2, boolean front) {
        Color[] colors = {
                new Color(240, 220, 180),
                new Color(160, 100, 65),
                new Color(230, 230, 230)
        };

        // Движение лошадок по эллипсу
        for (int i = 0; i < HORSE_COUNT; i++) {
            double a = angle + i * 2 * Math.PI / HORSE_COUNT;

            boolean isFront = Math.sin(a) >= 0;

            if (isFront != front) {
                continue;
            }

            int horseX = x + (int) (85 * Math.cos(a));
            int horseY = y - 30 + (int) (18 * Math.sin(a));

            g2.setColor(new Color(220, 180, 70));
            g2.setStroke(new BasicStroke(3));
            g2.drawLine(horseX, y - 115, horseX, horseY);

            drawHorse(g2, horseX, horseY,
                    colors[i % colors.length]);
        }
    }

    private void drawHorse(Graphics2D g2, int hx, int hy,
                           Color color) {

        g2.setColor(color);

        // Туловище, шея и голова лошадки
        g2.fillOval(hx - 18, hy - 10, 36, 20);
        g2.fillRoundRect(hx + 8, hy - 24, 11, 24, 5, 5);
        g2.fillOval(hx + 10, hy - 27, 21, 12);

        g2.setColor(Color.DARK_GRAY);
        g2.setStroke(new BasicStroke(3));

        // Ноги и хвост
        g2.drawLine(hx - 11, hy + 6, hx - 14, hy + 20);
        g2.drawLine(hx + 11, hy + 6, hx + 15, hy + 20);
        g2.drawLine(hx - 17, hy, hx - 25, hy + 8);

        g2.fillOval(hx + 24, hy - 24, 3, 3);

        // Седло
        g2.setColor(new Color(200, 65, 65));
        g2.fillRoundRect(hx - 10, hy - 13, 20, 8, 4, 4);
    }
}