package org.shop.model;

public class TurtleInstruction {
    public String action; // e.g., "MOVE", "ROTATE"
    public int value;     // e.g., distance or degrees
    public String penStatus; 

    public TurtleInstruction() {}

    public TurtleInstruction(String action, int value, String penStatus) {
        this.action = action;
        this.value = value;
        this.penStatus = penStatus;
    }
}