package ticketReservationSystem;

import java.util.Map;

public class Report {
    private TicketSystem system;

    public Report(TicketSystem system) {
        this.system = system;
    }

    public void generateSalesReport() {
        System.out.println("Total Schedules: " + system.schedules.size());
        System.out.println("Total Bookings: " + system.bookings.size());
    }

    public void generateCustomerReport() {
        System.out.println("Total Users: " + system.login.size());
    }
}