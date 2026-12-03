package com.iamsrahimi.pamirkababkitchen.ui;

import javax.swing.Icon;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/** Small scalable line icons used by navigation and product category buttons. */
public final class AppIcon implements Icon {
    public enum Type {
        BRAND, PLATE, DRINK, SIDE, RECEIPT, MENU, EXIT, CART,
        CHICKEN, BEEF, LAMB, CHAPLI, CHECKOUT, CANCEL, RICE, STATUS
    }

    private final Type type;
    private final Color color;
    private final int size;

    public AppIcon(Type type, Color color, int size) {
        this.type = type;
        this.color = color;
        this.size = size;
    }

    @Override public int getIconWidth() { return size; }
    @Override public int getIconHeight() { return size; }

    @Override
    public void paintIcon(Component component, Graphics graphics, int x, int y) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.translate(x, y);
        g.scale(size / 24.0, size / 24.0);
        g.setColor(color);
        g.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        switch (type) {
            case BRAND -> drawBrand(g);
            case PLATE -> drawPlate(g);
            case DRINK -> drawDrink(g);
            case SIDE -> drawSide(g);
            case RECEIPT -> drawReceipt(g);
            case MENU -> drawMenu(g);
            case EXIT -> drawExit(g);
            case CART -> drawCart(g);
            case CHICKEN -> drawChicken(g);
            case BEEF -> drawBeef(g);
            case LAMB -> drawLamb(g);
            case CHAPLI -> drawChapli(g);
            case CHECKOUT -> drawCheckout(g);
            case CANCEL -> drawCancel(g);
            case RICE -> drawRice(g);
            case STATUS -> drawStatus(g);
        }
        g.dispose();
    }

    private void drawBrand(Graphics2D g) {
        g.drawLine(4, 10, 12, 4);
        g.drawLine(12, 4, 20, 10);
        g.drawRect(6, 10, 12, 10);
        g.drawRect(10, 13, 4, 7);
        g.drawLine(3, 21, 21, 21);
    }

    private void drawPlate(Graphics2D g) {
        g.drawLine(3, 20, 21, 20);
        g.drawArc(4, 7, 16, 13, 0, -180);
        g.drawLine(11, 6, 13, 6);
        g.drawLine(12, 4, 12, 6);
    }

    private void drawDrink(Graphics2D g) {
        g.drawLine(6, 4, 18, 4);
        g.drawLine(7, 4, 9, 20);
        g.drawLine(17, 4, 15, 20);
        g.drawLine(9, 20, 15, 20);
        g.drawLine(8, 13, 16, 13);
        g.drawLine(12, 1, 12, 3);
    }

    private void drawSide(Graphics2D g) {
        g.drawLine(3, 11, 21, 11);
        g.drawArc(4, 7, 16, 13, 0, 180);
        g.drawOval(7, 7, 2, 2);
        g.drawOval(11, 5, 2, 2);
        g.drawOval(15, 7, 2, 2);
    }

    private void drawReceipt(Graphics2D g) {
        g.drawLine(6, 3, 18, 3);
        g.drawLine(6, 3, 6, 21);
        g.drawLine(18, 3, 18, 21);
        g.drawLine(6, 21, 9, 19);
        g.drawLine(9, 19, 12, 21);
        g.drawLine(12, 21, 15, 19);
        g.drawLine(15, 19, 18, 21);
        g.drawLine(9, 8, 15, 8);
        g.drawLine(9, 12, 15, 12);
    }

    private void drawMenu(Graphics2D g) {
        for (int row = 0; row < 2; row++) {
            for (int column = 0; column < 2; column++) {
                g.drawRoundRect(4 + column * 9, 4 + row * 9, 6, 6, 1, 1);
            }
        }
    }

    private void drawExit(Graphics2D g) {
        g.drawRoundRect(3, 4, 11, 16, 2, 2);
        g.drawLine(10, 12, 21, 12);
        g.drawLine(17, 8, 21, 12);
        g.drawLine(17, 16, 21, 12);
    }

    private void drawCart(Graphics2D g) {
        g.drawLine(2, 4, 5, 4);
        g.drawLine(5, 4, 8, 16);
        g.drawLine(8, 16, 19, 16);
        g.drawLine(7, 8, 21, 8);
        g.drawLine(21, 8, 19, 14);
        g.drawLine(8, 11, 20, 11);
        g.drawOval(8, 19, 3, 3);
        g.drawOval(17, 19, 3, 3);
    }

    private void drawChicken(Graphics2D g) {
        g.drawOval(5, 8, 13, 9);
        g.drawOval(15, 5, 5, 5);
        g.drawLine(19, 6, 22, 7);
        g.drawLine(6, 12, 3, 10);
        g.drawLine(8, 18, 7, 21);
        g.drawLine(15, 18, 16, 21);
        g.drawLine(11, 10, 11, 14);
        g.drawLine(9, 12, 13, 12);
    }

    private void drawBeef(Graphics2D g) {
        g.drawRect(4, 8, 16, 9);
        g.drawLine(4, 11, 2, 9);
        g.drawLine(20, 11, 22, 9);
        g.drawLine(7, 17, 6, 21);
        g.drawLine(17, 17, 18, 21);
        g.drawLine(8, 11, 8, 14);
        g.drawLine(8, 14, 11, 14);
        g.drawLine(11, 14, 11, 11);
    }

    private void drawLamb(Graphics2D g) {
        g.drawOval(4, 9, 15, 8);
        g.drawOval(16, 6, 5, 5);
        g.drawLine(17, 7, 15, 4);
        g.drawLine(20, 7, 22, 4);
        g.drawLine(6, 17, 5, 21);
        g.drawLine(16, 17, 17, 21);
        g.drawLine(4, 11, 2, 9);
    }

    private void drawChapli(Graphics2D g) {
        g.drawOval(3, 6, 18, 13);
        g.drawLine(7, 10, 10, 8);
        g.drawLine(13, 8, 16, 10);
        g.drawLine(7, 14, 10, 16);
        g.drawLine(13, 16, 17, 13);
    }

    private void drawCheckout(Graphics2D g) {
        g.drawRoundRect(2, 5, 20, 14, 2, 2);
        g.drawLine(3, 10, 21, 10);
        g.drawLine(6, 15, 11, 15);
    }

    private void drawCancel(Graphics2D g) {
        g.drawOval(3, 3, 18, 18);
        g.drawLine(8, 8, 16, 16);
        g.drawLine(16, 8, 8, 16);
    }

    private void drawRice(Graphics2D g) {
        g.drawArc(3, 9, 18, 11, 180, 180);
        g.drawLine(4, 14, 20, 14);
        g.drawOval(7, 7, 2, 2);
        g.drawOval(11, 5, 2, 2);
        g.drawOval(15, 7, 2, 2);
    }

    private void drawStatus(Graphics2D g) {
        g.drawPolygon(new int[]{3, 14, 21, 21, 10}, new int[]{5, 5, 12, 17, 17}, 5);
        g.drawOval(7, 8, 2, 2);
    }
}
