public class Main {
    public static void main(String[] args) {
        int amount = 1100;
        int bonus = amount / 100;
        int onTheAccount = 100;
        if (amount < 1000) {
            bonus = 0;
        }
        int total = amount + bonus + onTheAccount;
        System.out.println("итоговая сумма на счету клиента:" + total);
        System.out.println("Количество бонусных рублей:" + bonus);

    }
}