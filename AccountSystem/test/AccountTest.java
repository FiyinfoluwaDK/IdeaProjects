import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class AccountTest {

    @Test
    public void checkBalanceIsZero(){

        Account account = new Account();

        int amount = 0;

        int balance = Account.checkBalance(amount);

        assertEquals(0, amount);

    }

    public void withdraw2_000whenAccountIsZero(){



    }

}

