// need to import date class and time period class
import java.time.LocalDate; 
import java.time.Period;

public class AgeCalculation {
    public static void main(String[] args) {
        // Define the birth date
        LocalDate birthDate = LocalDate.of(1990, 5, 15); // Example: May 15, 1990
        
        // Get the current date
        LocalDate currentDate = LocalDate.now();
        
        // Calculate the period between the birth date and current date
        Period age = Period.between(birthDate, currentDate);
        
        // Extract years, months, and days from the period
        int years = age.getYears();
        int months = age.getMonths();
        int days = age.getDays();
        
        // Print the age in years, months, and days
        System.out.println("Age: " + years + " years, " + months + " months, and " + days + " days.");
    }
}