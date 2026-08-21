import java.util.ArrayDeque;
import java.util.Deque;

public class TextEditorHistory {
    static class Editor { final Deque<String> undo=new ArrayDeque<>(), redo=new ArrayDeque<>();
        void add(String action){if(action!=null&&!action.isBlank()){undo.push(action);redo.clear();} print("add");}
        void undo(){String action=undo.pollFirst();if(action!=null)redo.push(action);print("undo "+action);}
        void redo(){String action=redo.pollFirst();if(action!=null)undo.push(action);print("redo "+action);}
        void print(String step){System.out.println(step+" undo="+undo+" redo="+redo);}
    }
    public static void main(String[] args){Editor e=new Editor();e.add("type A");e.add("type B");e.undo();e.undo();e.undo();e.redo();e.add("type C");e.redo();}
}
