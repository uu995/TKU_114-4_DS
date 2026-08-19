abstract class Device {
    private final String name;
    protected Device(String name) { this.name = name; }
    public String getName() { return name; }
    public abstract void runDiagnostic();
}
class Laptop extends Device { Laptop(String name) { super(name); } @Override public void runDiagnostic() { System.out.println(getName() + "：電池與記憶體正常"); } }
class Printer extends Device {
    Printer(String name) { super(name); }
    @Override public void runDiagnostic() { System.out.println(getName() + "：墨水與紙張正常"); }
    public void cleanPrintHead() { System.out.println(getName() + "：已清潔列印頭"); }
}
class Router extends Device { Router(String name) { super(name); } @Override public void runDiagnostic() { System.out.println(getName() + "：網路連線正常"); } }
public class DeviceInspectionSystem {
    public static void main(String[] args) {
        Device[] devices = { new Laptop("筆電 A"), new Printer("印表機 A"), new Router("路由器 A"), new Printer("印表機 B") };
        for (Device device : devices) {
            device.runDiagnostic();
            if (device instanceof Printer printer) printer.cleanPrintHead();
        }
    }
}
