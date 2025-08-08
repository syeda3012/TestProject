package fan;
import java.util.ArrayList;
import java.util.Scanner;

public class FanDemo {
    public static void main (String[] args){
        boolean outerRunning = true;
        ArrayList<Fan> fanArrayList = new ArrayList<>();

        for(int i = 1; i <= 100; i++){
            fanArrayList.add(new Fan());
        }

        System.out.println("Fan list size: " + fanArrayList());
        Scanner sc = new Scanner(System.in);
        while(outerRunning){
            System.out.println("\nselect fan number to operate(1 to 180");
            int fanNumber = sc.nextInt();

            if(fanNumber < 1 || fanNumber > 180){
                System.out.println("invalid fan number try again");
                continue;
            }
             int index = fanNumber-1;
            Fan cFan = fanArrayList.get(index);
            boolean running = true;
            while(running){
                System.out.println("\n congrats now fan is running:  "+ fanNumber + "can be opertated  \n");
                System.out.println("please select any one option: ");
                System.out.println("1.switch on the fan");
                System.out.println("2.switch off the fan");
                System.out.println("3.increase the fan speed");
                System.out.println("4.decrease the fan speed");
                System.out.println("5.exit fan operation");
                System.out.println("6.number of fans switched on");
                System.out.println("7.number of fans switched off");
                System.out.println("8.please select your option");
                int choice = sc.nextInt();

                switch(choice){
                    case 1 ->{
                        if(!cFan.isSwitchedOn()){
                            cFan.switchOnFan();
                            System.out.println("Fan is now on");
                        }
                        else{
                            System.out.println("fan is already switched on");
                        }
                    }
                    case 2 -> {
                        if(cFan.is)
                    }

                }
            }
        }


    }

}
