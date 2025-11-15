package TempratureConvertor;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        //Temprature Convertor Program

        double temperature;
        double newTemperature;
        String unit;

        System.out.println("\n.....Temprature Conversion Program.....\n");

        System.out.print("Enter the temperature : ");
        temperature = input.nextDouble();
        System.out.print("Convert to Celsius or Fahrenheit(C or F) ? : ");
        unit = input.next().toUpperCase();

       newTemperature = (unit.equals("C")) ? (temperature-32)*5/9 : (temperature *9/5) +32;

        System.out.printf("\n%.1f°%s\n",newTemperature,unit);


    }
}
