public class LinkedTaskListSystem {
    static class Task {final String id,title;Task(String id,String title){this.id=id;this.title=title;}public String toString(){return id+":"+title;}}
    static class TaskNode {Task task;TaskNode next;TaskNode(Task task){this.task=task;}}
    static class TaskLinkedList {TaskNode head;int size;
        boolean addFirst(Task t){if(t==null||findById(t.id)!=null)return false;TaskNode n=new TaskNode(t);n.next=head;head=n;size++;return true;}
        boolean addLast(Task t){if(t==null||findById(t.id)!=null)return false;TaskNode n=new TaskNode(t);if(head==null)head=n;else{TaskNode c=head;while(c.next!=null)c=c.next;c.next=n;}size++;return true;}
        Task findById(String id){for(TaskNode c=head;c!=null;c=c.next)if(c.task.id.equals(id))return c.task;return null;}
        boolean removeById(String id){TaskNode prev=null,c=head;while(c!=null){if(c.task.id.equals(id)){if(prev==null)head=c.next;else prev.next=c.next;size--;return true;}prev=c;c=c.next;}return false;}
        boolean insertAfter(String id,Task t){if(t==null||findById(t.id)!=null)return false;for(TaskNode c=head;c!=null;c=c.next)if(c.task.id.equals(id)){TaskNode n=new TaskNode(t);n.next=c.next;c.next=n;size++;return true;}return false;}
        void printAll(){for(TaskNode c=head;c!=null;c=c.next)System.out.print(c.task+" ");System.out.println("size="+size);}}
    public static void main(String[] args){TaskLinkedList l=new TaskLinkedList();System.out.println("empty remove="+l.removeById("X"));l.addLast(new Task("T1","A"));l.addLast(new Task("T3","C"));l.addFirst(new Task("T0","Start"));l.insertAfter("T1",new Task("T2","B"));l.printAll();System.out.println("middle="+l.removeById("T1"));System.out.println("head="+l.removeById("T0"));System.out.println("tail="+l.removeById("T3"));l.printAll();}
}
