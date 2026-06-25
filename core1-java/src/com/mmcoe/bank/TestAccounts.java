package com.mmcoe.bank;

public class TestAccounts {
    
    public static void main(String[] args) {
        
        Accounts ac = new Accounts(5000);
        System.out.println(ac);  // bal = 5000 OD = 10000
        
        try {
        	ac.withdraw(5000);
        }
        catch(BalanceException e){
        	e.printStackTrace();
        	System.out.println(e);
        	System.out.println(e.getMessage());
        }
        
       // ac.withdraw(3000);
        //System.out.println(ac);  // bal = 2000 OD = 10000
        
        //ac.withdraw(7000);
        //System.out.println(ac);  // bal = 0 OD = 5000
        
        //ac.deposit(2000);
        //System.out.println(ac);  // bal = 0 OD = 7000
        
        //ac.deposit(5000);
        //System.out.println(ac);  // bal = 2000 OD = 10000
    }

}