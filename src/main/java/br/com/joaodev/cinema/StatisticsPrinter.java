package br.com.joaodev.cinema;

public final class StatisticsPrinter {

    private StatisticsPrinter() { }

    public static void print(CinemaRoom room) {
        System.out.println();
        System.out.println("Number of purchased tickets: " + room.getPurchasedTickets());
        System.out.printf("Percentage: %.2f%%%n", room.getOccupancyPercentage());
        System.out.println("Current income: $" + room.getCurrentIncome());
        System.out.println("Total income: $" + room.getTotalIncome());
        System.out.println();
    }
}
