import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

public class ClinicQueueSystem {
    static class Patient {final String recordId,name;Patient(String id,String name){recordId=id;this.name=name;}public String toString(){return recordId+" "+name;}}
    static class Clinic {final Deque<Patient> waiting=new ArrayDeque<>();final List<Patient> completed=new ArrayList<>();
        void register(Patient p){if(p!=null)waiting.offerLast(p);} boolean cancel(String id){for(Iterator<Patient> it=waiting.iterator();it.hasNext();)if(it.next().recordId.equals(id)){it.remove();return true;}return false;}
        Patient call(){Patient p=waiting.pollFirst();if(p!=null)completed.add(p);return p;} Patient next(){return waiting.peekFirst();}}
    public static void main(String[] args){Clinic c=new Clinic();c.register(new Patient("P1","Amy"));c.register(new Patient("P2","Ben"));c.register(new Patient("P3","Cara"));System.out.println("cancel="+c.cancel("P2"));System.out.println("next="+c.next());System.out.println("call="+c.call());System.out.println("completed="+c.completed+", next="+c.next());}
}
