import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MetroMatrixGraph {

    private final List<String> stations;
    private final boolean[][] connections;
    private int edgeCount;

    public MetroMatrixGraph(List<String> stations) {
        if (stations == null || stations.isEmpty()) {
            throw new IllegalArgumentException("stations must not be empty");
        }

        List<String> normalized = new ArrayList<>();
        Set<String> unique = new HashSet<>();

        for (String station : stations) {
            if (station == null || station.isBlank()) {
                throw new IllegalArgumentException("station must not be blank");
            }

            String value = station.trim();
            if (!unique.add(value)) {
                throw new IllegalArgumentException("duplicate station: " + value);
            }
            normalized.add(value);
        }

        this.stations = List.copyOf(normalized);
        this.connections = new boolean[stations.size()][stations.size()];
    }

    public boolean addConnection(String first, String second) {
        int firstIndex = indexOf(first);
        int secondIndex = indexOf(second);

        if (firstIndex == secondIndex
                || connections[firstIndex][secondIndex]) {
            return false;
        }

        connections[firstIndex][secondIndex] = true;
        connections[secondIndex][firstIndex] = true;
        edgeCount++;
        return true;
    }

    public boolean removeConnection(String first, String second) {
        int firstIndex = indexOf(first);
        int secondIndex = indexOf(second);

        if (!connections[firstIndex][secondIndex]) {
            return false;
        }

        connections[firstIndex][secondIndex] = false;
        connections[secondIndex][firstIndex] = false;
        edgeCount--;
        return true;
    }

    public List<String> adjacentStations(String station) {
        int row = indexOf(station);
        List<String> result = new ArrayList<>();

        for (int column = 0; column < stations.size(); column++) {
            if (connections[row][column]) {
                result.add(stations.get(column));
            }
        }
        return result;
    }

    public int degree(String station) {
        return adjacentStations(station).size();
    }

    public int edgeCount() {
        return edgeCount;
    }

    public String matrixReport() {
        StringBuilder report = new StringBuilder("  ");
        for (String station : stations) {
            report.append(' ').append(station);
        }
        report.append(System.lineSeparator());

        for (int row = 0; row < stations.size(); row++) {
            report.append(stations.get(row));
            for (int column = 0; column < stations.size(); column++) {
                report.append(' ')
                        .append(connections[row][column] ? 1 : 0);
            }
            if (row + 1 < stations.size()) {
                report.append(System.lineSeparator());
            }
        }
        return report.toString();
    }

    private int indexOf(String station) {
        if (station == null) {
            throw new IllegalArgumentException("unknown station: null");
        }

        int index = stations.indexOf(station.trim());
        if (index < 0) {
            throw new IllegalArgumentException("unknown station: " + station);
        }
        return index;
    }

    public static void main(String[] args) {
        MetroMatrixGraph metro = new MetroMatrixGraph(
                List.of("A", "B", "C", "D"));

        metro.addConnection("A", "B");
        metro.addConnection("B", "C");
        metro.addConnection("C", "D");
        metro.addConnection("A", "D");

        System.out.println("duplicate = "
                + metro.addConnection("A", "B"));
        System.out.println("A adjacent = " + metro.adjacentStations("A"));
        System.out.println("C degree = " + metro.degree("C"));
        System.out.println("edge count = " + metro.edgeCount());
        System.out.println("matrix:\n" + metro.matrixReport());
        System.out.println("remove A-D = "
                + metro.removeConnection("A", "D"));
        System.out.println("remove missing = "
                + metro.removeConnection("A", "D"));
    }
}
