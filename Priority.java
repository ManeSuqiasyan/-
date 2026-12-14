/** Առաջադրանքի առաջնահերթությունը։ */
public enum Priority {
    LOW("Ցածր"), MEDIUM("Միջին"), HIGH("Բարձր");

    private final String label;

    Priority(String label) { this.label = label; }

    public String getLabel() { return label; }
}
