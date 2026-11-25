package org.example.ui;

import java.awt.*;

public class Fountain implements Drawable {

    private final int x;
    private final int y;

    private double time = 0;

    private static final int DROP_COUNT = 12;

    public Fountain(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Циклическое движение воды
    public void update() {
        time += 0.018;

        if (time >= 1) {
            time -= 1;
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        Graphics2D g = (Graphics2D) g2.create();

        drawBasin(g);
        drawCenter(g);
        drawWater(g);

        g.dispose();
    }

    private void drawBasin(Graphics2D g2) {
        // Нижняя часть чаши
        g2.setColor(new Color(140, 140, 150));
        g2.fillOval(x - 90, y - 10, 180, 50);

        // Верхняя часть чаши
        g2.setColor(new Color(200, 200, 210));
        g2.fillOval(x - 90, y - 25, 180, 50);

        // Вода внутри чаши
        g2.setColor(new Color(90, 180, 235));
        g2.fillOval(x - 80, y - 18, 160, 35);

        g2.setColor(Color.DARK_GRAY);
        g2.setStroke(new BasicStroke(2));
        g2.drawOval(x - 90, y - 25, 180, 50);
    }

    private void drawCenter(Graphics2D g2) {
        g2.setColor(new Color(180, 180, 190));
        g2.fillRect(x - 10, y - 65, 20, 65);

        g2.setColor(new Color(210, 210, 220));
        g2.fillOval(x - 17, y - 72, 34, 15);

        g2.setColor(Color.DARK_GRAY);
        g2.drawOval(x - 17, y - 72, 34, 15);
    }

    private void drawWater(Graphics2D g2) {
        g2.setColor(new Color(70, 165, 240));

        // Несколько струй воды в разных направлениях
        for (int stream = -2; stream <= 2; stream++) {

            for (int i = 0; i < DROP_COUNT; i++) {

                double t = (time + i / (double) DROP_COUNT) % 1;

                int dropX = x + (int) (stream * 18 * t);

                int dropY = y - 65 + (int) (
                        -90 * t + 155 * t * t
                );

                g2.fillOval(dropX - 2, dropY - 2, 5, 5);
            }
        }
    }
}