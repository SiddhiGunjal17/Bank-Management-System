import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BankAccountTest {
    BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount("123", "Siddhi", 1000);
    }

    @Test
    void testDeposit() {
        account.deposit(500);
        assertEquals(1500, account.getBalance());
    }

    @Test
    void testWithdraw() {
        account.withdraw(300);
        assertEquals(700, account.getBalance());
    }

    @Test
    void testWithdrawInsufficient() {
        account.withdraw(2000);
        assertEquals(1000, account.getBalance());
    }

    @Test
    void testDepositNegative() {
        account.deposit(-100);
        assertEquals(1000, account.getBalance());
    }

    @Test
    void testTransactionHistory() {
        account.deposit(200);
        account.withdraw(100);
        assertEquals(3, account.getTransactions().size()); // creation + deposit + withdraw
    }
}