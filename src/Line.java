import java.util.Objects;

class Line implements Cloneable {
    Point start, end;

    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Line line = (Line) o;

        return Objects.equals(start, line.start) &&
                Objects.equals(end, line.end);
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end);
    }

    @Override
    public Line clone() {
        try {
            Line clonedLine = (Line) super.clone();

            if (this.start != null) {
                clonedLine.start = this.start.clone();
            }
            if (this.end != null) {
                clonedLine.end = this.end.clone();
            }

            return clonedLine;

        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    @Override
    public String toString() {
        return "Line[" + start + " -> " + end + "]";
    }
}