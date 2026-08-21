import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class DeliveryWorkflowSystem {
    static class Delivery {final String id;boolean done;Delivery(String id){this.id=id;}public String toString(){return id+" done="+done;}}
    static class Workflow {final Map<String,Delivery> byId=new HashMap<>();final Deque<Delivery> waiting=new ArrayDeque<>(),completed=new ArrayDeque<>();
        boolean add(String id){if(id==null||id.isBlank()||byId.containsKey(id))return false;Delivery d=new Delivery(id);byId.put(id,d);waiting.offerLast(d);return true;}
        Delivery process(){Delivery d=waiting.pollFirst();if(d!=null){d.done=true;completed.push(d);}return d;}
        Delivery undo(){Delivery d=completed.pollFirst();if(d!=null){d.done=false;waiting.offerFirst(d);}return d;}}
    public static void main(String[] args){Workflow w=new Workflow();System.out.println(w.add("D1"));System.out.println(w.add("D1"));w.add("D2");System.out.println("process="+w.process());System.out.println("undo="+w.undo());System.out.println("find="+w.byId.get("D1")+", waiting="+w.waiting.size());}
}
