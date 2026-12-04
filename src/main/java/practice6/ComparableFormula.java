package practice6;

public abstract class ComparableFormula implements Comparable<ComparableFormula>, Formula {
    public abstract double calculate();
    public abstract boolean validate();

    @Override
    public int compareTo(ComparableFormula o) {
        return Double.compare(calculate(), o.calculate());
    }
}
