import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SocialNetworkGraph {

    private final Map<String, Set<String>> friends = new LinkedHashMap<>();

    public boolean addUser(String user) {
        String normalized = normalize(user);
        if (normalized == null) {
            return false;
        }
        return friends.putIfAbsent(normalized, new LinkedHashSet<>()) == null;
    }

    public boolean addFriendship(String first, String second) {
        String firstUser = normalize(first);
        String secondUser = normalize(second);

        if (firstUser == null || secondUser == null
                || firstUser.equals(secondUser)
                || !friends.containsKey(firstUser)
                || !friends.containsKey(secondUser)) {
            return false;
        }

        boolean changed = friends.get(firstUser).add(secondUser);
        friends.get(secondUser).add(firstUser);
        return changed;
    }

    public boolean removeFriendship(String first, String second) {
        String firstUser = normalize(first);
        String secondUser = normalize(second);

        if (firstUser == null || secondUser == null
                || !friends.containsKey(firstUser)
                || !friends.containsKey(secondUser)) {
            return false;
        }

        boolean changed = friends.get(firstUser).remove(secondUser);
        friends.get(secondUser).remove(firstUser);
        return changed;
    }

    public List<String> friendsOf(String user) {
        String normalized = normalize(user);
        Set<String> result = normalized == null ? null : friends.get(normalized);

        if (result == null) {
            return List.of();
        }

        List<String> sorted = new ArrayList<>(result);
        sorted.sort(String::compareTo);
        return sorted;
    }

    public List<String> mutualFriends(String first, String second) {
        Set<String> firstFriends = friends.get(normalize(first));
        Set<String> secondFriends = friends.get(normalize(second));

        if (firstFriends == null || secondFriends == null) {
            return List.of();
        }

        Set<String> mutual = new LinkedHashSet<>(firstFriends);
        mutual.retainAll(secondFriends);
        List<String> sorted = new ArrayList<>(mutual);
        sorted.sort(String::compareTo);
        return sorted;
    }

    public List<String> isolatedUsers() {
        List<String> result = new ArrayList<>();

        for (Map.Entry<String, Set<String>> entry : friends.entrySet()) {
            if (entry.getValue().isEmpty()) {
                result.add(entry.getKey());
            }
        }
        result.sort(String::compareTo);
        return result;
    }

    private static String normalize(String user) {
        if (user == null || user.isBlank()) {
            return null;
        }
        return user.trim();
    }

    public static void main(String[] args) {
        SocialNetworkGraph graph = new SocialNetworkGraph();

        for (String user : List.of("Amy", "Ben", "Cara", "Dan", "Eve")) {
            graph.addUser(user);
        }

        graph.addFriendship("Amy", "Ben");
        graph.addFriendship("Amy", "Cara");
        graph.addFriendship("Ben", "Cara");
        graph.addFriendship("Cara", "Dan");

        System.out.println("duplicate friendship = "
                + graph.addFriendship("Amy", "Ben"));
        System.out.println("unknown friendship = "
                + graph.addFriendship("Amy", "Nobody"));
        System.out.println("Amy friends = " + graph.friendsOf("Amy"));
        System.out.println("Amy/Ben mutual = "
                + graph.mutualFriends("Amy", "Ben"));
        System.out.println("isolated = " + graph.isolatedUsers());
        System.out.println("remove Amy-Ben = "
                + graph.removeFriendship("Amy", "Ben"));
        System.out.println("remove missing = "
                + graph.removeFriendship("Amy", "Ben"));
    }
}
