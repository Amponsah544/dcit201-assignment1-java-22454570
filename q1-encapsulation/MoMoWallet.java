// Name: Amponsah Dennis
// Student ID: 22454570
// Question: Q1 - Encapsulation

public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount; 

    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin){
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
        throw new IllegalArgumentException("Invalid phone number");
        }
        if (pin == null || !pin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("Invalid PIN");
        }
    }

    public boolean deposit(double amount) {

    if (amount <= 0) {
        return false; }

    balance += amount;

    transactionCount++;

    return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false; 
        }

        if (amount <= 0 || amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
            return false; 
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

  public boolean transfer(MoMoWallet to, double amount, String pin) {

    if (to == null || to == this) {
        return false;
    }

    if (!this.withdraw(amount, pin)) {
        return false;
    }

    if (!to.deposit(amount)) {
        return false;
    }

    return true;
   }

   public boolean changePin(String oldPin, String newPin) {
    if (!this.pin.equals(oldPin)) {
        return false; 
    }

    if (newPin == null || !newPin.matches("[0-9]{4}")) {
        return false; 
    }

    this.pin = newPin;
    return true;
   }
   
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }
     
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return ownerName + " (" 
        + getMaskedPhone() 
        + "): GHS " 
        + String.format("%.2f", balance);
    }
}