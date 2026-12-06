package org.example.ui;

import java.awt.*;

public class Cloud implements Drawable {

    private double x;
    private final int y;
    private final double speed;

    public Cloud(double x, int y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }

    // Зацикленное движение облака
    public void update() {
        x += speed;

        if (x >= 800) {
            x = -110;
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        int cloudX = (int) x;

        g2.setColor(new Color(250, 250, 250));

        g2.fillOval(cloudX, y + 15, 50, 30);
        g2.fillOval(cloudX + 20, y, 50, 45);
        g2.fillOval(cloudX + 45, y + 5, 50, 40);
        g2.fillOval(cloudX + 65, y + 20, 45, 25);
    }
}