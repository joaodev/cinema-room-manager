package br.com.joaodev.cinema;

import java.util.Scanner;

public class Cinema {

    private final static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        configCinema();
    }

    private static void configCinema() {
        System.out.println("Enter the number of rows:");
        int rows = scanner.nextInt();

        System.out.println("Enter the number of seats in each row:");
        int seatsPerRow = scanner.nextInt();

        initCinema(rows, seatsPerRow);
    }

    private static void initCinema(int rows, int seatsPerRow) {
        CinemaRoom room = new CinemaRoom(rows, seatsPerRow);

        while (true) {
            Menu.printMenu();
            int choice = scanner.nextInt();

            if (choice == 0) {
                scanner.close();
                break;
            }

            switch (choice) {
                case 1 -> room.print();
                case 2 -> TicketFlow.buyTicketFlow(scanner, room);
                case 3 -> StatisticsPrinter.print(room);
            }
        }
    }
}