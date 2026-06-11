package account;

public abstract class Account {
    protected long money;

    //Для класса определим общий параметр - Деньги на счете
    public Account(long money) {
        this.money = money;
    }

    //Абстрактные методы которые переопределяют подклассы
    public abstract boolean add(long amount);

    public abstract boolean pay(long amount);

    public abstract long getBalance();

    public boolean transfer(Account account, long amount) {
        //Попытка списания amount с текущего счёта
        if (this.pay(amount)) {
            //Если списание удалось, то пытаемся зачислить деньги на счет из параметра
            if (account.add(amount)) {
                //Если лимит не превышен, то зачисляем деньги
                return true;
            } else {
                //Если невозможно зачислить, возвращаем обратно сумму на счет списания
                this.add(amount);
                return false;
            }
        } else {
            return false;
        }
    }
}