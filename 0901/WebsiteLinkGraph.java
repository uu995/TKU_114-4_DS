import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class WebsiteLinkGraph {

    private final Map<String, Set<String>> outgoingLinks =
            new LinkedHashMap<>();

    public boolean addPage(String page) {
        String normalized = normalize(page);
        if (normalized == null) {
            return false;
        }
        return outgoingLinks.putIfAbsent(
                normalized, new LinkedHashSet<>()) == null;
    }

    public boolean addLink(String from, String to) {
        String source = normalize(from);
        String destination = normalize(to);

        if (source == null || destination == null
                || !outgoingLinks.containsKey(source)
                || !outgoingLinks.containsKey(destination)) {
            return false;
        }

        return outgoingLinks.get(source).add(destination);
    }

    public boolean removeLink(String from, String to) {
        String source = normalize(from);
        String destination = normalize(to);

        if (source == null || destination == null
                || !outgoingLinks.containsKey(source)) {
            return false;
        }
        return outgoingLinks.get(source).remove(destination);
    }

    public List<String> outgoingFrom(String page) {
        String normalized = normalize(page);
        Set<String> links = normalized == null
                ? null : outgoingLinks.get(normalized);

        if (links == null) {
            return List.of();
        }

        List<String> result = new ArrayList<>(links);
        result.sort(String::compareTo);
        return result;
    }

    public int incomingCount(String page) {
        String normalized = normalize(page);
        if (normalized == null || !outgoingLinks.containsKey(normalized)) {
            return 0;
        }

        int count = 0;
        for (Set<String> links : outgoingLinks.values()) {
            if (links.contains(normalized)) {
                count++;
            }
        }
        return count;
    }

    public List<String> pagesWithoutIncoming() {
        List<String> result = new ArrayList<>();

        for (String page : outgoingLinks.keySet()) {
            if (incomingCount(page) == 0) {
                result.add(page);
            }
        }
        result.sort(String::compareTo);
        return result;
    }

    public List<String> pagesWithoutOutgoing() {
        List<String> result = new ArrayList<>();

        for (Map.Entry<String, Set<String>> entry
                : outgoingLinks.entrySet()) {
            if (entry.getValue().isEmpty()) {
                result.add(entry.getKey());
            }
        }
        result.sort(String::compareTo);
        return result;
    }

    private static String normalize(String page) {
        if (page == null || page.isBlank()) {
            return null;
        }
        return page.trim().toLowerCase();
    }

    public static void main(String[] args) {
        WebsiteLinkGraph graph = new WebsiteLinkGraph();

        for (String page : List.of("home", "news", "about", "contact")) {
            graph.addPage(page);
        }

        graph.addLink("home", "news");
        graph.addLink("home", "about");
        graph.addLink("news", "about");

        System.out.println("duplicate link = "
                + graph.addLink("home", "news"));
        System.out.println("missing page = "
                + graph.addLink("home", "missing"));
        System.out.println("home outgoing = " + graph.outgoingFrom("home"));
        System.out.println("about incoming = " + graph.incomingCount("about"));
        System.out.println("no incoming = " + graph.pagesWithoutIncoming());
        System.out.println("no outgoing = " + graph.pagesWithoutOutgoing());
        System.out.println("remove home-news = "
                + graph.removeLink("home", "news"));
    }
}
