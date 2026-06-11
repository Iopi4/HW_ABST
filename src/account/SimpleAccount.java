package account;

/**
 * Обычный счёт, с которого можно платить, пока на нём есть деньги,
 * и пополнять сколько угодно раз.
 */
public class SimpleAccount extends Account {

    public SimpleAccount() {
        //Начальный баланс = 0
        super(0);
    }

    @Override
    public boolean add(long amount) {
        if (amount > 0) {
            this.money += amount;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean pay(long amount) {
        if (this.money >= amount) {
            this.money -= amount;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public long getBalance() {
        //Возвращаем текущий остаток (неотрицательное число).
        return super.money;
    }
}