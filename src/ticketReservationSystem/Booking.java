package ticketReservationSystem;

public interface Booking {

	public String getBookingid();
	public String getCustomerid();
	public String getCustomername();
	public String getBookingdate();
	public String scheduleDate();
	public Seat[] seats();
	public void modify();
	public void cancel();
}
