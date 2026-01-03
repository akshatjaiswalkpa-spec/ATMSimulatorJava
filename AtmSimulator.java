import java.util.Scanner
class ATMSimulator{
    private double balance = 10000;
    private int pin = 1234;
    void startATM(){
        Scanner sc = new Scanner(System.in);
        int enteredPin= sc.nextInt();
        System.out.println("Enter your PIN:");
        if(enteredPin != pin){
            System.out.println("Incorrect PIN. Access Denied.");
            return;
        }
        int choice;
        do {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Current Balance: ₹"+ balance);
                break;
                case 2:
                    System.out.println("Enter deposit amount:₹");
                    double deposit= sc.nextDouble();
                    if(deposit>0) {
                        balance += deposit;
                        System.out.println("Amount deposited successfully");
                                             }
                     else            {
                        System.out.println("Invalid Amount.");
                     }  
                 break;
                case 3:
                    System.out.println("Enter withdrawal amount:₹");
                    double withdraw = sc.nextDouble();
                    if (withdraw>0 && withdraw <= balance)   {
                         blance -= withdraw;
                        System.out.println("Please collect your cash.");
                                                    }   
                    else {
                         System.out.println("Insufficient Balance.");
                        } 
                break;
                case 4:
                    System.out.println("Thank You for using ATM ");
                break;
                default:
                    System.out.println("Invalid Choice");

               }
           }while(choice != 4);
           sc.close();
    }   
    public static void main(String[] args)
    {
        ATMSimulator atm = new ATMSimulator();
        atm.startATM();
    }
}  
