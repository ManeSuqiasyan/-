import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

/** Առաջադրանքի տվյալները։ */
public final class Task {
    private final UUID id;
    private String title;
    private String description;
    private final LocalDate creationDate;
    private Priority priority;
    private TaskStatus status;

    public Task(String title, String description, LocalDate creationDate,
                Priority priority, TaskStatus status) {
        this(UUID.randomUUID(), title, description, creationDate, priority, status);
    }

    Task(UUID id, String title, String description, LocalDate creationDate,
         Priority priority, TaskStatus status) {
        this.id = Objects.requireNonNull(id, "id");
        setTitle(title);
        setDescription(description);
        this.creationDate = Objects.requireNonNull(creationDate, "Ստեղծման ամսաթիվը պարտադիր է։");
        this.priority = Objects.requireNonNull(priority, "Առաջնահերթությունը պարտադիր է։");
        this.status = Objects.requireNonNull(status, "Կարգավիճակը պարտադիր է։");
    }

    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDate getCreationDate() { return creationDate; }
    public Priority getPriority() { return priority; }
    public TaskStatus getStatus() { return status; }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) throw new IllegalArgumentException("Անվանումը չի կարող դատարկ լինել։");
        String value = title.trim();
        if (value.indexOf('\n') >= 0 || value.indexOf('\r') >= 0) throw new IllegalArgumentException("Անվանումը չի կարող պարունակել նոր տող։");
        this.title = value;
    }

    public void setDescription(String description) {
        if (description == null) throw new IllegalArgumentException("Նկարագրությունը չի կարող բացակայել։");
        if (description.indexOf('\n') >= 0 || description.indexOf('\r') >= 0) throw new IllegalArgumentException("Նկարագրությունը չի կարող պարունակել նոր տող։");
        this.description = description.trim();
    }

    public void setPriority(Priority priority) {
        this.priority = Objects.requireNonNull(priority, "Առաջնահերթությունը պարտադիր է։");
    }

    public void setStatus(TaskStatus status) {
        this.status = Objects.requireNonNull(status, "Կարգավիճակը պարտադիր է։");
    }
}
