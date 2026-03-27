package ticketReservationSystem;

public class Customer implements User{
    String userId;
    String name;
    String password;
    String email;
    String phone;
    Role role;

    public Customer(String name, String email, String password, String phone) {
        this.userId = email; 
        this.name = name;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.role = Role.CUSTOMER;
    }

    public String getUserId() { 
        return userId; 
    }
    public String getName() { 
        return name; 
    }
    public String getEmail() { 
        return email; 
    }
    public String getPhone() { 
        return phone; 
    }
}
