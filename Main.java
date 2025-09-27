import java.util.*;
import java.io.*;
import java.sql.*;

class Customer {
    String userName, email, password, role;

    Customer() {

    }

    public Customer(String userName, String email,String password) {
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.role = "Customer";
    }

    void setUserHM(Connection con, HashMap<Integer, Customer> userHashMap) throws Exception {
        PreparedStatement pst = con.prepareStatement("SELECT * FROM user WHERE role=?");
        pst.setString(1, "User");
        ResultSet rs = pst.executeQuery();
        while (rs.next()) {
            userHashMap.put(rs.getInt(1), new Customer(rs.getString(2), rs.getString(3), rs.getString(4)));
        }
    }
}

class Admin {
    String userName,email, password, role;

    Admin() {

    }

    public Admin(String userName,String email, String password) {
        this.userName = userName;
        this.email=email;
        this.password = password;
        this.role = "Admin";
    }

    void setAdminHM(Connection con, HashMap<Integer, Admin> adminHashMap) throws Exception {
        PreparedStatement pst = con.prepareStatement("SELECT * FROM user WHERE role=?");
        pst.setString(1, "Admin");
        ResultSet rs = pst.executeQuery();
        while (rs.next()) {
            adminHashMap.put(rs.getInt(1), new Admin(rs.getString(2), rs.getString(3),rs.getString(4)));
        }
    }
}

class Hotel {
    String name;
    double ratings;
    int rentPerNight;
    String location;

    Hotel() {

    }

