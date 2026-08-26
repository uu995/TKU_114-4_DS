import java.util.*;

public class Q04_NotificationRouter  {
    public interface Channel {
        String name();
        boolean supports(String d);
        String send(String d,String m);
        
    }
    public static class EmailChannel implements Channel {
        public String name() {
            return"EMAIL";
            
        }
        public boolean supports(String d) {
            return d!=null&&d.indexOf('@')>0&&d.indexOf('@')<d.length()-1;
            
        }
        public String send(String d,String m) {
            return name()+"|"+d+"|"+m;
            
        }
        
    }
    public static class SmsChannel implements Channel {
        public String name() {
            return"SMS";
            
        }
        public boolean supports(String d) {
            return d!=null&&d.replace("-","").matches("\\d{10}");
            
        }
        public String send(String d,String m) {
            return name()+"|"+d+"|"+m;
            
        }
        
    }
    public static List<String> route(List<Channel>c,String d,String m) {
        List<String>r=new ArrayList<>();
        if(c==null||d==null||m==null)return r;
        for(Channel x:c)if(x!=null&&x.supports(d))r.add(x.send(d,m));
        return r;
        
    }
    
}

