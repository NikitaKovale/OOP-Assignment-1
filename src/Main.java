import java.util.Scanner;

public class Main{

    static LockerRoom makeRoom(){
        LockerRoom room = new LockerRoom(6);
        room.addLocker(10);
        room.addLocker(20);
        room.addLocker(20);
        room.addLocker(30);
        room.addLocker(50);
        room.addLocker(80);
        return room;
    }

    static int toNumber(String text){
        try{
            return Integer.parseInt(text);
        } catch (NumberFormatException e){
            throw new IllegalArgumentException("Error: "+text + " is not a number");
        }
    }

    static void printLocker(Locker l, boolean withEmpty){
        String text = "Locker" + l.getNumber() + "(" + l.getSize() + "l): ";

        if (l.isFree()){
            text = text + "free";
        } else {
            text = text + l.getOwner().getName() + ", bag " + l.getOwner().getBagSize() + " l";
            if (withEmpty){
                text = text + ", empty " + l.getEmptySpace() + " l";
            }
        }
        System.out.println(text);
    }

    static void printLockers(LockerRoom room, boolean withEmpty){
        for (int i = 0; i < room.getCount(); i++){
            printLocker(room.getLocker(i), withEmpty);
        }
    }

    static void printReport(LockerRoom room){
        printLockers(room, true);
        int occupied = room.getOccupiedVolume();
        int bags = room.getBagsVolume();
        System.out.println("Occupied lockers: " + room.countOccupied() + " of " + room.getCount());
        System.out.println("Free volume: " + room.getFreeVolume() + " l");
        System.out.println("Occupied volume: " + occupied + " l (bags " + bags
                + " l, empty " + (occupied - bags) + " l)");
    }

    static void doPut(LockerRoom room, String name, int bag){
        Student student = new Student(name, bag);
        Locker l = room.put(student);
        System.out.println(name + " -> locker " + l.getNumber() + " (" + l.getSize() + " l)");
    }

    static void doTake(LockerRoom room, String name){
        Locker l = room.take(name);
        System.out.println(name + " took the bag from locker " + l.getNumber());
    }

    static void runBarcode(String code) {
        LockerRoom room = makeRoom();
        for (int i = 0; i < 6; i++) {
            int digit = code.charAt(i) - '0';
            try {
                doPut(room, "S" + (i + 1), (digit + 1) * 5);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        try {
            doTake(room, "S2");
            doTake(room, "S5");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            doPut(room, "S7", 40);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            doPut(room, "S8", 15);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        printReport(room);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LockerRoom room = makeRoom();
        System.out.println("Commands: lockers <sizes>, put <name> <bag>, take <name>, where <name>,");
        System.out.println("status, report, barcode <6 digits>, exit");

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.equals("")) {
                continue;
            }
            if (line.equals("exit")) {
                break;
            }
            String[] words = line.split(" ");

            try {
                if (words[0].equals("lockers")) {
                    if (words.length < 2) {
                        throw new IllegalArgumentException("write sizes after lockers");
                    }
                    room = new LockerRoom(words.length - 1);
                    for (int i = 1; i < words.length; i++) {
                        try {
                            room.addLocker(toNumber(words[i]));
                        } catch (IllegalArgumentException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                    printLockers(room, false);
                } else if (words[0].equals("put")) {
                    if (words.length != 3) {
                        throw new IllegalArgumentException("use: put <name> <bag>");
                    }
                    doPut(room, words[1], toNumber(words[2]));
                } else if (words[0].equals("take")) {
                    if (words.length != 2) {
                        throw new IllegalArgumentException("use: take <name>");
                    }
                    doTake(room, words[1]);
                } else if (words[0].equals("where")) {
                    if (words.length != 2) {
                        throw new IllegalArgumentException("use: where <name>");
                    }
                    Locker l = room.findByName(words[1]);
                    if (l == null) {
                        throw new IllegalArgumentException(words[1] + " has no locker");
                    }
                    System.out.println(words[1] + ": locker " + l.getNumber());
                } else if (words[0].equals("status")) {
                    printLockers(room, false);
                } else if (words[0].equals("report")) {
                    printReport(room);
                } else if (words[0].equals("barcode")) {
                    if (words.length != 2 || words[1].length() != 6) {
                        throw new IllegalArgumentException("barcode must have 6 digits");
                    }
                    toNumber(words[1]);
                    runBarcode(words[1]);
                } else {
                    System.out.println("Error: unknown command " + words[0]);
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}