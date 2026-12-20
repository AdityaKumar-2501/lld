class Booking {
    private final String bookingId;
    private final double totalAmount;
    private BookingStatus status;

    // The associations: references to a Customer and a Show that already exist
    private final Customer customer;
    private final Show show;

    public Booking(String bookingId, Customer customer, Show show, double totalAmount) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.show = show;
        this.totalAmount = totalAmount;
        this.status = BookingStatus.PENDING_PAYMENT;
    }

    public String getBookingId() {
        return bookingId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Show getShow() {
        return show;
    }

    public BookingStatus getStatus() {
        return status;
    }
}