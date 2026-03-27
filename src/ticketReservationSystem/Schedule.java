package ticketReservationSystem;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.ArrayList;

public class Schedule {
    private String name;
    private String location;
    private LocalDate date;
    private LocalDateTime time;
    private List<Seat> seats;
    private List<Seat> available;

    public Schedule(String name, String location, LocalDate date, LocalDateTime time, int totalSeats) {
        this.name = name;
        this.location = location;
        this.date = date;
        this.time = time;
        this.seats = new ArrayList<>();
        this.available = new ArrayList<>();
        for (int i = 1; i <= totalSeats; i++) {
            seats.add(new Seat("S" + i, SeatClass.ECONOMY));
        }
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public List<Seat> getAvailableSeats() {
        List<Seat> available = new ArrayList<>();
        for (Seat seat : seats) {
            if (!seat.isBooked()) {
                available.add(seat);
            }
        }
        return available;
    }

    public boolean bookSeat(String seatNum) {
        for (Seat seat : seats) {
            if (seat.getSeatNumber().equals(seatNum) && !seat.isBooked()) {
                seat.book();
                return true;
            }
        }
        return false;
    }

    public boolean cancelSeat(String seatNumber) {
        for (Seat seat : seats) {
            if (seat.getSeatNumber().equals(seatNumber) && seat.isBooked()) {
                seat.cancel();
                return true;
            }
        }
        return false;
    }
}