    public Hotel(String name, double ratings, int rentPerNight, String location) {
        this.name = name;
        this.ratings = ratings;
        this.rentPerNight = rentPerNight;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRatings() {
        return ratings;
    }

    public void setRatings(double ratings) {
        this.ratings = ratings;
    }

    public int getRentPerNight() {
        return rentPerNight;
    }

    public void setRentPerNight(int rentPerNight) {
        this.rentPerNight = rentPerNight;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    void setHotelHM(Connection con, HashMap<Integer, Hotel> hotelMap) throws Exception {
        int i = 1;
        PreparedStatement pst = con.prepareStatement("SELECT * FROM venue WHERE type=?");
        pst.setString(1, "Hotel");
        ResultSet rs = pst.executeQuery();
        while (rs.next()) {
            hotelMap.put(i++, new Hotel(rs.getString(2), rs.getDouble(4), rs.getInt(5), rs.getString(6)));
        }
    }
}

class PartyPlot {
    String name;
    double ratings;
    int perPlateCharge;
    String location;

    PartyPlot() {

    }

    public PartyPlot(String name, double ratings, int perPlateCharge, String location) {
        this.name = name;
        this.ratings = ratings;
        this.perPlateCharge = perPlateCharge;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRatings() {
        return ratings;
    }

    public void setRatings(double ratings) {
        this.ratings = ratings;
    }

    public int getPerPlateCharge() {
        return perPlateCharge;
    }

    public void setPerPlateCharge(int perPlateCharge) {
        this.perPlateCharge = perPlateCharge;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    void setPlotHM(Connection con, HashMap<Integer, PartyPlot> partyPlotMap) throws Exception {
        int i = 1;
        PreparedStatement pst = con.prepareStatement("SELECT * FROM venue WHERE type=?");
        pst.setString(1, "Party Plot");
        ResultSet rs = pst.executeQuery();
        while (rs.next()) {
            partyPlotMap.put(i++, new PartyPlot(rs.getString(2), rs.getDouble(4), rs.getInt(5), rs.getString(6)));
        }
    }

    

}

class Event {

    String name;
    String date;
    double cost;

    Event() {

    }

    public Event(String name, String date, double cost) {
        this.name = name;
        this.date = date;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "Event: " + name + ", Date: " + date + ", Cost: RS." + cost;
    }
}


public class Main {
    public static void main(String[] args) throws Exception {
        Menu();
    }

    static boolean isValidDate(String inputDate) {
        String[] dateParts = inputDate.split("/");

        if (dateParts.length != 3 || dateParts[0].length() != 4 || dateParts[1].length() != 2
                || dateParts[2].length() != 2) {
            System.out.println("Invalid date format. It should be in the format of yyyy/mm/dd");
            return false;
        }

        int day = Integer.parseInt(dateParts[2]);
        int month = Integer.parseInt(dateParts[1]);
        int year = Integer.parseInt(dateParts[0]);

        if (year < 2024 || year > 2025) {
            System.out.println("Year should be 2024 or 2025");
            return false;
        }
        switch (month) {
            case 1: 
            case 3: 
            case 5: 
            case 7: 
            case 8: 
            case 10: 
            case 12: 
                if (day <= 31) {
                    return true;
                } else {
                    System.out.println("There are only 31 days in this month");
                    return false;
                }

            case 4: 
            case 6: 
            case 9: 
            case 11: 
                if (day <= 30) {
                    return true;
                } else {
                    System.out.println("There are only 30 days in this month");
                    return false;
                }
            case 2: 
                if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
                    if (day <= 29) {
                        return true;
                    } else {
                        System.out.println("February has only 29 days in a leap year");
                        return false;
                    }
                } else {
                    if (day <= 28) {
                        return true;
                    } else {
                        System.out.println("February has only 28 days in a non-leap year");
                        return false;
                    }
                }
            default:
                System.out.println("Invalid month entered");
                return false;
        }
    }
    

    public static void Menu() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = DataBaseManagement.getConnection();
        HashMap<Integer, Customer> customerHashMap = new HashMap<>();
        new Customer().setUserHM(con, customerHashMap);
        HashMap<Integer, Admin> adminMap = new HashMap<>();
         new Admin().setAdminHM(con, adminMap);
        HashMap<Integer, Hotel> hotelMap = new HashMap<>();
        new Hotel().setHotelHM(con, hotelMap);
        HashMap<Integer, PartyPlot> partyPlotMap = new HashMap<>();
        new PartyPlot().setPlotHM(con, partyPlotMap);
        BinarySearchTree eventBST = new BinarySearchTree();
        eventBST.setBST(con, eventBST);
        String username="";

        while (true) {
            System.out.print("1.Customer\n2.Admin\n3.Exit\n\nEnter your choice: ");
            int ch = sc.nextInt();
            sc.nextLine();
            switch (ch) {
                case 1:
                    while (true) {
                        System.out.print("\n1.Sign up\n2.Login\n\nEnter your choice: ");
                        int ch1 = sc.nextInt();
                        sc.nextLine();
                        switch (ch1) {

                            case 1:
                                System.out.print("Username: ");
                                username = sc.nextLine();
                                String email;
                                while (true) {
                                    System.out.print("Enter Email: ");
                                    email = sc.nextLine();
                                    if(!email.contains("@") || !email.contains(".") || email.contains(" ")){
                                        System.out.println("Please Enter Valid Email..!");
                                    }else{
                                        break;
                                    }
                                }
                                String password, confirmPassword;
                                while (true) {
                                    while (true) {
                                        System.out.print("Enter Password : ");
                                        password = sc.next();
                                        int c = 0;
                                        sc.nextLine();
                                        for (int i = 0; i < password.length(); i++) {
                                            if (Character.isLetter(password.charAt(i))) {
                                                c++;
                                            }
                                        }
                                        if (password.length() < 8) {
                                            System.out.println("Password length must be greater than 8");
                                        } else if (c == 0) {
                                            System.out.println("Password must contain at least one letter");
                                        } else {
                                            break;
                                        }
                                    }
                                    System.out.print("Confirm Password: ");
                                    confirmPassword = sc.nextLine();

                                    if (password.equals(confirmPassword)) {
                                        break;
                                    }
                                    System.out.print("Invalid....Try Again...!!");

                                }
                                CallableStatement cs1 = con.prepareCall("{call addUser(?,?,?,?)}");
                                cs1.setString(1, username);
                                cs1.setString(2, email);
                                cs1.setString(3, password);
                                cs1.setString(4, "Customer");
                                int r = cs1.executeUpdate();
                                System.out.println(r > 0 ? "Added Successful" : "Failed");
                                Customer user = new Customer(username,email, password);
                                customerHashMap.put(customerHashMap.size() + 1, user);
                                while (true) {
                                    System.out.print(
                                            "\n1.Book Event\n2.Venue Details\n3.Change password\n4.Log Out\n\nEnter your choice: ");
                                    int ch2 = sc.nextInt();
                                    sc.nextLine();
                                    switch (ch2) {
                                        case 1:
                                            System.out.print("Enter your Event name: ");
                                            String eventName = sc.nextLine();

                                            String date;
                                            while (true) {
                                                System.out.print("Enter Event Date(YYYY/MM/DD): ");
                                                date = sc.nextLine();
                                                if (isValidDate(date)) {
                                                    break;
                                                }
                                            }

                                            double bill = 0;
                                            int i = 0;
                                            int pChoice = 0;
                                            int hChoice = 0;
                                            int i1 = 0;
                                            int days = 0, plates = 0;
                                            boolean again = true;

                                            while (true) {
                                                System.out.println(
                                                        "Would you like to choose hotel or party plot?\n1.Hotel\n2.Party Plot");
                                                String choice = sc.nextLine();
                                                if (choice.equalsIgnoreCase("1")) {
                                                    while (true) {
                                                        try {
                                                            System.out.println("How many days? ");
                                                            days = sc.nextInt();
                                                            break;
                                                        } catch (Exception e) {
                                                            System.out.println("Plz Enter Valid Number");
                                                            sc.nextLine();
                                                        }
                                                    }
                                                    for (i = 1; i <= hotelMap.size(); i++) {
                                                        System.out.println((i) + "." + hotelMap.get(i).getName() + " - "
                                                                + hotelMap.get(i).getRentPerNight() + " per night");
                                                    }
                                                    System.out.println(
                                                            "Which hotel would you like to choose (Please select a number): ");
                                                    while (true) {
                                                        try {
                                                            hChoice = sc.nextInt();
                                                            break;
                                                        } catch (Exception e) {
                                                            System.out.println("Plz Enter Valid Number");
                                                            sc.nextLine();
                                                        }
                                                    }
                                                    bill = hotelMap.get(hChoice).getRentPerNight() * days;
                                                    System.out
                                                            .println("Total cost for " + eventName + " event in "
                                                                    + hotelMap.get(hChoice).getName()
                                                                    + " hotel for " + days + " days is: " + bill
                                                                    + " Rs");
                                                    PreparedStatement pst1 = con.prepareStatement(
                                                            "INSERT INTO event(name,date,cost,venue_id) VALUES(?,?,?,?)");
                                                    pst1.setString(1, eventName);
                                                    pst1.setString(2, date);
                                                    pst1.setDouble(3, bill);
                                                    pst1.setInt(4, hChoice);
                                                    int r1 = pst1.executeUpdate();
                                                    System.out.println(r1 > 0 ? "Added Successful" : "Failed");
                                                    eventBST.insertEvent(new Event(eventName, date, bill));

                                                    if (again) {
                                                        try (BufferedWriter writer = new BufferedWriter(
                                                                new FileWriter("HotelBooking.txt", true))) {
                                                            writer.write("-----------------------------------------");
                                                            writer.newLine();
                                                            writer.write("Event Name:" + eventName);
                                                            writer.newLine();
                                                            writer.write("Date:" + date);
                                                            writer.newLine();

                                                            writer.write(
                                                                    "Venue:" + hotelMap.get(hChoice).getName());
                                                            writer.newLine();

                                                            writer.write("Total Cost: " + bill + " Rs");
                                                            writer.newLine();
                                                            writer.write("-----------------------------------------");
                                                            writer.newLine();
                                                            writer.flush();
                                                            writer.close();
                                                        } catch (IOException e) {
                                                            System.out.println(
                                                                    "An error occurred while saving event details: "
                                                                            + e.getMessage());
                                                        }
                                                    }
                                                    break;

                                                } else if (choice.equalsIgnoreCase("2")) {
                                                    while (true) {
                                                        try {
                                                            System.out.println("How many plates for catering? ");
                                                            plates = sc.nextInt();
                                                            break;
                                                        } catch (Exception e) {
                                                            System.out.println("Plz Enter Valid Number");
                                                            sc.nextLine();
                                                        }
                                                    }
                                                    System.out.println(
                                                            "Which party plot would you like to choose (Please select a number between given Number): ");
                                                    for (i1 = 1; i1 <= partyPlotMap.size(); i1++) {
                                                        System.out.println(
                                                                (i1) + "." + partyPlotMap.get(i1).getName() + " - "
                                                                        + partyPlotMap.get(i1).getPerPlateCharge()
                                                                        + " per plate");
                                                    }
                                                    while (true) {
                                                        try {
                                                            pChoice = sc.nextInt();
                                                            break;

                                                        } catch (Exception e) {
                                                            System.out.println("Plz Enter Valid Number");
                                                            sc.nextLine();
                                                        }
                                                    }
                                                    bill = partyPlotMap.get(pChoice).getPerPlateCharge()
                                                            * plates;

                                                    System.out.println(
                                                            "Total cost for " + eventName + " event in "
                                                                    + partyPlotMap.get(pChoice).getName()
                                                                    + " for " + plates + " plates is: " + bill
                                                                    + " Rs");

                                                    PreparedStatement pst2 = con.prepareStatement(
                                                            "INSERT INTO event(name,date,cost,venue_id) VALUES(?,?,?,?)");
                                                    pst2.setString(1, eventName);
                                                    pst2.setString(2, date);
                                                    pst2.setDouble(3, bill);
                                                    pst2.setInt(4, pChoice);
                                                    int r2 = pst2.executeUpdate();
                                                    System.out.println(r2 > 0 ? "Added Successful" : "Failed");
                                                    eventBST.insertEvent(new Event(eventName, date, bill));

                                                    if (again) {
                                                        try (BufferedWriter writer = new BufferedWriter(
                                                                new FileWriter("PartyPlotBooking.txt", true))) {
                                                            writer.write("-----------------------------------------");
                                                            writer.newLine();
                                                            writer.write("Event Name:" + eventName);
                                                            writer.newLine();
                                                            writer.write("Date:" + date);
                                                            writer.newLine();

                                                            writer.write("Venue:"
                                                                    + partyPlotMap.get(pChoice).getName());
                                                            writer.newLine();
                                                            writer.write("Total Cost: " + bill + " Rs");
                                                            writer.newLine();
                                                            writer.write("-----------------------------------------");
                                                            writer.newLine();
                                                            writer.flush();
                                                            writer.close();
                                                        } catch (IOException e) {
                                                            System.out.println(
                                                                    "An error occurred while saving event details: "
                                                                            + e.getMessage());
                                                        }
                                                    }
                                                    break;
                                                }else{
                                                    System.out.println("Wrong choice...!!");
                                                }
                                            }

                                            break;
                                        case 2:
                                            System.out.println(
                                                    "\n---------------------------------------------------------------------------");
                                            System.out.println("Avalaible Hotel:");
                                            System.out.println(
                                                    "---------------------------------------------------------------------------\n");

                                            for (int j = 1; j <= hotelMap.size(); j++) {
                                                System.out.println((j) + "." + hotelMap.get(j).getName() + " - "
                                                        + hotelMap.get(j).getRentPerNight() + " per night");
                                            }
                                            System.out.println(
                                                    "---------------------------------------------------------------------------");
                                            System.out.println(
                                                    "\n---------------------------------------------------------------------------");

                                            System.out.println("\nAvalaible Party Plot:\n");
                                            System.out.println(
                                                    "---------------------------------------------------------------------------\n");

                                            for (int j1 = 1; j1 <= partyPlotMap.size(); j1++) {
                                                System.out.println(
                                                        (j1) + "." + partyPlotMap.get(j1).getName() + " - "
                                                                + partyPlotMap.get(j1).getPerPlateCharge()
                                                                + " per plate");
                                            }
                                            System.out.println(
                                                    "\n---------------------------------------------------------------------------");

                                            break;
                                        case 3:
                                            System.out.println("Enter new password to change:");
                                            String password11 = sc.nextLine();
                                            System.out.print("Confirm Password: ");
                                            String confirmPassword11 = sc.nextLine();
                                            PreparedStatement pst3 = con
                                                    .prepareStatement("Update user set password=? where username=?");

                                            if (!(password11.equals(confirmPassword11))) {
                                                System.out.println("Invalid....Try Again...!!");
                                                break;
                                            } else {
                                                pst3.setString(1, username);
                                                pst3.setString(2, password11);
                                                int r1 = pst3.executeUpdate();
                                                System.out.println((r1 > 0) ? "Updated Successfully" : "Updation Fail");
                                            }
                                        case 4:
                                            Menu();
                                            break;
                                        default:
                                            System.out.println("Invalid Choice..!!");
                                    }
                                }

                            case 2:
                                while (true) {
                                    System.out.println("Username: ");
                                    String username1 = sc.nextLine();
                                    System.out.println("Password: ");
                                    String password1 = sc.nextLine();
                                    PreparedStatement pst1 = con.prepareStatement("Select * from User where username=? and password=?");
                                    pst1.setString(1, username1);
                                    pst1.setString(2, password1);
                                    ResultSet rs = pst1.executeQuery();
                                    if (rs.next()) {
                                        break;
                                    }
                                    System.out.println("Invalid Password..!");
                                }
                    

                                while (true) {
                                    System.out.print(
                                            "\n1.Book Event\n2.Venue Details\n3.Change password\n4.Log Out\n\nEnter your choice: ");
                                    int ch2 = sc.nextInt();
                                    sc.nextLine();
                                    switch (ch2) {
                                        case 1:

                                            System.out.print("Enter your Event name: ");
                                            String eventName = sc.nextLine();

                                            String date;
                                            while (true) {
                                                System.out.print("Enter Birth_Date (YYYY/MM/DD): ");
                                                date = sc.nextLine();
                                                if (isValidDate(date)) {
                                                    break;
                                                }
                                            }

                                            double totalCost = 0;
                                            int i = 0;
                                            int partyPlotChoice = 0;
                                            int hotelChoice = 0;
                                            int i1 = 0;
                                            int days = 0, plates = 0;
                                            boolean again = true;
                                            // boolean f1 = false, again = false;

                                            while (true) {
                                                System.out.println(
                                                        "Would you like to choose hotel or party plot?\n1.Hotel\n2.Party Plot");
                                                String choice = sc.nextLine();
                                                if (choice.equalsIgnoreCase("1")) {
                                                    while (true) {
                                                        try {
                                                            System.out.println("How many days? ");
                                                            days = sc.nextInt();
                                                            break;
                                                        } catch (Exception e) {
                                                            System.out.println("Plz Enter Valid Number");
                                                            sc.nextLine();
                                                        }
                                                    }
                                                    for (i = 1; i <= hotelMap.size(); i++) {
                                                        System.out.println((i) + "." + hotelMap.get(i).getName() + " - "
                                                                + hotelMap.get(i).getRentPerNight() + " per night");
                                                    }
                                                    System.out.println(
                                                            "Which hotel would you like to choose (Please select a number): ");
                                                    while (true) {
                                                        try {
                                                            hotelChoice = sc.nextInt();
                                                            break;
                                                        } catch (Exception e) {
                                                            System.out.println("Plz Enter Valid Number");
                                                            sc.nextLine();
                                                        }
                                                    }
                                                    totalCost = hotelMap.get(hotelChoice).getRentPerNight() * days;
                                                    System.out
                                                            .println("Total cost for " + eventName + " event in "
                                                                    + hotelMap.get(hotelChoice).getName()
                                                                    + " hotel for " + days + " days is: " + totalCost
                                                                    + " Rs");
                                                    PreparedStatement pst1 = con.prepareStatement(
                                                            "INSERT INTO event(name,date,cost,venue_id) VALUES(?,?,?,?)");
                                                    pst1.setString(1, eventName);
                                                    pst1.setString(2, date);
                                                    pst1.setDouble(3, totalCost);
                                                    pst1.setInt(4, hotelChoice);

                                                    int r1 = pst1.executeUpdate();
                                                    System.out.println(r1 > 0 ? "Added Successful" : "Failed");
                                                    eventBST.insertEvent(new Event(eventName, date, totalCost));

                                                    if (again) {
                                                        try (BufferedWriter writer = new BufferedWriter(
                                                                new FileWriter("HotelBooking.txt", true))) {
                                                            writer.write("-----------------------------------------");
                                                            writer.newLine();
                                                            writer.write("Event Name:" + eventName);
                                                            writer.newLine();
                                                            writer.write("Date:" + date);
                                                            writer.newLine();

                                                            writer.write(
                                                                    "Venue:" + hotelMap.get(hotelChoice).getName());
                                                            writer.newLine();

                                                            writer.write("Total Cost: " + totalCost + " Rs");
                                                            writer.newLine();
                                                            writer.write("-----------------------------------------");
                                                            writer.newLine();
                                                            writer.flush();
                                                            writer.close();
                                                        } catch (IOException e) {
                                                            System.out.println(
                                                                    "An error occurred while saving event details: "
                                                                            + e.getMessage());
                                                        }
                                                    }
                                                    break;

                                                } else if (choice.equalsIgnoreCase("2")) {
                                                    while (true) {
                                                        try {
                                                            System.out.println("How many plates for catering? ");
                                                            plates = sc.nextInt();
                                                            break;
                                                        } catch (Exception e) {
                                                            System.out.println("Plz Enter Valid Number");
                                                            sc.nextLine();
                                                        }
                                                    }
                                                    System.out.println(
                                                            "Which party plot would you like to choose (Please select a number between Number): ");
                                                    for (i1 = 1; i1 <= partyPlotMap.size(); i1++) {
                                                        System.out.println(
                                                                (i1) + "." + partyPlotMap.get(i1).getName() + " - "
                                                                        + partyPlotMap.get(i1).getPerPlateCharge()
                                                                        + " per plate");
                                                    }
                                                    while (true) {
                                                        try {
                                                            partyPlotChoice = sc.nextInt();
                                                            break;

                                                        } catch (Exception e) {
                                                            System.out.println("Plz Enter Valid Number");
                                                            sc.nextLine();
                                                        }
                                                    }
                                                    totalCost = partyPlotMap.get(partyPlotChoice).getPerPlateCharge()
                                                            * plates;
                                                    System.out.println(
                                                            "Total cost for " + eventName + " event in "
                                                                    + partyPlotMap.get(partyPlotChoice).getName()
                                                                    + " for " + plates + " plates is: " + totalCost
                                                                    + " Rs");

                                                
                                                    PreparedStatement pst2 = con.prepareStatement(
                                                            "INSERT INTO event(name,date,cost,venue_id) VALUES(?,?,?,?)");
                                                    pst2.setString(1, eventName);
                                                    pst2.setString(2, date);
                                                    pst2.setDouble(3, totalCost);
                                                    pst2.setInt(4, partyPlotChoice);
                                                    int r2 = pst2.executeUpdate();
                                                    System.out.println(r2 > 0 ? "Added Successful" : "Failed");
                                                    eventBST.insertEvent(new Event(eventName, date, totalCost));

                                                    if (again) {
                                                        try (BufferedWriter writer = new BufferedWriter(
                                                                new FileWriter("PartyPlotBooking.txt", true))) {
                                                            writer.write("-----------------------------------------");
                                                            writer.newLine();
                                                            writer.write("Event Name:" + eventName);
                                                            writer.newLine();
                                                            writer.write("Date:" + date);
                                                            writer.newLine();

                                                            writer.write("Venue:"
                                                                    + partyPlotMap.get(partyPlotChoice).getName());
                                                            writer.newLine();
                                                            writer.write("Total Cost: " + totalCost + " Rs");
                                                            writer.newLine();
                                                            writer.write("-----------------------------------------");
                                                            writer.newLine();
                                                            writer.flush();
                                                            writer.close();
                                                        } catch (IOException e) {
                                                            System.out.println(
                                                                    "An error occurred while saving event details: "
                                                                            + e.getMessage());
                                                        }

                                                    }

                                                    break;
                                                }
                                            }

                                            break;
                                        case 2:
                                            System.out.println(
                                                    "\n---------------------------------------------------------------------------");
                                            System.out.println("Avalaible Hotel:");
                                            System.out.println(
                                                    "---------------------------------------------------------------------------");

                                            for (int j = 1; j <= hotelMap.size(); j++) {
                                                System.out.println((j) + "." + hotelMap.get(j).getName() + " - "
                                                        + hotelMap.get(j).getRentPerNight() + " per night");
                                            }
                                            System.out.println(
                                                    "---------------------------------------------------------------------------");
                                            System.out.println(
                                                    "\n---------------------------------------------------------------------------");

                                            System.out.println("Avalaible Party Plot:");
                                            System.out.println(
                                                    "---------------------------------------------------------------------------");

                                            for (int j1 = 1; j1 <= partyPlotMap.size(); j1++) {
                                                System.out.println(
                                                        (j1) + "." + partyPlotMap.get(j1).getName() + " - "
                                                                + partyPlotMap.get(j1).getPerPlateCharge()
                                                                + " per plate");
                                            }
                                            System.out.println(
                                                    "\n---------------------------------------------------------------------------");

                                            break;
                                        case 3:
                                            System.out.println("Enter new password:");
                                            String password11 = sc.nextLine();
                                            System.out.print("Confirm Password: ");
                                            String confirmPassword11 = sc.nextLine();
                                            PreparedStatement pst3 = con.prepareStatement("Update user set password=? where username=?");
                                            if (!(password11.equals(confirmPassword11))) {
                                                System.out.print("Invalid....Try Again...!!");

                                            } else {
                                                pst3.setString(1, username);
                                                pst3.setString(2, password11);
                                                int r1 = pst3.executeUpdate();
                                                System.out.println((r1 > 0) ? "Updation done" : "Updation fail");
                                            }
                                        case 4:
                                            Menu();
                                            break;
                                        default:
                                            System.out.println("Invalid Choice..!!");
                                    }
                                }

                            case 3:
                                sc.close();
                                System.exit(0);
                            default:
                                System.out.println("Invalid Choice..!!");
                                break;
                        }
                    }
                case 2:
                    while (true) {
                        System.out.println("Username: ");
                        username = sc.nextLine();
                        System.out.println("Password: ");
                        String password = sc.nextLine();
                        PreparedStatement pst1 = con.prepareStatement("Select * from User where username=? and password=?");
                        pst1.setString(1, username);
                        pst1.setString(2, password);
                        ResultSet rs = pst1.executeQuery();
                        if (rs.next()) {
                            break;
                        }
                        System.out.println("Invalid Password..!");
                    }

                    while (true) {
                        System.out
                                .print("\n1.Add New Admin\n2.Add Hotel\n3.Add Paty Plot\n4.Show Bookings\n5.Change password\n6.Log Out\n\nEnter your choice: ");
                        int ch2 = sc.nextInt();
                        sc.nextLine();
                        switch (ch2) {
                            case 1:
                                System.out.print("Username: ");
                                String Nusername = sc.nextLine();
                                String email;
                                while (true) {
                                    System.out.print("Enter Email: ");
                                    email = sc.nextLine();
                                    if(!email.contains("@") && !email.contains(".") && email.contains(" ")){
                                        System.out.println("Please Enter Valid Email..!");
                                    }else{
                                        break;
                                    }
                                }

                                String password, confirmPassword;
                                while (true) {
                                    System.out.print("Password: ");
                                    password = sc.nextLine();
                                    System.out.print("Confirm Password: ");
                                    confirmPassword = sc.nextLine();

                                    if (password.equals(confirmPassword)) {
                                        break;
                                    }
                                    System.out.print("Invalid....Try Again...!!");

                                }
                                CallableStatement cs = con.prepareCall("{call addUser(?,?,?,?)}");
                                cs.setString(1, Nusername);
                                cs.setString(2, email);
                                cs.setString(3, password);
                                cs.setString(4, "Admin");
                                int r = cs.executeUpdate();
                                System.out.println(r > 0 ? "Added Successful" : "Failed");
                                Admin admin = new Admin(username,email, password);
                                adminMap.put(customerHashMap.size() + 1, admin);
                                break;
                            case 2:
                                System.out.println("Enter Hotel details:\n");

                                System.out.print("Enter Name of Hotel: ");
                                String hotelName = sc.next();

                                System.out.print("Rating(out of 10): ");
                                double rating = sc.nextDouble();

                                System.out.print("Price: ");
                                int price = sc.nextInt();
                                sc.nextLine(); 

                                System.out.print("Address: ");
                                String address = sc.nextLine();

                                int hotelId = hotelMap.size() + 1;

                                PreparedStatement pst1 = con
                                        .prepareStatement(
                                                "INSERT INTO venue(name,type,ratings,cost,location) VALUES(?,?,?,?,?)");
                                pst1.setString(1, hotelName);
                                pst1.setString(2, "Hotel");
                                pst1.setDouble(3, rating);
                                pst1.setInt(4, price);
                                pst1.setString(5, address);
                                int r1 = pst1.executeUpdate();
                                System.out.println(r1 > 0 ? "Hotel added successfully!" : "Failed");
                                Hotel hotel = new Hotel(hotelName, rating, price, address);

                                hotelMap.put(hotelId, hotel);
                                break;
                            case 3:
                                System.out.print("Enter Name PartyPlot: ");
                                String PlotName = sc.next();

                                System.out.print("Rating(out of 10): ");
                                double rating1 = sc.nextDouble();

                                System.out.print("Charge per Plate: ");
                                int price1 = sc.nextInt();

                                sc.nextLine(); 

                                System.out.print("Address: ");
                                String address1 = sc.nextLine();

                                int plotId = partyPlotMap.size() + 1;

                                PreparedStatement pst2 = con
                                        .prepareStatement(
                                                "INSERT INTO venue(name,type,ratings,cost,location) VALUES(?,?,?,?,?)");
                                pst2.setString(1, PlotName);
                                pst2.setString(2, "Party Plot");
                                pst2.setDouble(3, rating1);
                                pst2.setInt(4, price1);
                                pst2.setString(5, address1);
                                int r2 = pst2.executeUpdate();

                                System.out.println(r2 > 0 ? "Hotel added successfully!" : "Failed");
                                PartyPlot partyPlot = new PartyPlot(PlotName, rating1, price1, address1);

                                partyPlotMap.put(plotId, partyPlot);
                                break;

                            case 4:
                                eventBST.displayEvent();
                                break;
                            case 5:
                                System.out.println("Enter password to change:");
                                String upassword = sc.nextLine();
                                System.out.print("Confirm Password: ");
                                String uconfirmPassword = sc.nextLine();

                                PreparedStatement pst3 = con.prepareStatement("Update user set password=? where username=?");
                                if (!(upassword.equals(uconfirmPassword))) {
                                    System.out.println("Invalid....Try Again...!!");
                                    break;
                                } else {
                                    pst3.setString(1, username);       
                                    pst3.setString(1, upassword);  
                                    int r3 = pst3.executeUpdate();
                                    System.out.println((r3 > 0) ? "Updated Successfully" : "Updated Failed");
                                }
                                break;

                            case 6:
                                Menu();
                                break;
                            default:
                                System.out.println("Invalid Choice....!");
                        }
                    }
                default:
                    System.out.println("Invalid Choice..!!");
                    break;
            }
        }
    }

    
}





