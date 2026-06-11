import account.Account;
import account.CreditAccount;
import account.SimpleAccount;

public class Main {
    public static void main(String[] args) {

        Account accountSimple = new SimpleAccount();
        Account accountCredit = new CreditAccount(10_000);

        System.out.println("Проверка перевода со счета Simple при 0 балансе на счет Credit - " + accountSimple.transfer(accountCredit, 3000));
        System.out.println("Проверка перевода со счета Credit при 0 балансе на счет Simple - " + accountCredit.transfer(accountSimple, 3000));
        //Выведем баланс на счетах
        System.out.println("Баланс счета Credit: " + accountCredit.getBalance());
        System.out.println("Баланс счета Simple: " + accountSimple.getBalance());

        System.out.println();

        System.out.println("Попытка списать со счета Credit больше кредитного лимита - " + accountCredit.pay(9000));
        System.out.println("Попытка списать со счета Simple больше баланса - " + accountSimple.pay(4000));

        System.out.println();

        System.out.println("Попытка зачислить на счет Credit больше задолженности по кредиту - " + accountCredit.add(4000));
        System.out.println("Попытка зачислить на счет Credit меньше задолженности по кредиту - " + accountCredit.add(1000));
        System.out.println("Баланс счета Credit: " + accountCredit.getBalance());

        System.out.println();

        System.out.println("Попытка списать с счета Simple меньше баланса - " + accountSimple.pay(2000));
        System.out.println("Баланс счета Simple: " + accountSimple.getBalance());

    }
}