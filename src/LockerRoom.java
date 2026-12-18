public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity){
        if (capacity < 1){
            throw new IllegalArgumentException("capacity must be 1 or more");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size){
        if (count == lockers.length){
            throw new IllegalArgumentException("the locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    // there are i will do few checkers for 2 and 3 rules

    public Locker put(Student student){
        if (findByName(student.getName()) != null){
            throw new IllegalArgumentException(student.getName() + " already has a locker");
        }
        Locker best = null;
        for (int i = 0; i < count; i++){
            Locker l = lockers[i];
            if (l.isFree() && l.getSize() >= student.getBagSize()){
                if (best == null || l.getSize() < best.getSize()){
                    best = l;
                }
            }
        }
        if(best == null){
            throw new IllegalArgumentException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    public Locker take(String name){
        Locker l = findByName(name);
        if (l == null){
            throw new IllegalArgumentException(name + " has no locker");
        }
        l.take();
        return l;
    }

    // other methods

    public Locker findByName(String name){
        for(int i = 0; i < count; i++){
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)){
                return lockers[i];
            }
        }
        return null;
    }

    public Locker getLocker(int index){
        return lockers[index];
    }

    public int getCount(){
        return count;
    }

    public int countOccupied() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                result++;
            }
        }
        return result;
    }

    public int getFreeVolume() {
        int sum = 0;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree()) {
                sum = sum + lockers[i].getSize();
            }
        }
        return sum;
    }

    public int getOccupiedVolume() {
        int sum = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                sum = sum + lockers[i].getSize();
            }
        }
        return sum;
    }

    public int getBagsVolume() {
        int sum = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                sum = sum + lockers[i].getOwner().getBagSize();
            }
        }
        return sum;
    }
}