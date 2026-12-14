import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

/** Առաջադրանքների CRUD, որոնման, ֆիլտրացման և ավտոմատ պահպանման ծառայություն։ */
public final class TaskManager {
    private final TaskStore store;
    private final List<Task> tasks;

    public TaskManager(Path storageFile) throws IOException {
        store = new TaskStore(Objects.requireNonNull(storageFile, "Ֆայլի ուղին պարտադիր է։"));
        tasks = store.load();
    }

    public synchronized Task add(String title, String description, LocalDate creationDate,
                                 Priority priority, TaskStatus status) throws IOException {
        Task task = new Task(title, description, creationDate, priority, status);
        tasks.add(task);
        persist();
        return task;
    }

    public synchronized void update(UUID id, String title, String description,
                                    Priority priority, TaskStatus status) throws IOException {
        Task task = require(id);
        // Validate all inputs before changing the existing task.
        Task validated = new Task(id, title, description, task.getCreationDate(), priority, status);
        task.setTitle(validated.getTitle());
        task.setDescription(validated.getDescription());
        task.setPriority(validated.getPriority());
        task.setStatus(validated.getStatus());
        persist();
    }

    public synchronized void changeStatus(UUID id, TaskStatus status) throws IOException {
        require(id).setStatus(Objects.requireNonNull(status, "Կարգավիճակը պարտադիր է։"));
        persist();
    }

    public synchronized void delete(UUID id) throws IOException {
        tasks.remove(require(id));
        persist();
    }

    public synchronized List<Task> list() { return snapshot(tasks); }

    public synchronized List<Task> searchByTitle(String query) {
        String needle = query == null ? "" : query.trim().toLowerCase(java.util.Locale.ROOT);
        return snapshot(tasks.stream().filter(t -> t.getTitle().toLowerCase(java.util.Locale.ROOT).contains(needle)).collect(Collectors.toList()));
    }

    public synchronized List<Task> filter(TaskStatus status, Priority priority) {
        return snapshot(tasks.stream()
                .filter(t -> status == null || t.getStatus() == status)
                .filter(t -> priority == null || t.getPriority() == priority)
                .collect(Collectors.toList()));
    }

    private Task require(UUID id) {
        Objects.requireNonNull(id, "Առաջադրանքի նույնացուցիչը պարտադիր է։");
        return tasks.stream().filter(t -> t.getId().equals(id)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Առաջադրանքը չի գտնվել։"));
    }

    private List<Task> snapshot(List<Task> source) {
        List<Task> copy = new ArrayList<>(source);
        copy.sort(Comparator.comparing(Task::getCreationDate).thenComparing(Task::getTitle, String.CASE_INSENSITIVE_ORDER));
        return java.util.Collections.unmodifiableList(copy);
    }

    private void persist() throws IOException { store.save(tasks); }
}
