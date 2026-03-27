package ticketReservationSystem;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TicketSystem {

    private static TicketSystem instance;
    Map<String, User> login;
    Map<String, Schedule> schedules;
    Map<String, Booking> bookings;

    private TicketSystem() {
        login = new HashMap<>();
        schedules = new HashMap<>();
        bookings = new HashMap<>();
        Schedule s1 = new Schedule("flight to chennai", "madurai", LocalDate.now().plusDays(1), LocalDateTime.now().plusDays(1).withHour(10), 100);
		Schedule s2 = new Schedule("flight to madurai", "chennai", LocalDate.now().plusDays(1), LocalDateTime.now().plusDays(7).withHour(2), 70);
		Schedule s3 = new Schedule("flight to delhi", "chennai", LocalDate.now().plusDays(1), LocalDateTime.now().plusDays(3).withHour(6), 150);
        schedules.put(s1.getName(), s1);
		schedules.put(s2.getName(), s2);
		schedules.put(s3.getName(), s3);
    }

    public static TicketSystem getInstance() {
        if (instance == null) {
            instance = new TicketSystem();
        }
        return instance;
    }

    public void modifySchedule(User user, Schedule schedule, LocalDate modifiedDate, LocalDateTime modifiedTime) {
        if (user instanceof Admin) {
            Schedule modify = schedules.get(schedule.getName());
            System.out.println("Schedule modified.");
        }
    }

    public void addSchedule(Schedule schedule) {
        schedules.put(schedule.getName(), schedule);
    }

    public Booking bookTicket(Customer customer, Schedule schedule, List<Seat> seats) {
        Booking booking = new BookingImpl(customer, schedule, seats);
        bookings.put(booking.getBookingid(), booking);

        return booking;
    }

    public void registerUser(Customer customer) {
        login.put(customer.getEmail(), customer);
    }

    public User loginUser(String email, String password) {
        User user = login.get(email);
        if (user instanceof Customer && ((Customer) user).password.equals(password)) {
            return user;
        }
        return null;
    }

    public Schedule getSchedule(String name) {
        return schedules.get(name);
    }

    public Booking getBooking(String id) {
        return bookings.get(id);
    }

	public void modifybooking(String schedulename ){
		//Schedule schedule = 
	}

    public void cancelBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking != null) {
            booking.cancel();
            Customer customer = (Customer) login.get(booking.getCustomerid());
            if (customer != null) {
                System.out.println("booking cancelled");
            }
            bookings.remove(bookingId);
        }
    }
}
