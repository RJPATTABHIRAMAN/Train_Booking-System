public  class Passenger {
    String name;

    int age;

    String gender;

    String berthPreference; // Lower, Upper or Middle;

    String allottedBerth;

    String ticketID; // importent for cancellng ticket
    public Passenger(String name, int age, String gender, String berthPreference, String allocatedBerth, String ticketId)
    {
        this.name  = name;
        this.age = age;
        this.gender = gender;
        this.berthPreference = berthPreference;
        this.allottedBerth  = allocatedBerth; // ✅ match parameter
        this.ticketID = ticketId;            // ✅ match parameter
    }

    @Override
    public String toString() {
        return "Ticket ID:" + ticketID+",Name: " + name + ", Age: " + age + ", Gender: "+ gender + ", Berth: " + allottedBerth;

    }
}