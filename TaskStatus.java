/** Հնարավոր առաջադրանքի կարգավիճակները։ */
public enum TaskStatus {
    OPEN("Բաց է"),
    IN_PROGRESS("Ընթացքի մեջ է"),
    COMPLETED("Կատարված է");

    private final String label;

    TaskStatus(String label) { this.label = label; }

    public String getLabel() { return label; }
}
