import java.util.Random;
import java.util.Scanner;

// Пользовательское исключение если бумажек не будет
class NotEnoughPaperMoneyException extends Exception {
    public NotEnoughPaperMoneyException(String message) {
        super(message);
    }
}

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        // Генерация случайного баланса
        int balance = random.nextInt(10001);
        System.out.println("Ваш текущий баланс: " + balance + " руб.");
        System.out.print("Сколько бумажек вы хотите снять? ");
        int amount = scanner.nextInt();

        // Обработка операции снятия бумажек
        try {
            // Проверка, достаточно ли бумажек на счете
            if (amount > balance) {
                // вывод ошибки, если бумажек недостаточно
                throw new NotEnoughPaperMoneyException("Сорян, ты нищий, берем кредит и списываем все твое имущество лол. Вы забанены в банке на 100 лет.");
            } else {
                // если бумажки есть
                balance -= amount;
                System.out.println("Успешно выведено " + amount + " руб.");
                System.out.println("Остаток на балансе: " + balance + " руб.");
            }
        } catch (NotEnoughPaperMoneyException e) {
            // обработка исключения
            System.out.println(e.getMessage());
            balance = 0;
            System.out.println("Теперь у тебя навсегда " + balance + " руб.");
        } finally {
            scanner.close();
        }
    }
}