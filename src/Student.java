public class Student {

    private String name;
    private int bagSize;

    public Student(String name, int bagSize) {
        setName(name);
        setBagSize(bagSize);
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid student name");
        }
        this.name = name;
    }

    public void setBagSize(int size) {
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("A bag must have 1-100 l");
        }
        this.bagSize = size;
    }
}
