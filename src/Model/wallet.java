package Model;

public class wallet {
    public int balance;
    public wallet(int balance)
    {
        this.balance=balance;
    }
    public synchronized void placebet(int amount)
    {
        balance=balance-amount;
    }
    public synchronized  void winamount(int amount)
    {
        balance=balance+amount;
    }
    public synchronized  int getbalance()
    {
        return balance;
    }

}
