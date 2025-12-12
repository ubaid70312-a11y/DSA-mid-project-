import java.util.Stack;

public class UndoStack {
    Stack<OutageNode> stack = new Stack<>();

    public void push(OutageNode node) {
        stack.push(node);
    }

    public OutageNode pop() {
        if(stack.isEmpty()) return null;
        return stack.pop();
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }
}
