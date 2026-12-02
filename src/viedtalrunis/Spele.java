package viedtalrunis;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class Spele extends Lietotne {

    public Spele(String nosaukums, String izstradatajs, double izmersMB, double cena, String cels) {
        super(nosaukums, izstradatajs, izmersMB, cena, cels);
    }

    public void palaist() {
        JDialog logs = new JDialog((Frame) null, noteiktNosaukumu(), true);
        if (apskatitBildi() != null) {
            logs.setIconImage(apskatitBildi().getImage());
        }
        logs.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        logs.add(new AimPanel(logs));
        logs.pack();
        logs.setLocationRelativeTo(null);
        logs.setVisible(true); // Programma seit apstajas un gaida, kamer spēle beidzas
    }

    private class AimPanel extends JPanel {
        private static final int merkis = 20;
        private static final int radiuss = 25;

        private int x, y;
        private int hit = 0;
        private int miss = 0;
        private long sakumaLaiks = 0;
        private Random random = new Random();
        private JDialog logs;

        public AimPanel(JDialog logs) {
            this.logs = logs;
            setPreferredSize(new Dimension(600, 450));
            setBackground(Color.DARK_GRAY);
            jaunsPunkts();

            addMouseListener(new MouseAdapter() {
                public void mousePressed(MouseEvent e) {
                    if (sakumaLaiks == 0) {
                        sakumaLaiks = System.currentTimeMillis();
                    }

                    double attalums = Math.hypot(e.getX() - x, e.getY() - y); // 
                    if (attalums <= radiuss) {
                        hit++;
                        if (hit >= merkis) {
                            double laiks = (System.currentTimeMillis() - sakumaLaiks) / 1000.0;
                            repaint(); // updato miss vai hit
                            JOptionPane.showMessageDialog(
                                    logs,
                                    "Trāpījumi: " + hit + "\n" +
                                    "Garām: " + miss + "\n" +
                                    String.format("Laiks: %.2f sekundes", laiks),
                                    noteiktNosaukumu() + " - Rezultāts",
                                    JOptionPane.INFORMATION_MESSAGE,
                                    apskatitBildi()
                            );
                            logs.dispose();
                            return;
                        }
                        jaunsPunkts();
                    } else {
                        miss++;
                    }
                    repaint(); 
                }
            });
        }

        private void jaunsPunkts() {
            int atstarpe = radiuss + 20;
            int w = getWidth() > 0 ? getWidth() : 600;
            int h = getHeight() > 0 ? getHeight() : 450;
            x = atstarpe + random.nextInt(w - atstarpe * 2);
            y = atstarpe + random.nextInt(h - atstarpe * 2);
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 16));
            g2.drawString("Trāpījumi: " + hit + "/" + merkis + "   Garām: " + miss, 15, 25);

            g2.setColor(Color.RED);
            g2.fillOval(x - radiuss, y - radiuss, radiuss * 2, radiuss * 2);
        }
    }
}