package br.com.joaodev.cinema;

public class TicketPricing {

    private TicketPricing() { }

    public static int calculate(int rows, int seatsPerRow, int chosenRow1Based) {
        int totalSeats = rows * seatsPerRow;
        if (totalSeats <= 60) return 10;

        int frontHalfRows = rows / 2;
        return (chosenRow1Based <= frontHalfRows) ? 10 : 8;
    }

    public static int totalIncome(int rows, int seatsPerRow) {
        int totalSeats = rows * seatsPerRow;
        if (totalSeats <= 60) return totalSeats * 10;

        int frontHalfRows = rows / 2;
        int backHalfRows = rows - frontHalfRows;

        return (frontHalfRows * seatsPerRow * 10) + (backHalfRows * seatsPerRow * 8);
    }
}
