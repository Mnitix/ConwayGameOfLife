package com.grenier.conwaygame.model;

public class NaiveEvolutionStrategy implements EvolutionStrategy {

    @Override
    public void evolve(Grid conwayGrid) {
        Grid copyGrid = conwayGrid.copy();
        int gridSize = conwayGrid.getGridSize();

        for(int i = 0; i < gridSize; i++) {
            for(int j = 0; j < gridSize; j++) {
                int aliveNeighbors = countNeighbors(copyGrid, i, j);

                if(!copyGrid.getGridCaseStatus(i, j) && aliveNeighbors == 3) {
                    conwayGrid.flipGridCaseStatus(i, j);
                } else if(copyGrid.getGridCaseStatus(i, j) && !(aliveNeighbors == 2 || aliveNeighbors == 3)) {
                    conwayGrid.flipGridCaseStatus(i, j);
                }

            }
        }

    }
 
    
    private int countNeighbors(Grid g, int r, int c) {
        int ans = 0;
        int gridSize = g.getGridSize();

        for(int i = -1; i <= 1; i++) {
            for(int j = -1; j <= 1; j++) {

                if(i == 0 && j == 0) {
                    continue;
                }

                if(i + r >= 0 && i + r < gridSize && j + c >= 0 && j + c < gridSize && g.getGridCaseStatus(r + i, c + j)) {
                    ans++;
                }

            }
        }

        return ans;
    }
}
