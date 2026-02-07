# Cinema Room Manager

A simple console-based application for managing a cinema room, allowing users to view seats, purchase tickets, and check statistics.

## Features

- **Room Configuration**: Set the number of rows and seats per row at startup.
- **Seat Display**: Visualize the cinema layout with available ('S') and booked ('B') seats.
- **Ticket Purchasing**: Buy tickets for specific seats with dynamic pricing.
- **Pricing Logic**:
  - If total seats ≤ 60: All tickets cost $10.
  - If total seats > 60: Front half rows $10, back half rows $8.
- **Statistics**: View number of purchased tickets, occupancy percentage, current income, and total possible income.

## Prerequisites

- Java 25 or higher
- Maven (for building)

## Building the Project

1. Clone or download the project.
2. Navigate to the project directory.
3. Run the following command to compile:

   ```bash
   mvn compile
   ```

## Running the Application

After compiling, run the application with:

```bash
java -cp target/classes br.com.joaodev.cinema.Cinema
```

## Usage

1. **Setup**: Enter the number of rows and seats per row when prompted.
2. **Menu Options**:
   - `1. Show the seats`: Display the current seat layout.
   - `2. Buy a ticket`: Enter row and seat number to purchase a ticket.
   - `3. Statistics`: View current sales statistics.
   - `0. Exit`: Close the application.

## Project Structure

- `Cinema.java`: Main entry point and menu loop.
- `CinemaRoom.java`: Manages the room layout, seat booking, and calculations.
- `Menu.java`: Handles menu printing.
- `StatisticsPrinter.java`: Prints statistics.
- `TicketFlow.java`: Manages the ticket purchasing process.
- `TicketPricing.java`: Calculates ticket prices and total income.

## License

This project is open-source. Feel free to use and modify.
