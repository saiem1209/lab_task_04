public class Start {

    public static void main(String[] args) {

        SavingsAccount sa = new SavingsAccount();
        sa.setAccountNumber("20339394");
        sa.setAccountHolderName("Mahadi Hasan");
        sa.setBalance(700000);
        sa.setInterestRate(7.5);

        FixedAccount fa = new FixedAccount();
        fa.setAccountNumber("20339395");
        fa.setAccountHolderName("Mahadi Hasan");
        fa.setBalance(100000);
        fa.setTenureYear(10);

        Bank b = new Bank();
        b.setName("DBBL");
        b.setSavingsAccount(sa);
        b.setFixedAccount(fa);

        System.out.println("Bank Name: " + b.getName());

        System.out.println("\nSavings Account Details:");
        System.out.println("Account Number: " + b.getSavingsAccount().getAccountNumber());
        System.out.println("Holder Name: " + b.getSavingsAccount().getAccountHolderName());
        System.out.println("Balance: " + b.getSavingsAccount().getBalance());
        System.out.println("Interest Rate: " + b.getSavingsAccount().getInterestRate());

        System.out.println("\nFixed Account Details:");
        System.out.println("Account Number: " + b.getFixedAccount().getAccountNumber());
        System.out.println("Holder Name: " + b.getFixedAccount().getAccountHolderName());
        System.out.println("Balance: " + b.getFixedAccount().getBalance());
        System.out.println("Tenure Year: " + b.getFixedAccount().getTenureYear());
    }
}