// Task 5: tests. Run: java Tests
public class Tests {
    static int number = 0;
    static int passed = 0;

    // puts a student and returns the text that the program would print
    static String putText(LockerRoom room, String name, int bag) {
        try {
            Student student = new Student(name, bag);
            Locker l = room.put(student);
            return name + " -> locker " + l.getNumber() + " (" + l.getSize() + " l)";
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    static String takeText(LockerRoom room, String name) {
        try {
            Locker l = room.take(name);
            return name + " took the bag from locker " + l.getNumber();
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    static String whereText(LockerRoom room, String name) {
        Locker l = room.findByName(name);
        if (l == null) {
            return "Error: " + name + " has no locker";
        }
        return name + ": locker " + l.getNumber();
    }

    static void check(String input, String expected, String actual) {
        number++;
        String result = "FAIL";
        if (expected.equals(actual)) {
            result = "PASS";
            passed++;
        }
        System.out.println(number + " | " + input + " | " + expected + " | " + actual + " | " + result);
    }

    public static void main(String[] args) {
        System.out.println("# | Input | Expected | Actual | Result");

        // lockers: 10, 20, 20, 30, 50, 80
        LockerRoom room = Main.makeRoom();

        // normal cases
        check("put Aliya 15", "Aliya -> locker 2 (20 l)", putText(room, "Aliya", 15));
        check("put Sara 18", "Sara -> locker 3 (20 l)", putText(room, "Sara", 18));
        check("take Aliya", "Aliya took the bag from locker 2", takeText(room, "Aliya"));
        check("where Sara", "Sara: locker 3", whereText(room, "Sara"));

        // edge cases
        check("put Dias 30 (exactly fills)", "Dias -> locker 4 (30 l)", putText(room, "Dias", 30));
        check("put Min 1", "Min -> locker 1 (10 l)", putText(room, "Min", 1));
        check("put Big 80", "Big -> locker 6 (80 l)", putText(room, "Big", 80));

        // wrong input
        check("put Erlan 120", "Error: a bag must have 1-100 l", putText(room, "Erlan", 120));
        check("put Timur 0", "Error: a bag must have 1-100 l", putText(room, "Timur", 0));
        check("put Sara 5 (second locker)", "Error: Sara already has a locker", putText(room, "Sara", 5));
        check("put Max 100", "Error: no free locker for Max", putText(room, "Max", 100));
        check("take Bob", "Error: Bob has no locker", takeText(room, "Bob"));
        check("where Bob", "Error: Bob has no locker", whereText(room, "Bob"));

        String text;
        try {
            Main.toNumber("abc");
            text = "no error";
        } catch (IllegalArgumentException e) {
            text = "Error: " + e.getMessage();
        }
        check("put Bob abc", "Error: abc is not a number", text);

        try {
            LockerRoom small = new LockerRoom(1);
            small.addLocker(0);
            text = "no error";
        } catch (IllegalArgumentException e) {
            text = "Error: " + e.getMessage();
        }
        check("lockers 0", "Error: a locker size must be 1-100", text);

        // Task 3: Carol is refused after Alice leaves
        LockerRoom two = new LockerRoom(2);
        two.addLocker(10);
        two.addLocker(20);
        putText(two, "Alice", 5);
        putText(two, "Bob", 10);
        takeText(two, "Alice");
        check("Task 3: put Carol 20", "Error: no free locker for Carol", putText(two, "Carol", 20));

        System.out.println(passed + " of " + number + " tests passed");
    }
}
