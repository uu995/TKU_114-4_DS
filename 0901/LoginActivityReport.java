import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class LoginActivityReport {

    public record Login(String account, String ipAddress) {

        public Login {
            if (account == null || account.isBlank()) {
                throw new IllegalArgumentException("account must not be blank");
            }
            if (ipAddress == null || ipAddress.isBlank()) {
                throw new IllegalArgumentException("IP address must not be blank");
            }
            account = account.trim().toLowerCase();
            ipAddress = ipAddress.trim();
        }
    }

    public static Map<String, Integer> countByAccount(List<Login> logins) {
        Map<String, Integer> counts = new HashMap<>();

        if (logins != null) {
            for (Login login : logins) {
                if (login != null) {
                    counts.merge(login.account(), 1, Integer::sum);
                }
            }
        }
        return counts;
    }

    public static int uniqueIpCount(List<Login> logins) {
        Set<String> uniqueIps = new HashSet<>();

        if (logins != null) {
            for (Login login : logins) {
                if (login != null) {
                    uniqueIps.add(login.ipAddress());
                }
            }
        }
        return uniqueIps.size();
    }

    public static List<String> repeatedLoginReport(
            List<Login> logins, int threshold) {
        if (threshold <= 1) {
            threshold = 2;
        }

        Map<String, Integer> counts = countByAccount(logins);
        List<String> report = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            if (entry.getValue() >= threshold) {
                report.add(entry.getKey() + "=" + entry.getValue());
            }
        }
        report.sort(String::compareTo);
        return report;
    }

    public static void main(String[] args) {
        List<Login> logins = new ArrayList<>();
        logins.add(new Login("Amy", "10.0.0.1"));
        logins.add(new Login("amy", "10.0.0.2"));
        logins.add(new Login("Ben", "10.0.0.1"));
        logins.add(new Login("AMY", "10.0.0.1"));
        logins.add(new Login("Cara", "10.0.0.3"));
        logins.add(null);

        System.out.println("account counts = " + countByAccount(logins));
        System.out.println("unique IP count = " + uniqueIpCount(logins));
        System.out.println("repeated login report = "
                + repeatedLoginReport(logins, 3));
        System.out.println("empty report = "
                + repeatedLoginReport(List.of(), 3));
        System.out.println("null report = "
                + repeatedLoginReport(null, 3));
    }
}
