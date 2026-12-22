public class LockerRoom {

    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Invalid capacity");
        }

        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count >= lockers.length) {
            throw new IllegalArgumentException("Locker room is full");
        }

        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public int put(Student student) {
        if (student == null) {
            return -1;
        }

        if (where(student.getName()) != null) {
            return -1;
        }

        Locker best = null;

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];

            if (locker.isFree() && locker.getSize() >= student.getBagSize()) {
                if (best == null
                        || locker.getSize() < best.getSize()
                        || (locker.getSize() == best.getSize()
                        && locker.getNumber() < best.getNumber())) {
                    best = locker;
                }
            }
        }

        if (best == null) {
            return -1;
        }

        best.put(student);
        return best.getNumber();
    }

    public Student take(String name) {
        Locker locker = where(name);

        if (locker == null) {
            return null;
        }

        return locker.take();
    }

    public Locker where(String name) {
        if (name == null) {
            return null;
        }

        for (int i = 0; i < count; i++) {
            Student owner = lockers[i].getOwner();

            if (owner != null && owner.getName().equals(name)) {
                return lockers[i];
            }
        }

        return null;
    }

    public int getCount() {
        return count;
    }

    public Locker getLockerAt(int index) {
        if (index < 0 || index >= count) {
            return null;
        }

        return lockers[index];
    }

    public String report() {
        StringBuilder result = new StringBuilder();

        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];

            result.append("Locker ")
                    .append(locker.getNumber())
                    .append(": ");

            if (locker.isFree()) {
                result.append("Free (")
                        .append(locker.getSize())
                        .append(" l)\n");

                freeVolume += locker.getSize();
            } else {
                Student owner = locker.getOwner();

                result.append("Occupied by ")
                        .append(owner.getName())
                        .append(" (bag: ")
                        .append(owner.getBagSize())
                        .append(" l, empty: ")
                        .append(locker.getEmptySpace())
                        .append(" l)\n");

                occupiedCount++;
                occupiedVolume += locker.getSize();
                bagVolume += owner.getBagSize();
                emptyVolume += locker.getEmptySpace();
            }
        }

        result.append("\nOccupied lockers: ")
                .append(occupiedCount)
                .append("/")
                .append(count);

        result.append("\nFree volume: ")
                .append(freeVolume)
                .append(" l");

        result.append("\nOccupied volume: ")
                .append(occupiedVolume)
                .append(" l (bags ")
                .append(bagVolume)
                .append(" l, empty ")
                .append(emptyVolume)
                .append(" l)");

        return result.toString();
    }
}

