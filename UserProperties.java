import java.util.Scanner;

public class UserProperties {
  public static void main(String[] args){

    // AIM -> ASK USER FOR THEIR FULL - NAME , MONTH OF BIRTH AND MARRIAGE STATUS
    //     -> STORE ALL IN AN ARRAY

    Scanner scanner = new Scanner(System.in);

    String first_name;
    String last_name;
    String month_of_birth;
    String status;

    String[] userProp = new String[4];

    System.out.print("Enter your first name: ");
    userProp[0] = first_name = scanner.nextLine();

    System.out.print("Enter your last name: ");
    userProp[1] = last_name = scanner.nextLine();

    System.out.print("Enter your month fo birth: ");
    userProp[2] = month_of_birth = scanner.nextLine();

    System.out.print("Enter your marriage status (married or single): ");
    userProp[3] = status = scanner.nextLine();


//    for(String userProps : userProp){
//      System.out.println(userProps);
//    }
    scanner.close();
  }
}
