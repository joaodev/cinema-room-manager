package br.com.joaodev.cinema;

import java.util.Scanner;

public final class TicketFlow {

    private TicketFlow() { }

    public static void buyTicketFlow(Scanner scanner, CinemaRoom room) {
        while (true) {
            System.out.println("Enter a row number:");
            int row = scanner.nextInt();

            System.out.println("Enter a seat number in that row:");
            int seat = scanner.nextInt();

            if (!room.isValidSeat(row, seat)) {
                System.out.println("Wrong input!");
                System.out.println();
                continue;
            }

            if (room.isBooked(row, seat)) {
                System.out.println("That ticket has already been purchased!");
                System.out.println();
                continue;
            }

            int price = room.getTicketPrice(row);
            room.book(row, seat);

            System.out.println();
            System.out.println("Ticket price: $" + price);
            System.out.println();
            break;
        }
    }
}
