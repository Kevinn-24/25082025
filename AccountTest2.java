public class AccountTest2 {
    public static void main(String[] args) {
        System.out.println("========================================");
        
        // Test case 1: Nasabah 11hms
        SavingsAccount2 sa0001 = new SavingsAccount2();
        sa0001.name = "Kevinn";
        sa0001.balance = 199000.0;
        sa0001.interestRate = 0.02;
        
        sa0001.displayCustomer();
        System.out.println();
        
        sa0001.deposit(55000);
        System.out.println();
        
        sa0001.withdraw(130000);
        System.out.println("========================================\n");
        
        // Test case 2: Nasabah Fauri
        SavingsAccount2 sa0002 = new SavingsAccount2();
        sa0002.name = "Garnita";
        sa0002.balance = 50000.0;
        sa0002.interestRate = 0.20;
        
        sa0002.displayCustomer();
        System.out.println();
        
        sa0002.deposit(40000);
        System.out.println();
        
        // Menampilkan bunga
        System.out.println("Total Bunga perbulan : Rp " + sa0002.calcInterest());
        System.out.println();
        
        sa0002.withdraw(100000);
        System.out.println("========================================\n");
        
        // Test case 3: Nasabah Ahmed
        SavingsAccount2 sa0003 = new SavingsAccount2();
        sa0003.name = "Putri";
        sa0003.balance = 600000.0;
        sa0003.interestRate = 0.20;
        
        sa0003.displayCustomer();
        System.out.println();
        
        sa0003.deposit(40000);
        System.out.println();
        
        // Menampilkan bunga
        System.out.println("Total Bunga perbulan : Rp " + sa0003.calcInterest());
        System.out.println();
        
        sa0003.withdraw(120000);
        
        System.out.println("========================================");
    }
}