package br.com.joaodev.cinema;


public class CinemaRoom {

    private static final char FREE = 'S';
    private static final char BOOKED = 'B';

    private final int rows;
    private final int seatsPerRow;
    private final char[][] seats;

    private int purchasedTickets = 0;
    private int currentIncome = 0;

    public CinemaRoom(int rows, int seatsPerRow) {
        this.rows = rows;
        this.seatsPerRow = seatsPerRow;
        this.seats = new char[rows][seatsPerRow];
        initSeats();
    }

    private void initSeats() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < seatsPerRow; j++) {
                seats[i][j] = FREE;
            }
        }
    }

    public boolean isValidSeat(int row1Based, int seat1Based) {
        return row1Based >= 1 && row1Based <= rows && seat1Based >= 1 && seat1Based <= seatsPerRow;
    }

    public boolean isBooked(int row1Based, int seatBased) {
        return seats[row1Based - 1][seatBased - 1] == BOOKED;
    }

    public void book(int row1Based, int seat1Based) {
        seats[row1Based - 1][seat1Based - 1] = BOOKED;
        purchasedTickets++;
        currentIncome += getTicketPrice(row1Based);
    }

    public int getTicketPrice(int chosenRow1Based) {
        return TicketPricing.calculate(rows, seatsPerRow, chosenRow1Based);
    }

    public int getTotalIncome() {
        return TicketPricing.totalIncome(rows, seatsPerRow);
    }

    public int getPurchasedTickets() {
        return purchasedTickets;
    }

    public int getCurrentIncome() {
        return currentIncome;
    }

    public int getTotalSeats() {
        return rows * seatsPerRow;
    }

    public double getOccupancyPercentage() {
        if (getTotalSeats() == 0) return 0.0;
        return (purchasedTickets * 100.0) / getTotalSeats();
    }

    public void print() {
        System.out.println();
        System.out.println("Cinema:");

        System.out.print("  ");

        for (int c = 1; c <= seatsPerRow; c++) {
            System.out.print(c);
            if (c < seatsPerRow) System.out.print(" ");
        }
        System.out.println();

        for (int r = 0; r < rows; r++) {
            System.out.print((r + 1) + " ");
            for (int c = 0; c < seatsPerRow; c++) {
                System.out.print(seats[r][c]);
                if (c < seatsPerRow - 1) System.out.print(" ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
