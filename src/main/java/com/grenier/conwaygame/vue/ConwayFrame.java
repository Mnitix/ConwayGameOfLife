package com.grenier.conwaygame.vue;

import javax.swing.JFrame;

public class ConwayFrame extends JFrame {
    
    private final int WIDTH  = 600;
    private final int HEIGHT = 600;

    public ConwayFrame() {
        this.setTitle("Conway game of life");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(WIDTH, HEIGHT);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        this.getContentPane().add(new ConwayPanel(WIDTH));

        setVisible(true);
    }

}
