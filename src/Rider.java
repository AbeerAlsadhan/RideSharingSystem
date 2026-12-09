/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
public class Rider extends Person implements IRider {

    private String Email;
    private String HomeCity;

    public Rider(int id, String name, String email,
                 String phoneNumber, String homeCity) {
        super(id, name, phoneNumber);
        this.Email = email;
        this.HomeCity = homeCity;
    }

    // Returns the rider's email address.
    public String getEmail() {
        return Email;
    }

    // Returns the rider's home city.
    public String getHomeCity() {
        return HomeCity;
    }

    // Compares riders by ID (negative, zero, or positive).
    @Override
    public int compareTo(IRider other) {
        return this.id - other.getId();
    }

    @Override
    public String toString() {
        return "Rider[" + super.toString() + ", Email: " + Email + ", HomeCity: " + HomeCity + "]";
    }
}
