public class Main {
    public static void main(String[] args) {
        Theatre theatre = new Theatre("Saule Theatre", 3, 60);

        theatre.reserveSeat("A003");
        theatre.printSeatMap();

        theatre.reserveSeatsForAgent(5, 'B', 'B', 2, 6);
        theatre.printSeatMap();

        System.out.println("\nAgent trying to reserve 2 seats in rows M to J:");
        theatre.reserveSeatsForAgent(2, 'M', 'J', 1, 10);
    }
}
