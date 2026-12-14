import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/** CSV ֆայլային պահոց՝ առանց արտաքին գրադարանների։ */
final class TaskStore {
    private static final String HEADER = "id,title,description,creationDate,priority,status";
    private final Path file;


    TaskStore(Path file) { this.file = file; }

    List<Task> load() throws IOException {
        List<Task> tasks = new ArrayList<>();
        if (!Files.exists(file)) return tasks;
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line = reader.readLine();
            if (line == null) return tasks;
            if (!HEADER.equals(line)) throw new IOException("Տվյալների ֆայլի վերնագիրը սխալ է։");
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) continue;
                try {
                    List<String> c = parseCsv(line);
                    if (c.size() != 6) throw new IllegalArgumentException("Սյունակների քանակը սխալ է");
                    tasks.add(new Task(UUID.fromString(c.get(0)), c.get(1), c.get(2),
                            java.time.LocalDate.parse(c.get(3)), Priority.valueOf(c.get(4)), TaskStatus.valueOf(c.get(5))));
                } catch (RuntimeException ex) {
                    throw new IOException("Տվյալների ֆայլի " + lineNumber + "-րդ տողը անվավեր է։", ex);
                }
            }
        }
        return tasks;
    }

    void save(List<Task> tasks) throws IOException {
        Path parent = file.toAbsolutePath().getParent();
        if (parent != null) Files.createDirectories(parent);
        try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            writer.write(HEADER);
            writer.newLine();
            for (Task task : tasks) {
                writer.write(csv(task.getId().toString())); writer.write(',');
                writer.write(csv(task.getTitle())); writer.write(',');
                writer.write(csv(task.getDescription())); writer.write(',');
                writer.write(csv(task.getCreationDate().toString())); writer.write(',');
                writer.write(csv(task.getPriority().name())); writer.write(',');
                writer.write(csv(task.getStatus().name())); writer.newLine();
            }
        }
    }

    private static String csv(String value) { return "\"" + value.replace("\"", "\"\"") + "\""; }

    private static List<String> parseCsv(String line) {
        List<String> values = new ArrayList<>();
        StringBuilder value = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (quoted && ch == '"' && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                value.append('"'); i++;
            } else if (ch == '"') quoted = !quoted;
            else if (ch == ',' && !quoted) { values.add(value.toString()); value.setLength(0); }
            else value.append(ch);
        }
        if (quoted) throw new IllegalArgumentException("Չփակված չակերտ");
        values.add(value.toString());
        return values;
    }
}
