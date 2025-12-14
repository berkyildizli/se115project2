// Main.java — Students version
import java.io.*;
import java.util.*;

public class Main {
    static final int MONTHS = 12;
    static final int DAYS = 28;
    static final int COMMS = 5;

    static int[][][] profitData = new int[MONTHS][DAYS][COMMS];

    static String[] commodities = {"Gold", "Oil", "Silver", "Wheat", "Copper"};
    static String[] months = {"January","February","March","April","May","June",
                              "July","August","September","October","November","December"};




    public static void loadData() {
        for (int m = 0; m < MONTHS; m++) {
            String path = "Data_Files/" + months[m] + ".txt";
            File file = new File(path);

            try (Scanner sc = new Scanner(file)) {
                while (sc.hasNextLine()) {
                    String line = sc.nextLine();
                    String[] parts = line.split(",");

                    if (parts.length == 3) {
                        try {
                            int day = Integer.parseInt(parts[0].trim()); // 1-28
                            String commName = parts[1].trim();
                            int profit = Integer.parseInt(parts[2].trim());

                            int cIndex = getCommIndex(commName);

                            // Dizi 0dan başlar gün 1den bu yüzden (day = 1).
                            if (day >= 1 && day <= DAYS && cIndex != -1) {
                                profitData[m][day - 1][cIndex] = profit;
                            }
                        } catch (NumberFormatException e) {
                            // hata oldumu görmezden gelir "catch"
                        }
                    }
                }
            } catch (FileNotFoundException e) {

            } catch (Exception e) {

            }
        }
    }
    //It retrieves the commodity name and returns its index in the commoditiesarray.
    public static int getCommIndex(String comm) {
        for (int i = 0; i < COMMS; i++) {
            if (commodities[i].equals(comm)) {
                return i;
            }
        }
        return -1;
    }
//Calculates the total profit for a specific month and day.
public static int calculateDayTotalProfit(int month, int day) {
    if (month < 0 || month >= MONTHS || day < 0 || day >= DAYS) {
        return 0; // Geçersiz indeksler için 0 döndürür (hata değeri değil, iç hesaplama için)
    }
    int total = 0;
    for (int c = 0; c < COMMS; c++) {
        total += profitData[month][day][c];
    }
    return total;
}






    }
        }
    }

    // ======== 10 REQUIRED METHODS (Students fill these) ========

    public static String mostProfitableCommodityInMonth(int month) {
        return "DUMMY"; 
    }

    public static int totalProfitOnDay(int month, int day) {
        return 1234;
    }

    public static int commodityProfitInRange(String commodity, int from, int to) {
        return 1234;
    }

    public static int bestDayOfMonth(int month) { 
        return 1234; 
    }
    
    public static String bestMonthForCommodity(String comm) { 
        return "DUMMY"; 
    }

    public static int consecutiveLossDays(String comm) { 
        return 1234; 
    }
    
    public static int daysAboveThreshold(String comm, int threshold) { 
        return 1234; 
    }

    public static int biggestDailySwing(int month) { 
        return 1234; 
    }
    
    public static String compareTwoCommodities(String c1, String c2) { 
        return "DUMMY is better by 1234"; 
    }
    
    public static String bestWeekOfMonth(int month) { 
        return "DUMMY"; 
    }

    public static void main(String[] args) {
        loadData();
        System.out.println("Data loaded – ready for queries");
    }
}