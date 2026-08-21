import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class ServiceCenterWorkflow {
    static class ServiceTicket {final String id,title;boolean completed,cancelled;ServiceTicket(String id,String title){this.id=id;this.title=title;}public String toString(){return id+" "+title+" completed="+completed+" cancelled="+cancelled;}}
    static class Center {final Map<String,ServiceTicket> byId=new HashMap<>();final Set<String> ids=new HashSet<>();final Deque<ServiceTicket> waiting=new ArrayDeque<>(),done=new ArrayDeque<>();
        boolean createTicket(String id,String title){if(id==null||id.isBlank()||!ids.add(id))return false;ServiceTicket t=new ServiceTicket(id,title);byId.put(id,t);waiting.offerLast(t);return true;}
        ServiceTicket processNext(){ServiceTicket t=waiting.pollFirst();if(t!=null){t.completed=true;done.push(t);}return t;}
        boolean cancelWaiting(String id){for(Iterator<ServiceTicket> it=waiting.iterator();it.hasNext();){ServiceTicket t=it.next();if(t.id.equals(id)){it.remove();t.cancelled=true;return true;}}return false;}
        ServiceTicket undoLastCompletion(){ServiceTicket t=done.pollFirst();if(t!=null){t.completed=false;waiting.offerFirst(t);}return t;}
        ServiceTicket findById(String id){return byId.get(id);} void printSummary(){System.out.println("waiting="+waiting+" done="+done+" records="+byId.size());}}
    public static void main(String[] args){Center c=new Center();System.out.println(c.createTicket("T1","Install"));System.out.println("duplicate="+c.createTicket("T1","Again"));c.createTicket("T2","Reset");System.out.println("empty process="+new Center().processNext());System.out.println("process="+c.processNext());System.out.println("cancel="+c.cancelWaiting("T2"));System.out.println("missing cancel="+c.cancelWaiting("T9"));System.out.println("undo="+c.undoLastCompletion());System.out.println("undo empty="+c.undoLastCompletion());System.out.println("find="+c.findById("T1"));c.printSummary();}
}
