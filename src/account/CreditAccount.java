package account;

/**
 * Кредитный счёт, который может уходить в минус до кредитного лимита,
 * указанного в конструкторе, но не может уходить в плюс.
 */
public class CreditAccount extends Account {
    //Создадим параметр кредитного лимита
    private final long creditLimit;

    public CreditAccount(long creditLimit) {
        //Начальный баланс = 0
        super(0);
        this.creditLimit = -creditLimit;
    }

    @Override
    public boolean add(long amount) {
        if (this.money + amount <= 0) {
            this.money += amount;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean pay(long amount) {

        if (creditLimit <= this.money - amount) {
            this.money -= amount;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public long getBalance() {
        //Возвращаем текущий остаток (отрицательное число или ноль).
        return super.money;
    }
}