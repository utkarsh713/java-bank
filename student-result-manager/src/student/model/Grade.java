package student.model;

/** Letter grade worked out from a percentage. */
public enum Grade {
    A_PLUS("A+"), A("A"), B("B"), C("C"), D("D"), F("F");

    private final String label;

    Grade(String label) {
        this.label = label;
    }

    public static Grade fromPercentage(double percentage) {
        if (percentage >= 90) return A_PLUS;
        if (percentage >= 80) return A;
        if (percentage >= 70) return B;
        if (percentage >= 60) return C;
        if (percentage >= 50) return D;
        return F;
    }

    @Override
    public String toString() {
        return label;
    }
}
