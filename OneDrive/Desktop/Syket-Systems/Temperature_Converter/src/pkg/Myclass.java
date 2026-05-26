package pkg;
import java.util.*;
public class Myclass {
        public static void main(String[] args) {
			 Scanner scan = new Scanner(System.in);
			 

		        System.out.println("Temperature Converter");
		        System.out.println("1. Celsius to Fahrenheit");
		        System.out.println("2. Fahrenheit to Celsius");
		        
		        System.out.println("Select option 🙏");
		        
		        int choose = scan.nextInt();
		        System.out.print("Enter temperature value: ");
		        double temp = scan.nextDouble();
		        
		        if(choose==1) {
		        	double result = CelsiusToFahrenheit(temp);
		        	System.out.println( temp + " Celsius = " +
                result + " Fahrenheit");
		        }
		        
		        else if(choose==2) {
		        	double result =FahrenheitTOCelsius(temp); 
		        	System.out.println(  temp + " Fahrenheit = " +
                result + " Celsius");
		        }else {
		        	System.out.println("Invalid choose");
		        	
		        }scan.close();
		        
		}

		private static double FahrenheitTOCelsius(double temp) {
			
			
			
			return (temp - 32) * 5 / 9;
		}

		private static double CelsiusToFahrenheit(double temp) {
			// TODO Auto-generated method stub
			return (temp * 9 / 5) + 32;
		}
}
