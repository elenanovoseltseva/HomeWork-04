import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int earnings = 0;    // доходы
        int spendings = 0;   // расходы

        //Цикл будет работать, пока пользователь не введет `end`

        while (true) {
            // Выводим информацию о возможных операциях пользователю
            System.out.println("Выберите операцию и введите её номер:\n" +
                    "1. Добавить новый доход\n" +
                    "2. Добавить новый расход\n" +
                    "3. Выбрать систему налогообложения");

            String input = scanner.nextLine();

            if ("end".equals(input)) {
                break;
            }

            int operation;

            try {
                operation = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                operation = 99;
            }

            switch (operation) {
                case 1:
                    System.out.println("Введите сумму дохода:");
                    String dbtStr = scanner.nextLine(); // Не используйте тут nextInt (!)
                    int dbt = Integer.parseInt(dbtStr);
                    earnings += dbt;
                    break;

                case 2:
                    System.out.println("Введите сумму расхода:");
                    String crdStr = scanner.nextLine(); // Не используйте тут nextInt (!)
                    int crd = Integer.parseInt(crdStr);
                    spendings += crd;
                    break;

                case 3:

                    int nlg1 = taxEarnings(earnings);
                    int nlg2 = taxEarningsMinusSpendings(earnings, spendings);

                    int nlg = nlg1 - nlg2;

                    int inpNlg;

                    System.out.println("При доходах " +  earnings +
                            " и расходах " + spendings + " рублей");

                    if ((nlg < 0) || (nlg2 == 0)){
                        System.out.println("Мы советуем вам УСН доходы");
                    }
                    else if (nlg > 0){
                        inpNlg = nlg1;
                        nlg1 = nlg2;
                        nlg2 = inpNlg;
                        System.out.println("Мы советуем вам УСН доходы минус расходы");
                    }
                    else {
                        System.out.println("Можете выбрать любую систему налогообложения");
                    }
                    System.out.println("Ваш налог составит: " +  nlg1 + " рублей\n" +
                    "Налог на другой системе: " + nlg2 + " рублей\n" +
                    "Экономия: " + Math.abs(nlg) + " рублей\n");

                    break;

                default:
                    System.out.println("Такой операции нет");
            }
        }
        System.out.println("Программа завершена!");
    }

    public static int taxEarnings(int earnings) {
        final int TAX_DBT_CONST = 6;
        int tax = earnings * TAX_DBT_CONST / 100;
        return tax;
    }

    public static int taxEarningsMinusSpendings(int earnings, int spendings) {
        final int TAX_DBT_MINUS = 15;
        int tax = (earnings - spendings) * TAX_DBT_MINUS / 100;
        if (tax >= 0) {
            return tax;
        } else {
            // если расходы оказались больше, то налог посчитается отрицательным
            return 0;
        }
    }
}