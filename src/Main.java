
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        LockerRoom room = new LockerRoom(6);

        room.addLocker(10);
        room.addLocker(20);
        room.addLocker(20);
        room.addLocker(30);
        room.addLocker(50);
        room.addLocker(80);

        System.out.println("=== LOCKER ROOM ===");
        System.out.println(room.report());

        System.out.println("\nCommands:");
        System.out.println("put name size");
        System.out.println("take name");
        System.out.println("where name");
        System.out.println("status");
        System.out.println("report");
        System.out.println("barcode 123456");
        System.out.println("exit");

        while (true) {

            System.out.print("\nEnter command: ");
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                System.out.println("Error: Empty command");
                continue;
            }

            String[] parts = line.split("\\s+");

            try {

                switch (parts[0].toLowerCase()) {

                    case "put":

                        if (parts.length != 3) {
                            System.out.println("Error: Use put name size");
                            break;
                        }

                        int size = Integer.parseInt(parts[2]);

                        Student student = new Student(parts[1], size);

                        int lockerNumber = room.put(student);

                        if (lockerNumber == -1) {
                            System.out.println("Error: No suitable locker available");
                        } else {
                            System.out.println("Student " + parts[1]
                                    + " assigned to locker " + lockerNumber);
                        }

                        break;

                    case "take":

                        if (parts.length != 2) {
                            System.out.println("Error: Use take name");
                            break;
                        }

                        Student removed = room.take(parts[1]);

                        if (removed == null) {
                            System.out.println("Error: Student not found");
                        } else {
                            System.out.println(parts[1] + " took their bag");
                        }

                        break;

                    case "where":

                        if (parts.length != 2) {
                            System.out.println("Error: Use where name");
                            break;
                        }

                        Locker found = room.where(parts[1]);

                        if (found == null) {
                            System.out.println("Student not found");
                        } else {
                            System.out.println(parts[1] + " uses locker "
                                    + found.getNumber());
                        }

                        break;

                    case "status":

                    case "report":

                        if (parts.length != 1) {
                            System.out.println("Error: Invalid command");
                            break;
                        }

                        System.out.println(room.report());
                        break;

                    case "barcode":

                        if (parts.length != 2
                                || !parts[1].matches("[0-9]{6}")) {
                            System.out.println("Error: Barcode must contain 6 digits");
                            break;
                        }

                        runBarcode(parts[1]);

                        break;

                    case "exit":

                        System.out.println("Program finished");
                        scanner.close();
                        return;

                    default:

                        System.out.println("Error: Unknown command");
                }

            } catch (NumberFormatException e) {

                System.out.println("Error: Size must be a number");

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public static void runBarcode(String barcode) {

        LockerRoom room = new LockerRoom(6);

        room.addLocker(10);
        room.addLocker(20);
        room.addLocker(20);
        room.addLocker(30);
        room.addLocker(50);
        room.addLocker(80);

        System.out.println("\n=== BARCODE TASK ===");

        for (int i = 0; i < 6; i++) {

            int digit = Character.getNumericValue(barcode.charAt(i));
            int bagSize = (digit + 1) * 5;

            Student student = new Student("S" + (i + 1), bagSize);

            int result = room.put(student);

            if (result == -1) {
                System.out.println(student.getName() + " (" + bagSize
                        + " l): not assigned");
            } else {
                System.out.println(student.getName() + " (" + bagSize
                        + " l): locker " + result);
            }
        }

        room.take("S2");
        room.take("S5");

        System.out.println("\nS2 and S5 took their bags.");

        Student s7 = new Student("S7", 40);
        Student s8 = new Student("S8", 15);

        System.out.println("S7: locker " + room.put(s7));
        System.out.println("S8: locker " + room.put(s8));

        System.out.println("\nFinal report:");
        System.out.println(room.report());
    }
}
