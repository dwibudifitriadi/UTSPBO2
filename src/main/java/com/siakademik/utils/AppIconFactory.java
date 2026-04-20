package com.siakademik.utils;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.geom.Path2D;

/**
 * Factory ikon sederhana berbasis gambar vektor Swing.
 * Tidak butuh file PNG/SVG eksternal.
 */
public final class AppIconFactory {
    private AppIconFactory() {
    }

    public static Icon dashboard() {
        return new DrawnIcon(24, 24, new Color(41, 128, 185), g -> {
            g.fillRoundRect(3, 3, 7, 7, 2, 2);
            g.fillRoundRect(14, 3, 7, 7, 2, 2);
            g.fillRoundRect(3, 14, 7, 7, 2, 2);
            g.fillRoundRect(14, 14, 7, 7, 2, 2);
        });
    }

    public static Icon mahasiswa() {
        return new DrawnIcon(24, 24, new Color(46, 204, 113), g -> {
            g.fillOval(6, 4, 6, 6);
            g.fillOval(12, 4, 6, 6);
            g.fillRoundRect(5, 11, 14, 8, 6, 6);
        });
    }

    public static Icon dosen() {
        return new DrawnIcon(24, 24, new Color(52, 152, 219), g -> {
            Path2D cap = new Path2D.Double();
            cap.moveTo(4, 8);
            cap.lineTo(12, 4);
            cap.lineTo(20, 8);
            cap.lineTo(12, 12);
            cap.closePath();
            g.fill(cap);
            g.fillRoundRect(9, 12, 6, 7, 3, 3);
            g.fillRoundRect(7, 17, 10, 3, 2, 2);
        });
    }

    public static Icon matakuliah() {
        return new DrawnIcon(24, 24, new Color(155, 89, 182), g -> {
            g.fillRoundRect(4, 4, 16, 16, 4, 4);
            g.setColor(Color.WHITE);
            g.fillRect(8, 7, 8, 2);
            g.fillRect(8, 11, 8, 2);
            g.fillRect(8, 15, 6, 2);
        });
    }

    public static Icon pengampu() {
        return new DrawnIcon(24, 24, new Color(22, 160, 133), g -> {
            g.fillOval(4, 5, 6, 6);
            g.fillRoundRect(3, 12, 8, 8, 4, 4);
            g.fillRoundRect(13, 5, 7, 5, 3, 3);
            g.fillRoundRect(13, 11, 7, 9, 3, 3);
            g.setColor(Color.WHITE);
            g.fillRect(15, 8, 3, 2);
        });
    }

    public static Icon prodi() {
        return new DrawnIcon(24, 24, new Color(243, 156, 18), g -> {
            Path2D roof = new Path2D.Double();
            roof.moveTo(4, 10);
            roof.lineTo(12, 4);
            roof.lineTo(20, 10);
            roof.closePath();
            g.fill(roof);
            g.fillRoundRect(6, 10, 12, 10, 2, 2);
            g.setColor(Color.WHITE);
            g.fillRect(10, 13, 4, 7);
        });
    }

    public static Icon user() {
        return new DrawnIcon(24, 24, new Color(127, 140, 141), g -> {
            g.fillOval(8, 4, 8, 8);
            g.fillRoundRect(6, 12, 12, 8, 6, 6);
        });
    }

    public static Icon krs() {
        return new DrawnIcon(24, 24, new Color(52, 73, 94), g -> {
            g.fillRoundRect(5, 3, 14, 18, 3, 3);
            g.setColor(Color.WHITE);
            g.fillRect(8, 7, 8, 2);
            g.fillRect(8, 11, 8, 2);
            g.fillRect(8, 15, 6, 2);
            g.setColor(new Color(52, 73, 94));
        });
    }

    public static Icon nilai() {
        return new DrawnIcon(24, 24, new Color(231, 76, 60), g -> {
            g.fillRect(6, 14, 3, 6);
            g.fillRect(11, 10, 3, 10);
            g.fillRect(16, 6, 3, 14);
            g.setColor(Color.WHITE);
            g.fillPolygon(new int[]{8, 12, 17, 14, 15, 11, 8}, new int[]{8, 6, 10, 10, 14, 12, 15}, 7);
        });
    }

    public static Icon ukt() {
        return new DrawnIcon(24, 24, new Color(26, 188, 156), g -> {
            g.fillRoundRect(4, 6, 16, 12, 4, 4);
            g.setColor(Color.WHITE);
            g.fillRect(6, 9, 12, 2);
            g.fillRect(6, 13, 8, 2);
            g.fillOval(16, 10, 2, 2);
        });
    }

    public static Icon password() {
        return new DrawnIcon(24, 24, new Color(241, 196, 15), g -> {
            g.fillOval(5, 8, 8, 8);
            g.fillRect(11, 11, 8, 2);
            g.fillRect(16, 10, 2, 4);
            g.fillRect(18, 10, 2, 3);
        });
    }

    public static Icon logout() {
        return new DrawnIcon(24, 24, new Color(192, 57, 43), g -> {
            g.fillRoundRect(4, 5, 8, 14, 2, 2);
            g.setColor(Color.WHITE);
            g.fillRect(7, 10, 5, 2);
            g.fillPolygon(new int[]{12, 19, 19}, new int[]{8, 12, 4}, 3);
            g.fillPolygon(new int[]{12, 19, 19}, new int[]{16, 12, 20}, 3);
        });
    }

    private interface Painter {
        void paint(Graphics2D g);
    }

    private static final class DrawnIcon implements Icon {
        private final int width;
        private final int height;
        private final Color baseColor;
        private final Painter painter;

        private DrawnIcon(int width, int height, Color baseColor, Painter painter) {
            this.width = width;
            this.height = height;
            this.baseColor = baseColor;
            this.painter = painter;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            try {
                g2.translate(x, y);
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(baseColor);
                painter.paint(g2);
            } finally {
                g2.dispose();
            }
        }

        @Override
        public int getIconWidth() {
            return width;
        }

        @Override
        public int getIconHeight() {
            return height;
        }
    }
}

