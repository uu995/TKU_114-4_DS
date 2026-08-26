import java.util.ArrayList;
import java.util.List;

public class DirectoryTreeReport {

    private static class Entry {
        String name;
        boolean directory;
        long size;
        List<Entry> children = new ArrayList<>();

        Entry(String name, boolean directory, long size) {
            this.name = name == null ? "" : name;
            this.directory = directory;
            this.size = directory ? 0 : Math.max(0, size);
        }

        Entry add(Entry child) {
            if (!directory) {
                throw new IllegalStateException("檔案不能加入子項目");
            }
            if (child != null) {
                children.add(child);
            }
            return this;
        }
    }

    private static class Report {
        int totalNodes;
        int fileCount;
        int directoryCount;
        int height;
        Entry largestFile;
    }

    private static Report analyze(Entry entry) {
        Report report = new Report();

        if (entry == null) {
            report.height = -1;
            return report;
        }

        report.totalNodes = 1;
        report.height = 0;

        if (entry.directory) {
            report.directoryCount = 1;
        } else {
            report.fileCount = 1;
            report.largestFile = entry;
        }

        for (Entry child : entry.children) {
            Report childReport = analyze(child);
            report.totalNodes += childReport.totalNodes;
            report.fileCount += childReport.fileCount;
            report.directoryCount += childReport.directoryCount;
            report.height = Math.max(report.height, childReport.height + 1);

            if (childReport.largestFile != null
                    && (report.largestFile == null
                    || childReport.largestFile.size > report.largestFile.size)) {
                report.largestFile = childReport.largestFile;
            }
        }

        return report;
    }

    private static void printPostorder(Entry entry) {
        if (entry == null) {
            return;
        }

        for (Entry child : entry.children) {
            printPostorder(child);
        }
        System.out.println((entry.directory ? "[DIR]  " : "[FILE] ")
                + entry.name);
    }

    private static void printReport(Report report) {
        System.out.println("total nodes       = " + report.totalNodes);
        System.out.println("file count        = " + report.fileCount);
        System.out.println("directory count   = " + report.directoryCount);
        System.out.println("height            = " + report.height);

        if (report.largestFile == null) {
            System.out.println("largest file      = none");
        } else {
            System.out.println("largest file      = " + report.largestFile.name
                    + " (" + report.largestFile.size + " bytes)");
        }
    }

    public static void main(String[] args) {
        Entry root = new Entry("project", true, 0);
        Entry source = new Entry("src", true, 0);
        Entry assets = new Entry("assets", true, 0);

        source.add(new Entry("Main.java", false, 1200));
        source.add(new Entry("Tree.java", false, 2600));
        assets.add(new Entry("logo.png", false, 5000));
        root.add(source);
        root.add(assets);
        root.add(new Entry("README.md", false, 800));

        System.out.println("Postorder:");
        printPostorder(root);
        System.out.println("\nReport:");
        printReport(analyze(root));

        System.out.println("\nEmpty tree report:");
        printReport(analyze(null));
    }
}
