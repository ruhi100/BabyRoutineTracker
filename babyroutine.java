import java.util.ArrayList;
import java.util.Scanner;

class BabyActivity {
    String type;
    String time;
    String details;

    BabyActivity(String type, String time, String details) {
        this.type = type;
        this.time = time;
        this.details = details;
    }

    public String toString() {
        return "Activity: " + type +
               " | Time: " + time +
               " | Details: " + details;
    }
}

public class babyroutine {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<BabyActivity> activities = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n==================================");
            System.out.println("    BABY DAILY ROUTINE TRACKER");
            System.out.println("==================================");
            System.out.println("1. Add Feeding Record");
            System.out.println("2. Add Sleep Record");
            System.out.println("3. Add Diaper Change Record");
            System.out.println("4. Add Weight & Height Record");
            System.out.println("5. Add Daily Note");
            System.out.println("6. View All Records");
            System.out.println("7. Daily Summary");
            System.out.println("8. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addActivity("Feeding");
                    break;

                case 2:
                    addActivity("Sleep");
                    break;

                case 3:
                    addActivity("Diaper Change");
                    break;

                case 4:
                    addGrowthRecord();
                    break;

                case 5:
                    addActivity("Daily Note");
                    break;

                case 6:
                    viewRecords();
                    break;

                case 7:
                    dailySummary();
                    break;

                case 8:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);
    }

    static void addActivity(String type) {

        System.out.print("Enter Time: ");
        String time = sc.nextLine();

        System.out.print("Enter Details: ");
        String details = sc.nextLine();

        activities.add(new BabyActivity(type, time, details));

        System.out.println(type + " Record Added Successfully!");
    }

    static void addGrowthRecord() {

        System.out.print("Enter Time: ");
        String time = sc.nextLine();

        System.out.print("Enter Weight (kg): ");
        String weight = sc.nextLine();

        System.out.print("Enter Height (cm): ");
        String height = sc.nextLine();

        String details = "Weight: " + weight + " kg, Height: " + height + " cm";

        activities.add(new BabyActivity("Growth Record", time, details));

        System.out.println("Growth Record Added Successfully!");
    }

    static void viewRecords() {

        if (activities.isEmpty()) {
            System.out.println("No Records Found!");
            return;
        }

        System.out.println("\n===== ALL RECORDS =====");

        for (BabyActivity activity : activities) {
            System.out.println(activity);
        }
    }

    static void dailySummary() {

        int feeding = 0;
        int sleep = 0;
        int diaper = 0;
        int growth = 0;
        int notes = 0;

        for (BabyActivity activity : activities) {

            switch (activity.type) {

                case "Feeding":
                    feeding++;
                    break;

                case "Sleep":
                    sleep++;
                    break;

                case "Diaper Change":
                    diaper++;
                    break;

                case "Growth Record":
                    growth++;
                    break;

                case "Daily Note":
                    notes++;
                    break;
            }
        }

        System.out.println("\n===== DAILY SUMMARY =====");
        System.out.println("Feeding Records      : " + feeding);
        System.out.println("Sleep Records        : " + sleep);
        System.out.println("Diaper Changes       : " + diaper);
        System.out.println("Growth Records       : " + growth);
        System.out.println("Daily Notes          : " + notes);
        System.out.println("Total Activities     : " + activities.size());
    }
}