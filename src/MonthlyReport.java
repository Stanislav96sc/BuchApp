import java.util.ArrayList;

public class MonthlyReport {

    private int numMonth;
    private String itemName;
    private boolean isExpense;
    private int quantity;
    private int sumOfOne;

    private static String[] nameMonth =  { "Январь", "Февраль", "Март",
            "Апрель", "Май", "Июнь", "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь"};

    public MonthlyReport(int numMonth, String itemName, boolean isExpense, int quantity, int sumOfOne){

        this.numMonth = numMonth;
        this.itemName = itemName;
        this.isExpense = isExpense;
        this.quantity = quantity;
        this.sumOfOne = sumOfOne;

    }

    static void GetMonth(int mon){
        System.out.println("Данные расходятся по месяцу: " + nameMonth[mon]);
    }

    static void getInformationByRepMon(ArrayList<MonthlyReport> listRep){

        int bestItemJan = 0;
        int bestItemFeb = 0;
        int bestItemMarch = 0;

        for (int i = 0; i < listRep.size(); i++) {

            MonthlyReport monthlyReport = listRep.get(i);
            if(monthlyReport.isExpense == false && monthlyReport.numMonth == 1){
                int sumPriceJan = monthlyReport.quantity * monthlyReport.sumOfOne;
                if(sumPriceJan > bestItemJan){
                    bestItemJan = sumPriceJan;
                }
            } else if (monthlyReport.isExpense == false && monthlyReport.numMonth == 2) {
                int sumPriceFeb = monthlyReport.quantity * monthlyReport.sumOfOne;
                if(sumPriceFeb > bestItemFeb){
                    bestItemFeb = sumPriceFeb;
                }
            } else if (monthlyReport.isExpense == false && monthlyReport.numMonth == 3) {
                int sumPriceMarch = monthlyReport.quantity * monthlyReport.sumOfOne;
                if(sumPriceMarch > bestItemMarch){
                    bestItemMarch = sumPriceMarch;
                }
            }
        }

        System.out.println(bestItemJan);
        System.out.println(bestItemFeb);
        System.out.println(bestItemMarch);

    }

    static void getInformationByRepMon(ArrayList<MonthlyReport> listRep, int mon){

        int bestItemIncome = 0;
        int bestItemExpense = 0;
        String bestItemInc = "";
        String bestItemExp = "";


        String currMonth = nameMonth[mon-1];

        for (int i = 0; i < listRep.size(); i++) {

            MonthlyReport monthlyReport = listRep.get(i);
            if(monthlyReport.isExpense == false && monthlyReport.numMonth == mon){
                int sumPriceMon = monthlyReport.quantity * monthlyReport.sumOfOne;
                if(sumPriceMon > bestItemIncome){
                    bestItemIncome = sumPriceMon;
                    bestItemInc = monthlyReport.itemName;
                }
            } else if(monthlyReport.isExpense == true && monthlyReport.numMonth == mon) {
                int sumPriceMon = monthlyReport.quantity * monthlyReport.sumOfOne;
                if(sumPriceMon > bestItemExpense){
                    bestItemExpense = sumPriceMon;
                    bestItemExp = monthlyReport.itemName;
                }
            }
        }

        System.out.println("Месяц: " + currMonth);
        System.out.println(" - Самый прибыльный товар " + bestItemInc + ", его прибыль: " + bestItemIncome + " руб.");
        System.out.println(" - Самая большая трата " + bestItemExp + ", она составила: " + bestItemExpense + " руб.");
        System.out.println();
    }

    static int GetIncomeByMonth(ArrayList<MonthlyReport> listRep, int mon){

        int sumIncomeMon = 0;

        for (int i = 0; i < listRep.size(); i++) {

            MonthlyReport monthlyReport = listRep.get(i);
            if (monthlyReport.isExpense == false && monthlyReport.numMonth == mon) {
                int sumPriceMon = monthlyReport.quantity * monthlyReport.sumOfOne;
                sumIncomeMon += sumPriceMon;
            }
        }
        return sumIncomeMon;
    }

    static int GetExpenseByMonth(ArrayList<MonthlyReport> listRep, int mon){

        int sumExpenseMon = 0;
        for (int i = 0; i < listRep.size(); i++) {

                MonthlyReport monthlyReport = listRep.get(i);
                if (monthlyReport.isExpense == true && monthlyReport.numMonth == mon) {
                    int sumPriceMon = monthlyReport.quantity * monthlyReport.sumOfOne;
                    sumExpenseMon += sumPriceMon;
                }
            }
            return sumExpenseMon;
    }




}

