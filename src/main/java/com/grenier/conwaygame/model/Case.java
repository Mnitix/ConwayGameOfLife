package com.grenier.conwaygame.model;

public class Case {
    
    private boolean alive;

    public Case() {
        this.alive = false;
    }

    public boolean isAlive() {
        return this.alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }

}
