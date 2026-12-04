
/**
 * Write a description of class BankDriver here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankDriver
{
    // instance variables - replace the example below with your own
  public static void main(String args[]){
      // create BankAccount objects
      BankAccount acc1 = new BankAccount("kyle", 250, 0);
       BankAccount acc2 = new BankAccount();
       
      
       
      if (!acc1.withdraw(10)){
          System.out.println("Transaction failed");
      
        }
      
      if (!acc2.withdraw(250.0)){
          System.out.println("Transaction failed");
          System.out.println(" only " + acc2.balanceTest());
      }
      //acc1.appInterest(4.1, 12);
      System.out.println(acc1);
      
  }
  
  }

