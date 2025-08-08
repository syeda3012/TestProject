package fan;

public class Fandetails {
    public static void main(String[] args) {
        Fan myFan = new Fan("Havells", SpeedLevel.LOW, true);

        myFan.displayDetails();

        System.out.println("\nIncreasing speed...");
        myFan.increaseSpeed();
        myFan.displayDetails();

        System.out.println("\nIncreasing speed again...");
        myFan.increaseSpeed();
        myFan.displayDetails();

        System.out.println("\nTrying to increase speed at HIGH...");
        myFan.increaseSpeed();

        System.out.println("\nDecreasing speed...");
        myFan.decreaseSpeed();
        myFan.displayDetails();
    }
}
