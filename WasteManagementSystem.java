
import java.util.Scanner;

public class WasteManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("Waste Management System");

            System.out.print("Enter Customer ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Waste Type: ");
            String type = sc.nextLine();

            System.out.print("Enter Weight: ");
            double weight = Double.parseDouble(sc.nextLine());

            System.out.print("Enter Quality Score: ");
            double quality = Double.parseDouble(sc.nextLine());

            System.out.print("Enter Deposit Rate: ");
            double rate = Double.parseDouble(sc.nextLine());

            DepositRewardProcessor p =
                new DepositRewardProcessor(
                    id, type, weight, quality, rate
                );

            double r = p.process();

            System.out.println("\nWaste processed successfully!");
            System.out.println("Your Reward: " + r);

            p.showReceipt();

        }
        catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers!");
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Unexpected error!");
        }
        finally {
            System.out.println("\nThank you!");
            sc.close();
        }
    }
}
