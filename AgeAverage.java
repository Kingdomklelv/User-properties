import java.util.Scanner;

public class AgeAverage {
  public static void main(String[] args){

    // AIM -> ASK USER FOR THEIR AGE AND NAME 5 TIMES, THEN PRINT OUT THE AVERAGE OF THEIR AGE GROUP
    //     -> STORE ALL IN AN ARRAY

    Scanner scanner = new Scanner(System.in);

    int num_of_times = 5;
    String name;
    int age;
    int average = 0;

    try{
      for(int i = 0; i < num_of_times; i++){
        System.out.print("Enter your name: ");
        name = scanner.nextLine();
      }
 
      for(int i = 0; i < num_of_times; i++){
        System.out.print("Enter you age: ");
        age = scanner.nextInt();
        average += age / 5;
      }
    }
    catch(Exception e){
      System.out.println("Something went wrong");
    }

    System.out.println(average);
  }
}