package com.grenier.conwaygame.vue;

import javax.swing.JPanel;
import javax.swing.Timer;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import com.grenier.conwaygame.model.EvolutionStrategy;
import com.grenier.conwaygame.model.Grid;
import com.grenier.conwaygame.model.NaiveEvolutionStrategy;


public class ConwayPanel extends JPanel implements ActionListener {
    
    private Grid grid;
    private int CELL_SIZE;
    private Timer timer;
    private EvolutionStrategy evolveStrategy = new NaiveEvolutionStrategy();

    public ConwayPanel(int parentSize) {

        this.grid = new Grid();
        this.CELL_SIZE = parentSize / this.grid.getGridSize();
        this.timer = new Timer(200, this);

        this.setPreferredSize(new Dimension(parentSize, parentSize));
        this.setBackground(Color.WHITE);
        
        // Besoin de ça pour avoir le clavier detecte dans swing
        this.setFocusable(true);
        this.requestFocus();

        this.addKeyListener(new KeyAdapter() {
            
            public void keyPressed(KeyEvent e) {
                if(e.getKeyCode() == KeyEvent.VK_SPACE) {
                    if(timer.isRunning()) {
                        timer.stop();
                    } else {
                        timer.start();
                    }
                }
            }

        });

        addMouseMotionListener(new MouseAdapter() {

            private int lastCellR = -1;
            private int lastCellC = -1;


            public void mouseDragged(MouseEvent e) {
                int r = e.getY() / CELL_SIZE;
                int c = e.getX() / CELL_SIZE;

                if(!(lastCellR == r && lastCellC == c)) { 
                    grid.flipGridCaseStatus(r, c);
                    repaint();
                }

                this.lastCellR = r;
                this.lastCellC = c;
            }
        });
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for(int r = 0; r < this.grid.getGridSize(); r++) {
            for(int c = 0; c < this.grid.getGridSize(); c++) {
                g.setColor(this.grid.getGridCaseStatus(r, c) ? Color.BLACK : Color.WHITE);
                g.fillRect(c * CELL_SIZE, r * CELL_SIZE, CELL_SIZE, CELL_SIZE);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        evolveStrategy.evolve(this.grid);
        repaint();
    }

}
