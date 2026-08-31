import java.util.Comparator;
import java.util.PriorityQueue;

public class EmergencyTriageQueue {

    public record Patient(String medicalRecordNumber, int severity,
            long arrivalOrder) {

        public Patient {
            if (medicalRecordNumber == null
                    || medicalRecordNumber.isBlank()) {
                throw new IllegalArgumentException(
                        "medical record number must not be blank");
            }
            medicalRecordNumber = medicalRecordNumber.trim();
        }
    }

    private final PriorityQueue<Patient> waitingPatients;

    public EmergencyTriageQueue() {
        Comparator<Patient> order = Comparator
                .comparingInt(Patient::severity)
                .reversed()
                .thenComparingLong(Patient::arrivalOrder)
                .thenComparing(Patient::medicalRecordNumber);
        waitingPatients = new PriorityQueue<>(order);
    }

    public boolean checkIn(Patient patient) {
        if (patient == null) {
            return false;
        }
        return waitingPatients.offer(patient);
    }

    public Patient peekNext() {
        return waitingPatients.peek();
    }

    public Patient callNext() {
        return waitingPatients.poll();
    }

    public int size() {
        return waitingPatients.size();
    }

    private static String format(Patient patient) {
        if (patient == null) {
            return "none";
        }
        return patient.medicalRecordNumber() + "|" + patient.severity()
                + "|" + patient.arrivalOrder();
    }

    public static void main(String[] args) {
        EmergencyTriageQueue queue = new EmergencyTriageQueue();

        queue.checkIn(new Patient("MR-101", 3, 1));
        queue.checkIn(new Patient("MR-105", 5, 4));
        queue.checkIn(new Patient("MR-102", 5, 2));
        queue.checkIn(new Patient("MR-103", 4, 3));
        queue.checkIn(new Patient("MR-100", 5, 2));

        System.out.println("waiting = " + queue.size());
        System.out.println("next = " + format(queue.peekNext()));

        while (queue.size() > 0) {
            System.out.println("call = " + format(queue.callNext()));
        }

        System.out.println("empty peek = " + format(queue.peekNext()));
        System.out.println("empty call = " + format(queue.callNext()));
    }
}
