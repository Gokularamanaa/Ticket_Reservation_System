package ticketReservationSystem;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        TicketSystem system = TicketSystem.getInstance();
        boolean flag = true;
        Scanner sc = new Scanner(System.in);
        User currentUser = null;
        System.out.println("Welcome To Ticket Booking System");
        while (flag) {

            System.out.println("Select 1 for Sign up");
            System.out.println("Select 2 for Login");
            System.out.println("Select 3 for View Schedule");
            System.out.println("Select 4 for Book tickets");
            System.out.println("Select 5 for View Receipt");
            System.out.println("Select 6 for Cancel booking");
			System.out.println("Select 7 for Exit");

            System.out.println("Enter your operation:");
            int val = sc.nextInt();
            sc.nextLine(); 

            switch (val) {
                case 1:
                    System.out.println("Enter Name:");
                    String name = sc.nextLine();
                    System.out.println("Enter Email:");
                    String email = sc.nextLine();
                    System.out.println("Enter Password:");
                    String password = sc.nextLine();
                    System.out.println("Enter Phone:");
                    String phone = sc.nextLine();
                    Customer newUser = new Customer(name, email, password, phone);
                    system.registerUser(newUser);
                    System.out.println("User registered successfully.");
                    break;

                case 2:
                    System.out.println("Enter Email:");
                    String loginEmail = sc.nextLine();
                    System.out.println("Enter Password:");
                    String loginPassword = sc.nextLine();
                    currentUser = system.loginUser(loginEmail, loginPassword);
                    if (currentUser != null) {
                        System.out.println("Login successful.");
                    } else {
                        System.out.println("Invalid credentials.Confirm whether registered");
                    }
                    break;

                case 3:
                    System.out.println("Enter Schedule Name:");
                    String scheduleName = sc.nextLine();
                    Schedule schedule = system.getSchedule(scheduleName);
                    if (schedule != null) {
                        System.out.println("Schedule: " + schedule.getName() + " at " + schedule.getLocation() + " on " + schedule.getDate());
                        System.out.println("Available Seats: " + schedule.getAvailableSeats().size());
                    } else {
                        System.out.println("Schedule not found.");
                    }
                    break;

                case 4:
                    if (currentUser != null) {
                        System.out.println("Enter Schedule Name:");
                        String bookScheduleName = sc.nextLine();
                        Schedule bookSchedule = system.getSchedule(bookScheduleName);
                        if (bookSchedule != null) {
                            List<Seat> availableSeats = bookSchedule.getAvailableSeats();
                            if (!availableSeats.isEmpty()) {
                                System.out.println("Available Seats:");
                                for (int i = 0; i < availableSeats.size(); i++) {
                                    System.out.println((i + 1) + ". " + availableSeats.get(i).getSeatNumber());
                                }
                                System.out.println("Enter seat number to book:");
                                String seatNum = sc.nextLine();
                                List<Seat> selectedSeats = new ArrayList<>();
                                for (Seat s : availableSeats) {
                                    if (s.getSeatNumber().equals(seatNum)) {
                                        selectedSeats.add(s);
                                        bookSchedule.bookSeat(seatNum);
                                        break;
                                    }
                                }
                                if (!selectedSeats.isEmpty()) {
                                    Booking booking = system.bookTicket((Customer) currentUser, bookSchedule, selectedSeats);
                                    System.out.println("Booking successful. Booking ID: " + booking.getBookingid());
                                } else {
                                    System.out.println("Seat not available.");
                                }
                            } else {
                                System.out.println("No seats available.");
                            }
                        } else {
                            System.out.println("Schedule not found.");
                        }
                    } else {
                        System.out.println("Please login as customer.");
                    }
                    break;

                case 5:
                    if (currentUser != null) {
                        System.out.println("Enter Booking ID:");
                        String bookingId = sc.nextLine();
                        Booking booking = system.getBooking(bookingId);
                        if (booking != null && booking.getCustomerid().equals(((Customer) currentUser).getUserId())) {
                            System.out.println("Receipt:");
                            System.out.println("Booking ID: " + booking.getBookingid());
                            System.out.println("Customer: " + booking.getCustomername());
                            System.out.println("Date: " + booking.getBookingdate());
                            System.out.println("Schedule Date: " + booking.scheduleDate());
                            System.out.println("Seats: ");
                            for (Seat s : booking.seats()) {
                                System.out.println(s.getSeatNumber());
                            }
                        } else {
                            System.out.println("Booking not found or not yours.");
                        }
                    } else {
                        System.out.println("Please login.");
                    }
                    break;

                case 6:
                    if (currentUser != null) {
                        System.out.println("Enter Booking ID to cancel:");
                        String cancelId = sc.nextLine();
                        system.cancelBooking(cancelId);
                        System.out.println("Booking cancelled.");
                    } else {
                        System.out.println("Please login.");
                    }
                    break;

                case 7:
                    flag = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
        sc.close();
    }
}
