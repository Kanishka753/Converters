import java.util.Scanner;

public class weightConvertorMain {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        //Weight Conversion Program

        double Weight;
        double NewWeight;
        int choice;

        System.out.println("\n.....Weight Conversion Program.....\n");

        System.out.println("1-->Convert lbs to kgs");
        System.out.println("2-->Convert kgs to lbs");
        System.out.print("Choose an Option : ");
        choice = input.nextInt();

        if(choice==1){
            System.out.print("\nEnter The Weight in lbs : ");
            Weight =input.nextDouble();
            NewWeight = Weight * 0.453592;
            System.out.printf("The New Weight in kgs : %.2f\n",NewWeight);
        }
        else if(choice==2){
            System.out.print("\nEnter The Weight in kgs : ");
            Weight =input.nextDouble();
            NewWeight = Weight * 2.20462;
            System.out.printf("The New Weight in lbs : %.2f\n",NewWeight);
        }
        else{
            System.out.println("\n...Invalid Option !...\n");
        }


    }
}
