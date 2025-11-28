import java.util.ArrayList;
import java.util.Scanner;

class Medicine {
    String name;
    String time;
    String dosage;

    Medicine(String name, String time, String dosage) {
        this.name = name;
        this.time = time;
        this.dosage = dosage;
    }

    public void display() {
        System.out.println("Medicine Name : " + name);
        System.out.println("Time to Take  : " + time);
        System.out.println("Dosage        : " + dosage);
        System.out.println("---------------------------------");
    }
}

public class MedicineReminder {
    static ArrayList<Medicine> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== MEDICINE REMINDER SYSTEM =====");
            System.out.println("1. Add Medicine Reminder");
            System.out.println("2. View All Reminders");
            System.out.println("3. Check Reminder (Simulation)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();
            sc.nextLine();     

            switch (ch) {
                case 1:
                    addMedicine();
                    break;

                case 2:
                    viewMedicines();
                    break;

                case 3:
                    checkReminder();
                    break;

                case 4:
                    System.out.println("Exiting… Stay Healthy!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // ADD MEDICINE
    static void addMedicine() {
        System.out.print("Enter Medicine Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Time (HH:MM): ");
        String time = sc.nextLine();

        System.out.print("Enter Dosage (ex: 1 tablet): ");
        String dosage = sc.nextLine();

        list.add(new Medicine(name, time, dosage));
        System.out.println("Reminder Added Successfully!");
    }

    // VIEW MEDICINES
    static void viewMedicines() {
        if (list.isEmpty()) {
            System.out.println("No reminders added.");
            return;
        }

        System.out.println("\n----- Your Medicine Reminders -----");
        for (Medicine m : list) {
            m.display();
        }
    }

    // SIMULATED REMINDER
    static void checkReminder() {
        System.out.print("Enter current time (HH:MM): ");
        String current = sc.nextLine();

        boolean found = false;

        for (Medicine m : list) {
            if (m.time.equals(current)) {
                System.out.println("\n⏰ REMINDER!");
                System.out.println("Time to take: " + m.name);
                System.out.println("Dosage: " + m.dosage);
                System.out.println("---------------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No reminders at this time.");
        }
    }
    }
