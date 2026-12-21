import java.util.Stack;

public class TextEditor {

    private StringBuilder text;
    private Stack<StringBuilder> history;

    public TextEditor() {
        text = new StringBuilder();
        history = new Stack<>();
    }

    public void append(String str) {
        history.push(new StringBuilder(text));
        text.append(str);
    }

    public void undo() {
        if (!history.isEmpty()) {
            text = history.pop();
        }
    }

    public String getText() {
        return text.toString();
    }

    public static void main(String[] args) {
        TextEditor editor = new TextEditor();

        editor.append("Hello");
        System.out.println("Current Text: " + editor.getText());

        editor.append(" World!");
        System.out.println("Current Text: " + editor.getText());

        editor.undo();
        System.out.println("Undo Text: " + editor.getText());
    }
}
