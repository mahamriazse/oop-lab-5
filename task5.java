import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class task5 {
public static class account {
    int accno;
    double balance;
    static int TnoAccount = 0;
    static double bankbalance = 0;


    public account(int accno,double balance) {
        this.accno=accno;
        this.balance=balance;
        //udate static values upon creation
        TnoAccount++;
        bankbalance+=balance;


    }

    public static void displaysumm(){
        System.out.println("total accounts "+TnoAccount);
        System.out.println("total bank balance "+bankbalance);

    }




}
public static void main(String []args){
    Scanner sc = new Scanner(System.in);
    List<account> branchAccounts = new ArrayList<>();

    System.out.println("enter no of accounts");
    int num=sc.nextInt();
    for(int i=0;i<num;i++){
        System.out.println("enter acc no");
        int id=sc.nextInt();
        System.out.println("enter initial dep");
        double deposit=sc.nextDouble();

        branchAccounts.add(new account(id,deposit));//cretes obj &updating static counter

    }
    account.displaysumm();
}

}