class BackupDocument implements DocumentCapabilityDemo.Exportable, DocumentCapabilityDemo.Compressible {
    private final String name;
    BackupDocument(String name) { this.name = name; }
    @Override public void exportFile() { System.out.println(name + " 已匯出。 "); }
    @Override public void compress() { System.out.println(name + " 已壓縮。 "); }
}

public class DocumentCapabilityDemo {
    interface Exportable { void exportFile(); }
    interface Compressible { void compress(); }

    public static void main(String[] args) {
        BackupDocument document = new BackupDocument("semester-backup");
        Exportable exportable = document;
        Compressible compressible = document;
        exportable.exportFile(); // Exportable reference 只能看見 exportFile()
        compressible.compress(); // Compressible reference 只能看見 compress()
        System.out.println("兩個 reference 指向同一個物件：" + (exportable == compressible));
    }
}
