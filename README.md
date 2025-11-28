import java.util.Scanner;

public class SimpleMedicineReminder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String medName;
        String medTime;
        String dosage;

        System.out.println("----- Medicine Reminder -----");

        // Take inputs
        System.out.print("Enter Medicine Name: ");
        medName = sc.nextLine();

        System.out.print("Enter Time to take (HH:MM): ");
        medTime = sc.nextLine();

        System.out.print("Enter Dosage (ex: 1 tablet): ");
        dosage = sc.nextLine();

        System.out.println("\nYour Reminder is Set!\n");

        // Show reminder details
        System.out.println("Medicine Name : " + medName);
        System.out.println("Take at       : " + medTime);
        System.out.println("Dosage        : " + dosage);

        System.out.println("-----------------------------");

        // Check reminder
        System.out.print("\nEnter current time to check reminder (HH:MM): ");
        String current = sc.nextLine();

        if (current.equals(medTime)) {
            System.out.println("\n⏰ REMINDER ALERT!");
            System.out.println("Time to take your medicine: " + medName);
            System.out.println("Dosage: " + dosage);
        } else {
            System.out.println("\nNo reminder at this time.");
        }

        sc.close();
    }
}
