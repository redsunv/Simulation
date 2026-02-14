package coordinates;

public class Coordinates {
    private final int x;
    private final int y;
    public static final int MIN_SIZE = 0;
    public static final int MAX_SIZE = 15;


    public Coordinates(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Coordinates shift(CoordinatesShift shift) {
        return new Coordinates(x + shift.shiftX, y + shift.shiftY);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean canShift(CoordinatesShift shift) {
        int newX = x + shift.shiftX;
        int newY = y + shift.shiftY;


        if (newX < MIN_SIZE || newX >= MAX_SIZE) {
            return false;
        }
        return newY >= MIN_SIZE && newY < MAX_SIZE;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass())
            return false;

        Coordinates that = (Coordinates) o;
        return x == that.x && y == that.y;
    }

    @Override
    public int hashCode() {
        int result = x;
        result = 31 * result + y;
        return result;
    }
}