package ticketReservationSystem;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.UUID;

public class BookingImpl implements Booking {

    String bookingId;
    Customer customer;
    LocalDate bookedDate;
    LocalDateTime departureTime;
    List<Seat> seats;
    Schedule schedule;

    public BookingImpl(Customer customer, Schedule schedule, List<Seat> seats) {
        this.bookingId = UUID.randomUUID().toString();
        this.customer = customer;
        this.bookedDate = LocalDate.now();
        this.departureTime = schedule.getTime();
        this.seats = new ArrayList<>(seats);
        this.schedule = schedule;
    }

    @Override
    public String getBookingid() {
        return bookingId;
    }

    @Override
    public String getCustomerid() {
        return customer.userId;
    }

    @Override
    public String getCustomername() {
        return customer.name;
    }

    @Override
    public String getBookingdate() {
        return bookedDate.toString();
    }

    @Override
    public String scheduleDate() {
        return schedule.getDate().toString();
    }

    @Override
    public Seat[] seats() {
        return seats.toArray(new Seat[0]);
    }

    @Override
    public void modify() {
        System.out.println("Booking modified.");
    }

    @Override
    public void cancel() {
        for (Seat seat : seats) {
            schedule.cancelSeat(seat.getSeatNumber());
        }
        //System.out.println("Booking cancelled.");
    }
}
