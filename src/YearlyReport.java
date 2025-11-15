import java.util.ArrayList;

public class YearlyReport {

    //ArrayList<YearlyReport> reportYear = new ArrayList<YearlyReport>();

    private int month;
    private int amount;
    private boolean isExpense;

    public YearlyReport(int month, int amount, boolean isExpense) {
        this.month = month;
        this.amount = amount;
        this.isExpense = isExpense;
    }

    static void getInfirmationByRep(ArrayList<YearlyReport> listRep){

        int profit = 0;
        ArrayList<Integer> expensesByMon = new ArrayList<>();
        ArrayList<Integer> incomesByMon = new ArrayList<>();

        double sumIncome = 0;
        double sumExpense = 0;
        int month = 12;

        for (int i = 0; i < listRep.size(); i++) {

            YearlyReport yearlyReport = listRep.get(i);
            if (yearlyReport.isExpense) {
                    expensesByMon.add(yearlyReport.amount);
                    sumExpense += yearlyReport.amount;
            }
            else{
                incomesByMon.add(yearlyReport.amount);
                sumIncome += yearlyReport.amount;
            }
        }

        System.out.println("ГОД 2021");

        for (int i = 0; i < expensesByMon.size(); i++) {
            profit = incomesByMon.get(i) - expensesByMon.get(i);
            System.out.println("Прибыль за " + (i + 1) + " месяц составила: " + profit);
        }
        System.out.println();
        System.out.println(" - Средний доход за все месяцы в году " + (sumIncome / month));
        System.out.println(" - Средний расход за все месяцы в году " + (sumExpense / month));
        System.out.println();
    }

    static int GetIncomeByYear(ArrayList<YearlyReport> listRep, int mon) {

        int sumInconeYear = 0;

        for (int i = 0; i < listRep.size(); i++) {

            YearlyReport yearlyReport = listRep.get(i);
            if (yearlyReport.isExpense == false && yearlyReport.month == mon) {
                sumInconeYear = yearlyReport.amount;
            }
        }

        return sumInconeYear;
    }

    static int GetExpenseByYear(ArrayList<YearlyReport> listRep, int mon) {

        int sumExpenseYear = 0;

        for (int i = 0; i < listRep.size(); i++) {

            YearlyReport yearlyReport = listRep.get(i);
            if (yearlyReport.isExpense == true && yearlyReport.month == mon) {
                sumExpenseYear = yearlyReport.amount;
            }
        }

        return sumExpenseYear;
    }
}
