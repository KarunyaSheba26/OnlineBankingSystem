package service;
import dao.AccountDAO;

public class AccountService {

    AccountDAO dao = new AccountDAO();

    public void addAccount(String name, double balance) {
        dao.addAccount(name, balance);
    }

    public void deposit(int id, double amount) {
        dao.deposit(id, amount);
    }

    public void withdraw(int id, double amount) {
        dao.withdraw(id, amount);
    }

    public void checkBalance(int id) {
        dao.checkBalance(id);
    }

    public void deleteAccount(int id) {
        dao.deleteAccount(id);
    }
}