import java.util.Scanner;
public class bank {
     public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        double bal =1000;
        int choice;

        while(true){

        System.out.println("Welcome to our bank");
        System.out.println("Press 1 for Deposit");
        System.out.println("Press 2 for Withdraw");
        System.out.println("Press 3 for current balance");
        System.out.println("Press 4 for Exit");
        System.out.print("Please enter your choice : ");

        choice=sc.nextInt();

        switch(choice){
            case 1:
            
                System.out.print("Enter the deposit amount : ");
                double deposit =sc.nextDouble();
                bal=bal+deposit;
                System.out.println("Your amt deposited successfully  ");
                System.out.println("your current balance"+ bal);
                break;

                case 2:

                System.out.print("Enter the withdrawal amount : ");
                double Withdraw =sc.nextDouble();
                if(Withdraw <= bal){
                    bal=bal-Withdraw;
                    System.out.println("Amout withrawal successfully  ");
                }
                else {
                    System.out.println("Insufficient balance please enter a valid amount");
                }

                System.out.println("Your current balance : "+bal);
                break;

                case 3:

                System.out.println("Your current balance is : " + bal);
                break;

                case 4:

                System.out.println("Thankyou for using our bank application");
                break;

                default:

                System.out.println("please enter a valid option");
                break;    
        }


        }

    }
    
}
