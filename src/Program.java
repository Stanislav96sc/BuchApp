import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class Program {


    static void main(String[] args) {

        int exitApp = 0;
        PrintMenu();
        Scanner scanner = new Scanner(System.in);
        ArrayList<YearlyReport> reportYear = new ArrayList<>();
        ArrayList<MonthlyReport> reportMon = new ArrayList<>();
        int countMonth;

        while (true) {

            countMonth = reportYear.size() / 2;

            int userInputMenu = scanner.nextInt();
            if (userInputMenu == exitApp) {
                break;
            } else if (userInputMenu == 1) {

                for (int i = 0; i < 3; i++) {

                    String repMon = ReaderYearlyRep.readFileContentOrNull("C:\\Users\\IdeaPad\\" +
                            "dev\\BuchApp\\reports\\m.20210" + (i + 1) + ".csv");

                    String[] lines = repMon.split("\\n");

                    for(int j = 1; j < lines.length; j++){

                        String[] field = lines[j].split(",");

                        String name_item = field[0];
                        boolean isExpense = Boolean.parseBoolean(field[1]);
                        int quantity = Integer.parseInt(field[2]);
                        int sumOfOnce = Integer.parseInt(field[3].replace("\r", ""));

                        reportMon.add(new MonthlyReport(i+1, name_item, isExpense, quantity, sumOfOnce));

                    }
                }

                System.out.println("Месячные отчеты успешно загружены в систему");

            } else if (userInputMenu == 2) {

                String repYearly = ReaderYearlyRep.readFileContentOrNull("C:\\Users\\IdeaPad\\dev\\BuchApp\\reports\\y.2021.csv");
                String[] lines = repYearly.split("\\n");

                for(int i = 1; i < lines.length; i++){

                    String[] field = lines[i].split(",");

                    int month = Integer.parseInt(field[0]);
                    int amount = Integer.parseInt(field[1]);
                    boolean isExpense = Boolean.parseBoolean(field[2].replace("\r", ""));

                    //YearlyReport yearlyReport = new YearlyReport(month, amount, isExpense);
                    reportYear.add(new YearlyReport(month, amount, isExpense));

                }
                System.out.println("Годовой отчет успешно загружен в систему");

            } else if (userInputMenu == 3) {

                if(!reportMon.isEmpty() && !reportYear.isEmpty()){
                    int incomeByMon;
                    int incomeByYear;
                    int expenseByMon;
                    int expenseByYear;
                    //int success = countMonth;
                    int count = 0;

                    for (int i = 0; i < countMonth; i++) {

                        incomeByMon = MonthlyReport.GetIncomeByMonth(reportMon, i + 1);
                        incomeByYear = YearlyReport.GetIncomeByYear(reportYear, i + 1);
                        expenseByMon = MonthlyReport.GetExpenseByMonth(reportMon, i + 1);
                        expenseByYear = YearlyReport.GetExpenseByYear(reportYear, i + 1);

                        if(incomeByMon == incomeByYear && expenseByMon == expenseByYear){
                            count++;
                        }else {
                            MonthlyReport.GetMonth(i);
                        }
                    }

                    if (count == countMonth){
                        System.out.println("Сверка прошла успешно!");
                    }
                }else{
                    System.out.println("Отчеты не загружены в систему!");
                }

            } else if (userInputMenu == 4) {
                if (!reportMon.isEmpty()) {
                    for (int i = 0; i < countMonth; i++) {
                        MonthlyReport.getInformationByRepMon(reportMon, i+1);
                    }
                }else {
                    System.out.println("В отчете нет данных, либо он не загружен");
                }

            } else if (userInputMenu == 5) {
                if (!reportYear.isEmpty()) {
                    YearlyReport.getInfirmationByRep(reportYear);
                }else {
                    System.out.println("В отчете нет данных, либо он не загружен");
                }
            }

            PrintMenu();


        }

        System.out.println("Работа программы завершена");

    }

    static void PrintMenu() {
        System.out.println("1. Считать все месячные отчеты");
        System.out.println("2. Считать годовой отчет");
        System.out.println("3. Сверить отчеты");
        System.out.println("4. Вывести информацию о всех месячных отчетах");
        System.out.println("5. Вывести информацию о годовом отчете");
        System.out.println("0. Выйти из программы");
    }
}