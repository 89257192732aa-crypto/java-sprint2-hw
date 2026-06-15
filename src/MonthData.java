public class MonthData {
    int[] days = new int[30];

    public void printDaysWithSteps() {
        for (int i = 0; i < days.length; i++) {
            System.out.println((i + 1) + " день: " + days[i]);
        }
    }

    public int sumStepsFromMonth() {
        int sum = 0;
        for (int day : days) {
            sum += day;
        }
        return sum;
    }

    public int maxSteps() {
        int max = 0;
        for (int day : days) {
            if (day > max) {
                max = day;
            }
        }
        return max;
    }

    public int bestSeries(int goalSteps) {
        int maxSeries = 0;
        int currentSeries = 0;
        for (int day : days) {
            if (day >= goalSteps) {
                currentSeries++;
                if (currentSeries > maxSeries) {
                    maxSeries = currentSeries;
                }
            } else {
                currentSeries = 0;
            }
        }
        return maxSeries;
    }
}
