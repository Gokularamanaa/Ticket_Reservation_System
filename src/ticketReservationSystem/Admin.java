package ticketReservationSystem;

public class Admin implements User {
    String adminId;
    String name;
    String email;
    Role role;

    public Admin(String name, String email) {
        this.adminId = email;
        this.name = name;
        this.email = email;
        this.role = Role.ADMIN;
    }

    public void modifySchedule(Schedule schedule) {
        System.out.println("Schedule modified by admin.");
    }

    public String getAdminId() { 
        return adminId; 
    }
    public String getName() { 
        return name; 
    }
}
