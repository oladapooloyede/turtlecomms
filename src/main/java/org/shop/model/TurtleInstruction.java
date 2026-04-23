package org.shop.model;

public class TurtleInstruction {
    public String seq; // e.g., "MOVE", "ROTATE"
    public String instruction;     // e.g., distance or degrees
    public String checksum; 

    public TurtleInstruction() {}

    public TurtleInstruction(String seq, String instruction, String checksum) {
        this.seq = seq;
        this.instruction = instruction;
        this.checksum = checksum;
    }
}