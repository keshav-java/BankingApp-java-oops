    public class SavingsAccount extends BankAccount {

        private double interestRate = 4.0;

        public SavingsAccount(int accountNumber, String accountHolder, double balance) {

            super(accountNumber, accountHolder, balance);
        }

        public void addInterest() {
            double interest = balance * interestRate / 100;
            balance += interest;
            System.out.println("Interest Added: " + interest);
        }
    }

