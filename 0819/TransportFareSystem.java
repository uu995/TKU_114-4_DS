abstract class Transport {
    private final String routeName;

    protected Transport(String routeName) { this.routeName = routeName; }
    public String getRouteName() { return routeName; }
    public abstract int calculateFare(int distance);
}

class Bus extends Transport {
    public Bus(String routeName) { super(routeName); }
    @Override public int calculateFare(int distance) { return Math.max(0, distance) * 3 + 15; }
}

class Taxi extends Transport {
    public Taxi(String routeName) { super(routeName); }
    @Override public int calculateFare(int distance) { return Math.max(0, distance) * 12 + 85; }
}

public class TransportFareSystem {
    public static void main(String[] args) {
        Transport[] transports = { new Bus("紅26"), new Taxi("車站到校園"), new Bus("藍7"), new Taxi("市區巡迴") };
        int[] distances = { 5, 5, 12, 12 };
        for (int i = 0; i < transports.length; i++)
            System.out.printf("%s：%d 元%n", transports[i].getRouteName(), transports[i].calculateFare(distances[i]));
    }
}
