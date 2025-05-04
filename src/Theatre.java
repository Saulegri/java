import java.util.TreeSet;

public class Theatre {

    private class Seat implements Comparable<Seat> {
        private char row;
        private int seatNumber;
        private boolean reserved;

        public Seat(char row, int seatNumber) {
            this.row = row;
            this.seatNumber = seatNumber;
            this.reserved = false;
    }

        public char getRow() {
            return row;
        }

        public void setRow(char row) {
            this.row = row;
        }

        public int getSeatNumber() {
            return seatNumber;
        }

        public void setSeatNumber(int seatNumber) {
            this.seatNumber = seatNumber;
        }

        public boolean isReserved() {
            return reserved;
        }

        public void setReserved(boolean reserved) {
            this.reserved = reserved;
        }

        @Override
        public String toString() {
            return String.format("%c%03d", row, seatNumber);
        }

        @Override
        public int compareTo(Seat other) {
            if (this.row != other.row) {
                return this.row - other.row;
            }
            return this.seatNumber - other.seatNumber;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Seat)) return false;
            Seat other = (Seat) obj;
            return this.row == other.row && this.seatNumber == other.seatNumber;
        }

        @Override
        public int hashCode() {
            return 31 * row + seatNumber;
        }
    }
    private String theatreName;
    private int seatsPerRow;
    private int numberRow;
    private TreeSet<Seat> seats;

    public Theatre(String theatreName, int numberRow, int totalSeats) {
        if (numberRow > 26 || numberRow <= 0) {
            throw new IllegalArgumentException("Number of rows must be between 1 and 26.");
        }

        if (totalSeats % numberRow != 0) {
            throw new IllegalArgumentException("Total seats must be evenly divisible by the number of rows.");
        }

        this.theatreName = theatreName;
        this.numberRow = numberRow;
        this.seatsPerRow = totalSeats / numberRow;
        this.seats = new TreeSet<>();

        for (int row = 0; row < numberRow; row++) {
            char rowLabel = (char) ('A' + row);
            for (int seatNum = 1; seatNum <= seatsPerRow; seatNum++) {
                Seat seat = new Seat(rowLabel, seatNum);
                seats.add(seat);
            }
        }
    }
    public boolean reserveSeat(String seatLabel) {
        if (seatLabel.length() < 2) {
            System.out.println("Invalid seat label format: " + seatLabel);
            return false;
        }
        char row = seatLabel.charAt(0);
        int seatNumber;
        try {
            seatNumber = Integer.parseInt(seatLabel.substring(1));
        } catch (NumberFormatException e) {
            System.out.println("Invalid seat number in label: " + seatLabel);
            return false;
        }

        Seat seatToReserve = new Seat(row, seatNumber);
        if (!seats.contains(seatToReserve)) {
            System.out.println("Seat " + seatLabel + " does not exist.");
            return false;
        }

        for (Seat seat : seats) {
            if (seat.equals(seatToReserve)) {
                if (seat.isReserved()) {
                    System.out.println("Seat " + seatLabel + " is already reserved.");
                    return false;
                }
                seat.setReserved(true);
                System.out.println("----------------------------------");
                System.out.println("CONGRATULATIONS! Your reserved seat is " + seatLabel);
                System.out.println("----------------------------------");
                return true;
            }
        }
        return false;
    }

    public boolean reserveSeatsForAgent(int numSeats, char startRow, char endRow, int startSeat, int endSeat) {
        char lastRow = (char) ('A' + numberRow - 1);
        if (startRow < 'A' || endRow > lastRow || startRow > endRow) {
            System.out.println("INVALID!! " + numSeats + " seats between " + startRow + "[1-10]-" + endRow + "[1-10] Try again: Seat MUST be between A001 and " + lastRow + "010");
            System.out.println("SORRY! No matching contiguous seats in rows: " + startRow + "-Z");
            return false;
        }

        if (startSeat < 1 || endSeat > seatsPerRow || startSeat > endSeat) {
            System.out.println("Invalid seat range. Seats must be between 1 and " + seatsPerRow + ".");
            return false;
        }

        int seatsInRangePerRow = endSeat - startSeat + 1;
        int totalAvailableSeatsInRange = seatsInRangePerRow * (endRow - startRow + 1);
        if (numSeats > totalAvailableSeatsInRange) {
            System.out.println("Not enough seats available in the specified range.");
            return false;
        }

        int seatsToReserve = numSeats;
        for (char row = startRow; row <= endRow && seatsToReserve > 0; row++) {
            int consecutiveSeats = 0;
            TreeSet<Seat> seatsToReserveInRow = new TreeSet<>();
            for (int seatNum = startSeat; seatNum <= endSeat; seatNum++) {
                Seat seat = new Seat(row, seatNum);
                if (!seats.contains(seat)) continue;

                for (Seat s : seats) {
                    if (s.equals(seat)) {
                        if (s.isReserved()) {
                            consecutiveSeats = 0;
                            seatsToReserveInRow.clear();
                        } else {
                            consecutiveSeats++;
                            seatsToReserveInRow.add(s);
                            if (consecutiveSeats >= seatsToReserve) {
                                for (Seat seatToReserve : seatsToReserveInRow) {
                                    seatToReserve.setReserved(true);
                                }
                                System.out.println("----------------------------------");
                                System.out.println("CONGRATULATIONS! YOUR reserved seats are " + seatsToReserveInRow);
                                System.out.println("----------------------------------");

                                return true;
                            }
                        }
                        break;
                    }
                }
            }
        }

        System.out.println("SORRY! No matching contiguous seats in rows: " + startRow + "--" + endRow);
        return false;
    }

    public void printSeatMap() {
        System.out.println("----------------------------------");
        System.out.println("Saules Theatre Seat Map");
        System.out.println("----------------------------------");
        char currentRow = 'A';
        for (Seat seat : seats) {
            if (seat.getRow() != currentRow) {
                System.out.println();
                currentRow = seat.getRow();
            }
            if (seat.isReserved()) {
                System.out.print(seat + "(*) ");
            } else {
                System.out.print(seat + " ");
            }
        }
        System.out.println();
    }
}