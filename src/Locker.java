public class Locker {

    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1 || number > 100) {
            throw new IllegalArgumentException("Locker number must be 1-100");
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("A locker size must be 1-100");
        }

        this.number = number;
        this.size = size;
        this.owner = null;
    }

    public boolean isFree() {
        return owner == null;
    }

    public boolean put(Student student) {
        if (student == null || !isFree()) {
            return false;
        }

        if (student.getBagSize() > size) {
            return false;
        }

        owner = student;
        return true;
    }

    public Student take() {
        Student student = owner;
        owner = null;
        return student;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }

        return size - owner.getBagSize();
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }
}