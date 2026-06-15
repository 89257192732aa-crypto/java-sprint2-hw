
    import java.util.Scanner;

    public class StepTracker {
        Scanner scanner;
        MonthData[] monthToData = new MonthData[12];
        int goalSteps = 10000;
        Converter converter = new Converter();

        public StepTracker(Scanner scan) {
            scanner = scan;
            for (int i = 0; i < monthToData.length; i++) {
                monthToData[i] = new MonthData();
            }
        }

        public void addNewNumberStepsPerDay() {
            System.out.print("Введите номер месяца (1-12): ");
            int month = scanner.nextInt();
            if (month < 1 || month > 12) {
                System.out.println("Ошибка! Номер месяца должен быть от 1 до 12.");
                return;
            }

            System.out.print("Введите номер дня (1-30): ");
            int day = scanner.nextInt();
            if (day < 1 || day > 30) {
                System.out.println("Ошибка! Номер дня должен быть от 1 до 30.");
                return;
            }

            System.out.print("Введите количество шагов: ");
            int steps = scanner.nextInt();
            if (steps < 0) {
                System.out.println("Ошибка! Количество шагов не может быть отрицательным.");
                return;
            }

            monthToData[month - 1].days[day - 1] = steps;
            System.out.println("Шаги успешно сохранены!");
        }

        public void changeStepGoal() {
            System.out.print("Текущая цель: " + goalSteps + " шагов. Введите новую цель: ");
            int newGoal = scanner.nextInt();
            if (newGoal <= 0) {
                System.out.println("Ошибка! Цель должна быть больше 0.");
                return;
            }
            goalSteps = newGoal;
            System.out.println("Цель успешно изменена!");
        }

        public void printStatistic() {
            System.out.print("Введите номер месяца (1-12) для вывода статистики: ");
            int month = scanner.nextInt();
            if (month < 1 || month > 12) {
                System.out.println("Ошибка! Номер месяца должен быть от 1 до 12.");
                return;
            }

            MonthData monthData = monthToData[month - 1];

            System.out.println("\n--- Статистика за " + month + " месяц ---");
            monthData.printDaysWithSteps();

            int sumSteps = monthData.sumStepsFromMonth();
            System.out.println("Общее количество шагов за месяц: " + sumSteps);
            System.out.println("Максимальное пройденное количество шагов в месяце: " + monthData.maxSteps());
            System.out.println("Среднее количество шагов: " + (sumSteps / 30));
            System.out.println("Пройденная дистанция (в км): " + converter.convertToKm(sumSteps));
            System.out.println("Количество сожжённых килокалорий: " + converter.convertStepsToKilocalories(sumSteps));
            System.out.println("Лучшая серия (подряд дней выше цели): " + monthData.bestSeries(goalSteps));
        }
    }


