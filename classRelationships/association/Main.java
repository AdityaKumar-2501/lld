public class Main {
    public static void main(String[] args) {
        // The customer and the shows already exist in the system
        Customer alice = new Customer("C-17", "Alice", "alice@mail.com");
        Show inception = new Show("SH-7", "Inception", "19:00");
        Show dune = new Show("SH-8", "Dune", "21:30");

        // Each booking is connected to them, not given new copies
        Booking first = new Booking("BK-1042", alice, inception, 500);
        Booking second = new Booking("BK-1043", alice, dune, 350);

        printBooking(first);
        printBooking(second);

        if (first.getCustomer() == second.getCustomer()) {
            System.out.println("Both bookings reference the same Customer object");
        }
    }

    private static void printBooking(Booking booking) {
        Customer customer = booking.getCustomer();
        Show show = booking.getShow();
        System.out.println(booking.getBookingId() + ": " + customer.getName()
                + ", " + show.getMovie() + " at " + show.getStartTime());
    }
}