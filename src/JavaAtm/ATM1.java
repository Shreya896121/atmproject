package JavaAtm;
import java.util.*;
import java.sql.*;
public class ATM1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n\t\t\t\t\t\tWelcome to ATM");
        System.out.println("******************************************************************************************************");
        System.out.println("Enter your account Number:");
        long account_number = sc.nextLong();
        System.out.println("Enter your pin code:");
        int pin = sc.nextInt();
        final String user1 = "root";
        final String password = "";
        final String url1 = "jdbc:mysql://localhost:3306/bank_account";
        final String c="yes";
        String c1;
        
        try{            
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn=DriverManager.getConnection(url1,user1,password); 
            do{
            String sql = "SELECT * FROM account_info WHERE Account_Number=? and Pin_code=?";
            PreparedStatement st = conn.prepareStatement(sql);                    
            st.setLong(1, account_number);
            st.setInt(2, pin);
            ResultSet resultSet = st.executeQuery();
            
            if(resultSet.next()){           
                double balance= resultSet.getDouble("Balance_Amount");   
                long phno=resultSet.getLong("Phone_Number");
                    System.out.println("****************************************************************************************************");
                    System.out.println("\t\t\t\t\t\t\tMenu");
                    System.out.println("****************************************************************************************************");
                    System.out.println(" 1.Deposit\n 2.Withdraw\n 3.Check Balance\n 4.Change Pin number\n 5.Change Phone Number\n 6.Exit");
                    System.out.println("****************************************************************************************************");
                    System.out.println("Enter your transaction choice:");
                    int tc = sc.nextInt();
                    switch (tc) {
                        case 1:
                            System.out.println("Enter amount to deposit:");
                            double da = sc.nextDouble();
                            double newBalance = balance + da;
                            String updateSql = "UPDATE account_info SET Balance_Amount = ? WHERE Account_Number = ?";
                            PreparedStatement updateSt = conn.prepareStatement(updateSql);
                            updateSt.setDouble(1, newBalance);
                            updateSt.setLong(2, account_number);
                            int rowsUpdated = updateSt.executeUpdate();
                            System.out.println("********************************************************************************************");
                            if (rowsUpdated > 0) {
                                System.out.println("Deposit Successful.");    
                                
                            } else {
                                System.out.println("\nDeposit failed.\nPlease try again!Thank you.");
                            }
                            updateSt.close();
                            break;
                        case 2:
                            System.out.println("Enter amount to withdraw:");
                            double wa = sc.nextDouble();
                            if (wa > balance) {
                                System.out.println("****************************************************************************************");
                                System.out.println("\nInsufficient balance.\nPlease check your balance and try again.");
                            } else {
                                double withdrawBalance = balance - wa;
                                String withdrawSql = "UPDATE account_info SET Balance_Amount = ? WHERE Account_Number = ?";
                                PreparedStatement updateWithDrawSt = conn.prepareStatement(withdrawSql);
                                updateWithDrawSt.setDouble(1, withdrawBalance);
                                updateWithDrawSt.setLong(2, account_number);
                                int updateWithdraw = updateWithDrawSt.executeUpdate();
                                System.out.println("****************************************************************************************");
                                if (updateWithdraw > 0) {
                                    System.out.println("Withdrawal Successful!");                                   
                                } else {
                                    System.out.println("Withdrawal failed.\nPlease try again!Thank you.");
                                }
                                updateWithDrawSt.close();
                                 break;
                            }
                        case 3:
                            System.out.println("\n************************************************************************************************");
                            System.out.println("\nYour current balance is Rs." + balance);
                            System.out.println("Thank you for using our service.Have a great day!");
                            break;
                        case 4:
                            System.out.println("Enter your new pin number:");
                            int newPin = sc.nextInt();
                            if(newPin==pin){
                                System.out.println("Enter a new pin:");
                                int p1=sc.nextInt();
                                 String updatePinSql = "UPDATE account_info SET Pin_code = ? WHERE Account_Number = ?";
                            PreparedStatement updatePinSt = conn.prepareStatement(updatePinSql);
                            updatePinSt.setInt(1, p1);
                            updatePinSt.setLong(2, account_number);
                            int updatedPin = updatePinSt.executeUpdate();
                            System.out.println("********************************************************************************************");
                            if (updatedPin > 0) {
                                System.out.println("Pin number updated successfully.");        
                                System.out.println("Thank you for using our service. Have a nice day!");
                            } else {
                                System.out.println("Failed to update pin number.\nPlease try again.");
                            }                
                            updatePinSt.close();
                            }else{
                            String updatePinSql = "UPDATE account_info SET Pin_code = ? WHERE Account_Number = ?";
                            PreparedStatement updatePinSt = conn.prepareStatement(updatePinSql);
                            updatePinSt.setInt(1, newPin);
                            updatePinSt.setLong(2, account_number);
                            int updatedPin = updatePinSt.executeUpdate();
                            System.out.println("********************************************************************************************");
                            if (updatedPin > 0) {
                                System.out.println("Pin number updated successfully.");        
                                System.out.println("Thank you for using our service. Have a nice day!");
                            } else {
                                System.out.println("Failed to update pin number.\nPlease try again.");
                            }                
                            updatePinSt.close();
                            }
                            break;
                        case 5:
                            System.out.println("Old Phone Number is "+phno);
                            System.out.println("Enter your new phone number:");
                            long newNumber = sc.nextLong();
                            if(phno==newNumber){
                                System.out.println("Enter a new phone number:");
                                long phno1=sc.nextLong();
                                String updateNumberSql = "UPDATE account_info SET Phone_Number = ? WHERE Account_Number = ?";
                            PreparedStatement updateNumberSt = conn.prepareStatement(updateNumberSql);
                            updateNumberSt.setLong(1, phno1);
                            updateNumberSt.setLong(2, account_number);
                            int phoneUpdated = updateNumberSt.executeUpdate();
                            System.out.println("********************************************************************************************");
                            if (phoneUpdated > 0) { 
                                System.out.println("Phone number updated successfully");            
                                      System.out.println("Thank you for using our service. Have a nice day!");
                            } else {
                                System.out.println("Failed to update phone number.\nPlease try again!\nThank you.");
                            }
                            updateNumberSt.close();  
                            }else{
                            String updateNumberSql = "UPDATE account_info SET Phone_Number = ? WHERE Account_Number = ?";
                            PreparedStatement updateNumberSt = conn.prepareStatement(updateNumberSql);
                            updateNumberSt.setLong(1, newNumber);
                            updateNumberSt.setLong(2, account_number);
                            int phoneUpdated = updateNumberSt.executeUpdate();
                            System.out.println("********************************************************************************************");
                            if (phoneUpdated > 0) { 
                                System.out.println("Phone number updated successfully");            
                                      System.out.println("Thank you for using our service. Have a nice day!");
                            } else {
                                System.out.println("Failed to update phone number.\nPlease try again!\nThank you.");
                            }
                            updateNumberSt.close();  
                            }
                            break;
                        case 6:
                            System.out.println("*******************************************************************************************");
                            System.out.println("Thank you for using our service. Have a nice day!");
                            System.exit(0);
                            break;
                        default:
                            System.out.println("*******************************************************************************************");
                            System.out.println("Invalid choice.\n Please try again!\nThank you."); 
                            break;
                    }
                 System.out.println("\n****************************************************************************************************");
               
                }else{
                System.out.println("\n*****************************************************************************************************");
                    System.out.println("Wrong Entry.\nPlease try again!\nThank you.");
                    System.exit(0);
                    
            }      
          resultSet.close();  
          st.close();    
           System.out.println("Do you want to continue(yes/no)?");
                    String c2=sc.next();
                    c1=c2.toLowerCase();
                }while(c.equals(c1));
 } catch (ClassNotFoundException | SQLException ex) {
         
            System.out.println(ex);
        }
    }
}






