package Composite;
import java.util.ArrayList;
import java.util.List;

public class Directory implements FileSystemComponent {
    private String name;
    private List<FileSystemComponent> components = new ArrayList<>();

    public Directory(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public long getSize() {
        long total = 0;
        for (FileSystemComponent c : components) {
            total += c.getSize(); // recursivo
        }
        return total;
    }

    public void display(String indentation) {
        System.out.println(indentation + name + "/");

        // prepara o prefixo dos filhos
        String base = indentation.replace("├─ ", "│  ").replace("└─ ", "   ");

        for (int i = 0; i < components.size(); i++) {
            String conector = (i == components.size() - 1) ? "└─ " : "├─ ";
            components.get(i).display(base + conector);
        }
    }

    public void add(FileSystemComponent component) {
        components.add(component);
    }

    public void remove(FileSystemComponent component) {
        components.remove(component);
    }
}