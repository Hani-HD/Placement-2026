import java.util.Scanner;

public class Main {

    enum AppState {
        MENU,
        LOG_FOOD,
        LOG_WORKOUT,
        VIEW_STATS,
        EXIT
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AppState state = AppState.MENU;

        while (state != AppState.EXIT) {
            switch (state) {
                case MENU -> state = showMenu(scanner);
                case LOG_FOOD -> state = logFood(scanner);
                case LOG_WORKOUT -> state = logWorkout(scanner);
                case VIEW_STATS -> state = viewStats(scanner);
            }
        }

        System.out.println("Goodbye. Placement 2026 loading... 🚀");
        scanner.close();
    }

    private static AppState showMenu(Scanner scanner) {
        System.out.println("\n=== Placement 2026 Tracker ===");
        System.out.println("1. Log Food");
        System.out.println("2. Log Workout");
        System.out.println("3. View Stats");
        System.out.println("4. Exit");

        int choice = getInt(scanner, "Choose: ");

        return switch (choice) {
            case 1 -> AppState.LOG_FOOD;
            case 2 -> AppState.LOG_WORKOUT;
            case 3 -> AppState.VIEW_STATS;
            case 4 -> AppState.EXIT;
            default -> {
                System.out.println("Invalid choice. Try again.");
                yield AppState.MENU;
            }
        };
    }

    private static AppState logFood(Scanner scanner) {
        System.out.println("\n--- Log Food ---");
        System.out.print("Enter food item: ");
        String item = scanner.nextLine();

        int calories = getInt(scanner, "Enter calories: ");
        int protein = getInt(scanner, "Enter protein (g): ");

        System.out.println("Saved: " + item + " | " + calories + " kcal | " + protein + "g protein ✅");
        System.out.println("Press Enter to return to menu...");
        scanner.nextLine();

        return AppState.MENU;
    }

    private static AppState logWorkout(Scanner scanner) {
        System.out.println("\n--- Log Workout ---");
        System.out.print("Enter workout name: ");
        String workout = scanner.nextLine();

        int minutes = getInt(scanner, "Minutes: ");

        System.out.println("Saved: " + workout + " | " + minutes + " mins ✅");
        System.out.println("Press Enter to return to menu...");
        scanner.nextLine();

        return AppState.MENU;
    }

    private static AppState viewStats(Scanner scanner) {
        System.out.println("\n--- Stats (placeholder for now) ---");
        System.out.println("Soon this will show weekly totals, protein averages, etc.");
        System.out.println("Press Enter to return to menu...");
        scanner.nextLine();

        return AppState.MENU;
    }

    private static int getInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
