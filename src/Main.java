import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        double weight;
        double newWeight;
        int choice;

        System.out.println("Weight conversation program");
        System.out.println("1 : convert lbs to kgs");
        System.out.println("2 : convert kgs to lbs");

        System.out.print("choose an option: ");
        choice = scanner.nextInt();

        if (choice == 1){
            System.out.print("Enter Weight in lbs: ");
            weight = scanner.nextDouble();
            newWeight = weight * 0.45;
            System.out.printf("The new weight in kgs: %.2f",newWeight);
        }
        else if(choice == 2){
            System.out.print("Enter Weight in Kgs: ");
            weight = scanner.nextDouble();
            newWeight =  weight * 2.20;
            System.out.printf("The New weight in lbs: %.2f",newWeight);
        }
        else {
            System.out.println("That  is not valid choice");
        }
        scanner.close();
    }
}