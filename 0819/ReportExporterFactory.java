import java.util.Arrays;

interface ReportExporter { void export(String title, int[] values); }
class CsvExporter implements ReportExporter {
    @Override public void export(String title, int[] values) { System.out.println(title + "," + Arrays.toString(values).replaceAll("[\\[\\] ]", "")); }
}
class JsonExporter implements ReportExporter {
    @Override public void export(String title, int[] values) { System.out.println("{\"title\":\"" + title + "\",\"values\":" + Arrays.toString(values) + "}"); }
}
class TextExporter implements ReportExporter {
    @Override public void export(String title, int[] values) { System.out.println(title + "：" + Arrays.toString(values)); }
}
public class ReportExporterFactory {
    static ReportExporter createExporter(String format) {
        if (format == null) return new TextExporter();
        return switch (format.trim().toLowerCase()) {
            case "csv" -> new CsvExporter(); case "json" -> new JsonExporter(); default -> new TextExporter();
        };
    }
    static void exportReport(ReportExporter exporter, String title, int[] values) {
        exporter.export(title == null || title.isBlank() ? "Untitled" : title, values == null ? new int[0] : values);
    }
    public static void main(String[] args) {
        exportReport(createExporter("csv"), "期中成績", new int[] { 80, 90, 75 });
        exportReport(createExporter("json"), "期末成績", null);
        exportReport(createExporter("xml"), "其他報表", new int[] { 100 });
    }
}
