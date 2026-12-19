// Name: Asiedu Samuel
//  Student ID:22468429
//  Q1
public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (!isValidPhone(phoneNumber)) throw new IllegalArgumentException("Invalid phone");
        if (!isValidPin(pin)) throw new IllegalArgumentException("Invalid PIN");
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
    }

    private static boolean isValidPhone(String p) { return p != null && p.matches("0\\d{9}"); }
    private static boolean isValidPin(String p) { return p != null && p.matches("\\d{4}"); }

    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin) || amount <= 0 || amount > balance) return false;
        if (withdrawnToday + amount > DAILY_LIMIT) return false;
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this || !withdraw(amount, pin)) return false;
        to.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin) || !isValidPin(newPin)) return false;
        pin = newPin;
        return true;
    }

    public String getOwnerName() { return ownerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactionCount; }
    public String getMaskedPhone() { return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7); }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}