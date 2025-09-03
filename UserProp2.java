import java.util.Scanner;

public class UserProp2 {
  public static void main(String[] args){

    // AIM -> ASK USER FOR THEIR AGE, PHONE NUMBER, NUMBER OF HANDS
    //     -> STORE ALL IN AN ARRAY

    Scanner scanner = new Scanner(System.in);

    int age;
    int phone_number;
    int num_of_hands;

    int[] userProp = new int[3];

    System.out.print("Enter your age: ");
    userProp[0] = scanner.nextInt();

    System.out.print("Type in your phone number: ");
    userProp[1] = scanner.nextInt();

    System.out.print("How many hands do you have: ");
    userProp[2] = scanner.nextInt();

//    for(int userProps : userProp){
//      System.out.println(userProps);
//    }

//    System.out.println("User is " + userProp[0] + " year old");
//    System.out.println("User phone_number is " + userProp[1]);
//    System.out.println("User has " + userProp[2] + " hands");
  }
}
















