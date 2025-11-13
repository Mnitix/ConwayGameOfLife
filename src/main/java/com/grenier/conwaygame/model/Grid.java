package com.grenier.conwaygame.model;

public class Grid {
    
    private final int GRID_WIDTH  = 40;
    private final int GRID_HEIGHT = 40;

    private Case[][] grid;

    public Grid() {
        this.grid = new Case[GRID_WIDTH][GRID_HEIGHT];

        for(int i = 0; i < GRID_HEIGHT; i++) {
            for(int j = 0; j < GRID_WIDTH; j++) {
                this.grid[i][j] = new Case();
            }
        }
    }

    public Grid copy() {
        Grid copyGrid = new Grid();

        for(int i = 0; i < GRID_HEIGHT; i++) {
            for(int j = 0; j < GRID_WIDTH; j++) {
                copyGrid.setGridCaseStatus(i, j, this.grid[i][j].isAlive());
            }
        }

        return copyGrid;
    }

    public boolean getGridCaseStatus(int r, int c) {
        return grid[r][c].isAlive();
    }

    public void setGridCaseStatus(int r, int c, boolean status) {
        grid[r][c].setAlive(status);
    }

    public void flipGridCaseStatus(int r, int c) {
        if(r >= 0 && r < GRID_HEIGHT && c >= 0 && c < GRID_WIDTH) {
            grid[r][c].setAlive(! grid[r][c].isAlive());
        }
    }

    public int getGridSize() {
        return this.GRID_WIDTH;
    }

}
