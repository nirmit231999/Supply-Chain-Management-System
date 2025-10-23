package edu.neu.csye7374.Pattern.Command;

public interface OrderCommand {
    void execute();
    void undo();
}
