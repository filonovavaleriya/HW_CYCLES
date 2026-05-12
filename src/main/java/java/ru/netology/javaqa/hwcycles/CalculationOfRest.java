package java.ru.netology.javaqa.hwcycles;

public class CalculationOfRest {
    public int calculate(int income, int expenses, int threshold) {
        int count = 0; //количество месяцев работы
        int money = 0; //текущие накопления
        for (int month = 0; month < 12; month++) {
            if (money >= threshold) { //будет отдыхать
                money -= expenses;
                money /= 3; //в 3 раза меньше
                count++;
            } else {
                // будет работать
                money += income;
                money -= expenses;
            }

        }
        return count;

    }
}