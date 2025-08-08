package fan;

// Define enum
enum SpeedLevel {
    LOW, MEDIUM, HIGH;
}

public class Fan {
    String brand;
    SpeedLevel speed;
    boolean isOn;

    // Constructor
    public Fan(String brand, SpeedLevel speed, boolean isOn) {
        this.brand = brand;
        this.speed = speed;
        this.isOn = isOn;
    }

    // Method to increase speed
    public void increaseSpeed() {
        if (speed == SpeedLevel.LOW) {
            speed = SpeedLevel.MEDIUM;
        } else if (speed == SpeedLevel.MEDIUM) {
            speed = SpeedLevel.HIGH;
        } else {
            System.out.println("Fan is already at HIGH speed.");
        }
    }

    // Method to decrease speed
    public void decreaseSpeed() {
        if (speed == SpeedLevel.HIGH) {
            speed = SpeedLevel.MEDIUM;
        } else if (speed == SpeedLevel.MEDIUM) {
            speed = SpeedLevel.LOW;
        } else {
            System.out.println("Fan is already at LOW speed.");
        }
    }

    // Display fan details
    public void displayDetails() {
        System.out.println("Fan Brand: " + brand);
        System.out.println("Fan Speed: " + speed);
        System.out.println("Is Fan On? " + (isOn ? "Yes" : "No"));
    }
}
