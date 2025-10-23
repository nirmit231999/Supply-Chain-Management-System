package edu.neu.csye7374.Pattern.Command;

import edu.neu.csye7374.util.Logger;

import java.util.Stack;

public class OrderEditor {
    private final Stack<OrderCommand> history = new Stack<>();

    public void executeCommand(OrderCommand command) {
        command.execute();
        history.push(command);
    }

    public void undoLastCommand() {
        if (!history.isEmpty()) {
            OrderCommand command = history.pop();
            command.undo();
        } else {
            Logger.warn("No command to undo.");
        }
    }
}