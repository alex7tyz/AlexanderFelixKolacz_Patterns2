package Composite;
import java.util.Locale;

public class File implements FileSystemComponent {
    private String name;
    private long size; // em bytes

    public File(String name, long size) {
        this.name = name;
        this.size = size;
    }
    public String getName() {
        return name;
    }
    public long getSize() {
        return size;
    }
    public void display(String indentation) {
        double mb = size / (1024.0 * 1024.0);
        System.out.println(indentation + name + " (" + String.format(Locale.US, "%.1f", mb) + " MB)");
    }
    public void add(FileSystemComponent component) {
        throw new UnsupportedOperationException("Arquivo não pode conter componentes");
    }
    public void remove(FileSystemComponent component) {
        throw new UnsupportedOperationException("Arquivo não pode conter componentes");
    }
}