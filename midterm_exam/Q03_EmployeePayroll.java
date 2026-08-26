import java.util.*;

public class Q03_EmployeePayroll  {
    public static abstract class Employee {
        private final String id,name;
        protected Employee(String i,String n) {
            if(i==null||n==null||i.isBlank()||n.isBlank())throw new IllegalArgumentException();
            id=i;
            name=n;
            
        }
        public String getId() {
            return id;
            
        }
        public String getName() {
            return name;
            
        }
        public abstract int monthlyPay();
        public String summary() {
            return id+"|"+name+"|"+monthlyPay();
            
        }
        
    }
    public static class SalariedEmployee extends Employee {
        int s;
        public SalariedEmployee(String i,String n,int s) {
            super(i,n);
            this.s=Math.max(0,s);
            
        }
        public int monthlyPay() {
            return s;
            
        }
        
    }
    public static class HourlyEmployee extends Employee {
        int h,r;
        public HourlyEmployee(String i,String n,int h,int r) {
            super(i,n);
            this.h=Math.max(0,h);
            this.r=Math.max(0,r);
            
        }
        public int monthlyPay() {
            return Math.round(Math.min(h,160)*r+Math.max(0,h-160)*r*1.5f);
            
        }
        
    }
    public static int totalPayroll(List<Employee> e) {
        int s=0;
        if(e!=null)for(Employee x:e)if(x!=null)s+=x.monthlyPay();
        return s;
        
    }
    
}

