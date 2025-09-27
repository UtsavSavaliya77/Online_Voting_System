import java.util.*;
import java.sql.*;
import java.io.*;

class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:4306/gp";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    // private static final String Driver = "con.mysql.jdbc.Driver";

    public static Connection getConnection() throws Exception {
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
        return con;
    }
}

class User {
    int User_id;
    String FName;
    String LName;
    int Age;
    String Phone_No;
    String Birth_Date;
    String Address;
    String Gender;
    boolean Status;
    String Password;
    String VoterID;

    User() {}

    public User(String Fname, String Lname, int age, String phone_No, String birth_Date, String address, String gender, Boolean status, String password, String voterId) {
        FName = Fname;
        LName = Lname;
        Age = age;
        Phone_No = phone_No;
        Birth_Date = birth_Date;
        Address = address;
        Gender = gender;
        Status = status;
        Password=password;
        VoterID = voterId;
    }

    String generateVoterID(String name) {
        Random random = new Random();
        int randomNumber = 1 + random.nextInt(100);
        return name + randomNumber;
    }

    void setUserLL() throws Exception {
        PreparedStatement pst = DatabaseConnection.getConnection().prepareStatement("SELECT * FROM user");
        ResultSet rs = pst.executeQuery();
        while (rs.next()) {
            String fname = rs.getString(2);
            String lname = rs.getString(3);
            int Age = rs.getInt(4);
            String phoneNo = rs.getString(5);
            String birthDate = rs.getString(6);
            String address = rs.getString(7);
            String gender = rs.getString(8);
            Boolean status = rs.getBoolean(9);
            String password = rs.getString(10);
            String voterId = rs.getString(11);
            insertAtLast(new User(fname, lname, Age, phoneNo, birthDate, address, gender, status, password, voterId));
        }
    }

    boolean isValidPassword(String voterId,String password) throws Exception{
        PreparedStatement pst = DatabaseConnection.getConnection().prepareStatement("SELECT * FROM user WHERE voterid=? AND password=?");
        pst.setString(1, voterId);
        pst.setString(2, password);
        ResultSet rs = pst.executeQuery();
        if(rs.next()){
            return true;
        }
        return false;
    }

    public int getAge() {
        return Age;
    }

    public String getFName() {
        return FName;
    }

    public String getLName() {
        return LName;
    }

    public String getPhone_No() {
        return Phone_No;
    }

    public String getBirth_Date() {
        return Birth_Date;
    }

    public String getAddress() {
        return Address;
    }

    public String getGender() {
        return Gender;
    }

    public String getVoterID() {
        return VoterID;
    }

    public void setPhone_No(String phone_No) {
        Phone_No = phone_No;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public boolean isStatus() {
        return Status;
    }

    public void setStatus(boolean status) {
        Status = status;
    }
    
    public String getPassword() {
        return Password;
    }

    @Override
    public String toString() {
        return "User [User_id=" + User_id + ", Name=" + FName + " " + LName +", Age=" + Age + ", Phone_No=" + Phone_No
                + ", Birth_Date=" + Birth_Date + ", Address=" + Address + ", Gender=" + Gender + ", Status=" + Status
                + ", VoterID=" + VoterID + "]";
    }

    public void addUser(User user) throws Exception {
        Connection connection = DatabaseConnection.getConnection();
        String query = "INSERT INTO user (First_Name,Last_Name,Age,Phone_No,Birth_Date,Address,Gender,Status,Password,VoterID) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(query);
        ps.setString(1, user.getFName());
        ps.setString(2, user.getLName());
        ps.setInt(3, user.getAge());
        ps.setString(4, user.getPhone_No());
        ps.setString(5, user.getBirth_Date());
        ps.setString(6, user.getAddress());
        ps.setString(7, user.getGender());
        ps.setBoolean(8, user.isStatus());
        ps.setString(9, user.getPassword());
        ps.setString(10, user.getVoterID());
        ps.executeUpdate();
    }

    public void removeUser(String v) throws Exception {
        Connection connection = DatabaseConnection.getConnection();
        String sql= "Delete from user where VoterID=?";
        PreparedStatement pst =connection.prepareStatement(sql);
        pst.setString(1,v); 
        pst.executeUpdate();
    }

    class node {
        node next;
        User u;

        node(User u) {
            this.u = u;
            next = null;
        }
    }

    node first = null;

    void insertAtLast(User u) {
        if (first == null) {
            first = new node(u);
        } else {
            node n = new node(u);
            node temp = first;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = n;
        }
    }

    void display() {
        node temp = first;
        while (temp != null) {
            System.out.println("----------------------------\n Name: " + temp.u.FName + " " + temp.u.LName + "\nAge: " + temp.u.Age + "\nPhone_No: " + temp.u.Phone_No
                    + "\nBirth_date: " + temp.u.Birth_Date + "\nAddress: " + temp.u.Address + "\nGender: "
                    + temp.u.Gender + "\nVoterID: " + temp.u.VoterID + "\n----------------------------");
            temp = temp.next;
        }
    }

    void updateName(String FN, String LN, String V) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "Update user SET First_Name=?, Last_Name=? where VoterID = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, FN);
        ps.setString(2, LN);
        ps.setString(3, V);
        ps.executeUpdate();
    }

    void updatePhonenumber(String N, String V) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "Update user SET Phone_No=? where VoterID = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, N);
        ps.setString(2, V);
        ps.executeUpdate();
    }

    void updateAddress(String N, String V) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "Update user SET Address=? where VoterID = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, N);
        ps.setString(2, V);
        ps.executeUpdate();
    }

    void updateBirth_Date(String N, String V) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "Update user SET Birth_Date=? where VoterID = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, N);
        ps.setString(2, V);
        ps.executeUpdate();
    }
}

class Candidate {
    int Candidate_id;
    String cFName;
    String cLName;
    int cAge;
    String cPhone_No;
    String cBirth_Date;
    String cAddress;
    String cGender;
    String Party;
    String Edu_Qua;
    String CandidateID;
    String Password;

    Candidate() {}

    public Candidate(String Fname, String Lname, int age, String phone_No, String birth_Date, String address, String gender, String party, String edu_Qua, String Password) {
        cFName = Fname;
        cLName = Lname;
        cAge = age;
        cPhone_No = phone_No;
        cBirth_Date = birth_Date;
        cAddress = address;
        cGender = gender;
        Party = party;
        Edu_Qua = edu_Qua;
        CandidateID = generateCandidateID(Fname + Lname);
        this.Password=Password;
    }

    private String generateCandidateID(String name) {
        Random random = new Random();
        int randomNumber = 1 + random.nextInt(100);
        return name + randomNumber;
    }

    public void setCandidateLL() throws Exception {
        PreparedStatement pst = DatabaseConnection.getConnection().prepareStatement("SELECT * FROM candidate");
        ResultSet rs = pst.executeQuery();
        while (rs.next()) {
            String Fname = rs.getString(2);
            String Lname = rs.getString(3);
            int Age = rs.getInt(4);
            String phoneNo = rs.getString(5);
            String birthDate = rs.getString(6);
            String address = rs.getString(7);
            String gender = rs.getString(8);
            String party = rs.getString(9);
            String eduQua = rs.getString(10);
            String Password=rs.getString(12);
            insertAtLast(new Candidate(Fname, Lname, Age, phoneNo, birthDate, address, gender, party, eduQua, Password));
        }
    }

    boolean isValidPassword(String candidateId,String password) throws Exception{
        PreparedStatement pst = DatabaseConnection.getConnection().prepareStatement("SELECT * FROM candidate WHERE candidateid=? AND password=?");
        pst.setString(1, candidateId);
        pst.setString(2, password);
        ResultSet rs = pst.executeQuery();
        if(rs.next()){
            return true;
        }
        return false;
    }

    public String getcFName() {
        return cFName;
    }

    public String getcLName() {
        return cLName;
    }

    public int getcAge() {
        return cAge;
    }

    public String getcPhone_No() {
        return cPhone_No;
    }

    public String getcBirth_Date() {
        return cBirth_Date;
    }

    public String getcAddress() {
        return cAddress;
    }

    public String getcGender() {
        return cGender;
    }

    public String getParty() {
        return Party;
    }

    public String getEdu_Qua() {
        return Edu_Qua;
    }

    public String getCandidateID() {
        return CandidateID;
    }

    public void setPhone_No(String phone_No) {
        cPhone_No = phone_No;
    }

    public void setAddress(String address) {
        cAddress = address;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    @Override
    public String toString() {
        return "Candidate [Candidate_id=" + Candidate_id + ", Name=" + cFName + " " + cLName +", Age=" + cAge + ", Phone_No="
                + cPhone_No
                + ", Birth_Date=" + cBirth_Date + ", Address=" + cAddress + ", Gender=" + cGender + ", Party=" + Party
                + ", Edu_Qua=" + Edu_Qua + ", CandidateID=" + CandidateID + "]";
    }

    class node {
        node next;
        Candidate c;

        node(Candidate c) {
            this.c = c;
            next = null;
        }
    }

    node first = null;

    void insertAtLast(Candidate c) {
        if (first == null) {
            first = new node(c);
        } else {
            node n = new node(c);
            node temp = first;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = n;
        }
    }

    void display() {
        node temp = first;
        while (temp != null) {
            System.out.println("\n-----------------------------" + "\nName: " + temp.c.cFName + " " + temp.c.cLName + "\nAge: " + temp.c.cAge + "\nPhone_No: " + temp.c.cPhone_No
                    + "\nBirth_date: " + temp.c.cBirth_Date + "\nAddress: " + temp.c.cAddress + "\nGender: "
                    + temp.c.cGender + "\nParty: " + temp.c.Party + "\nEdu_Qua: " + temp.c.Edu_Qua + "\n-----------------------------");
            temp = temp.next;
        }
    }

    String filename="candidatedetails.txt";
    
    void candidatefile() throws Exception{
        Connection connection = DatabaseConnection.getConnection();
        Statement st=connection.createStatement();
        File f=new File(filename);
        BufferedWriter bw=new BufferedWriter(new FileWriter(f));
        String sql="Select * from candidate";
        ResultSet rs=st.executeQuery(sql);
        while(rs.next()) {
            int id=rs.getInt(1);
            String fn=rs.getString(2);
            String ln=rs.getString(3);
            int age=rs.getInt(4);
            String pn=rs.getString(5);
            String bd=rs.getString(6);
            String add=rs.getString(7);
            String gen=rs.getString(8);
            String party=rs.getString(9);
            String edu=rs.getString(10);
            String Candidate_id=rs.getString(11);
            String pass=rs.getString(12);
            bw.write("id = " + id);
            bw.newLine();
            bw.write("First Name = " + fn);
            bw.newLine();
            bw.write("Last Name = " + ln);
            bw.newLine();
            bw.write("Age = " + age);
            bw.newLine();
            bw.write("Phone Number = " + pn);
            bw.newLine();
            bw.write("Birth Date = " + bd);
            bw.newLine();
            bw.write("Address = " + add);
            bw.newLine();
            bw.write("Gender = " + gen);
            bw.newLine();
            bw.write("Party = " + party);
            bw.newLine();
            bw.write("Edu_Qua = " + edu);
            bw.newLine();
            bw.write("Candidate_id = " + Candidate_id);
            bw.newLine();
            bw.write("Password = " + pass);
            bw.newLine();
            bw.newLine();
        }
        bw.close();
    }

    void displayCandidatefile() throws Exception{
        System.out.println("-------------\n");
        BufferedReader br=new BufferedReader(new FileReader(filename));
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
    }

    public void addCandidate(Candidate c) throws Exception {
        Connection connection = DatabaseConnection.getConnection();
        String query = "INSERT INTO candidate (First_Name,Last_Name,Age,Phone_No,Birth_Date,Address,Gender,Party,Edu_Qua,CandidateID,Password) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(query);
        ps.setString(1, c.getcFName());
        ps.setString(2, c.getcLName());
        ps.setInt(3, c.getcAge());
        ps.setString(4, c.getcPhone_No());
        ps.setString(5, c.getcBirth_Date());
        ps.setString(6, c.getcAddress());
        ps.setString(7, c.getcGender());
        ps.setString(8, c.getParty());
        ps.setString(9, c.getEdu_Qua());
        ps.setString(10, c.getCandidateID());
        ps.setString(11, c.getPassword());
        ps.executeUpdate();
    }

    public void removeCandidate(String C) throws Exception {
        Connection connection = DatabaseConnection.getConnection();
        String query = "Delete From candidate where CandidateID=?";
        PreparedStatement ps = connection.prepareStatement(query);
        ps.setString(1, C);
        ps.executeUpdate();
    }

    void updateName(String FN, String LN, String C) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "Update candidate SET First_Name=?, Last_Name=? where CandidateID = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, FN);
        ps.setString(2, LN);
        ps.setString(3, C);
        ps.executeUpdate();
    }

    void updatePhonenumber(String P, String C) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "Update candidate SET Phone_No=? where CandidateID = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, P);
        ps.setString(2, C);
        ps.executeUpdate();
    }

    void updateAddress(String A, String C) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "Update candidate SET Address=? where CandidateID = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, A);
        ps.setString(2, C);
        ps.executeUpdate();
    }

    void updateBirth_Date(String B, String C) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "Update candidate SET Birth_Date=? where CandidateID = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, B);
        ps.setString(2, C);
        ps.executeUpdate();
    }
}

 class Vote {
    Scanner sc = new Scanner(System.in);
    int vBJP;
    int vCongress;
    int vAap;
    Vote(){}
    void setVote() throws Exception{
        Connection con=DatabaseConnection.getConnection();
        String sql="Select Count from party where id=?";
        PreparedStatement ps=con.prepareStatement(sql);
        ps.setInt(1, 4);
        ResultSet rs=ps.executeQuery();
        rs.next();
        vBJP=rs.getInt(1);
        String sql1="Select Count from party where id=?";
        PreparedStatement ps1=con.prepareStatement(sql1);
        ps1.setInt(1, 5);
        ResultSet rs1=ps1.executeQuery();
        rs1.next();
        vCongress=rs1.getInt(1);
        String sql2="Select Count from party where id=?";
        PreparedStatement ps2=con.prepareStatement(sql2);
        ps2.setInt(1, 6);
        ResultSet rs2=ps2.executeQuery();
        rs2.next();
        vAap=rs2.getInt(1);
        
    }
    void castVote(String VoterID) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "Select First_Name,Last_Name,Edu_Qua,Party from candidate";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            String First_Name=rs.getString(1);
            String Last_Name = rs.getString(2);
            String Edu = rs.getString(3);
            String Party = rs.getString(4);
            System.out.println( "First_Name : " + First_Name +"Last_Name : " + Last_Name + " ,Education : " + Edu + " ,Party : " + Party);
        }
        System.out.println("BJP");
        System.out.println("Congress");
        System.out.println("Aap");
        System.out.println("Enter Party You Want To Vote : ");
        String p = sc.next();
        if (p.equalsIgnoreCase("BJP")) {
            vBJP++;
            String sql1="Update party set Count=? where Party='Bjp' ";
            PreparedStatement ps1=con.prepareStatement(sql1);
            ps1.setInt(1,vBJP);
            ps1.executeUpdate();
            System.out.println("Successfully Voted");
        } else if (p.equalsIgnoreCase("Congress")) {
            vCongress++;
            String sql2="Update party set Count=? where Party='Congress' ";
            PreparedStatement ps2=con.prepareStatement(sql2);
            ps2.setInt(1,vCongress);
            ps2.executeUpdate();
            System.out.println("Successfully Voted");
        } else if (p.equalsIgnoreCase("Aap")) {
            vAap++;
            String sql3="Update party set Count=? where Party='Aap' ";
            PreparedStatement ps3=con.prepareStatement(sql3);
            ps3.setInt(1,vAap);
            ps3.executeUpdate();
            System.out.println("Successfully Voted");
        } else
        {
            System.out.println("No Such Party Exists.");
        }
    }
    void display() throws Exception{
        Connection con = DatabaseConnection.getConnection();
        String sql = "Select Party,Count from party";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs=ps.executeQuery();
        while (rs.next()) {
            System.out.println(rs.getString(1) + "=" + rs.getInt(2));
        }
    }
}

class MAIN1 {
    public static void main(String[] args) throws Exception {
        User user = new User();
        user.setUserLL();
        Candidate candidate = new Candidate();
        candidate.setCandidateLL();
        //candidate.displayCandidatefile();
       Vote v = new Vote();
        v.setVote();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("\n-----------------------------------");
        System.out.println("| WELCOME TO ONLINE VOTING SYSTEM |");
        System.out.println("-----------------------------------");
        boolean e= true;
        while (e) {
            System.out.println("\nChoose 1 for NEW USER");
            System.out.println("Choose 2 to sign in");
            System.out.println("Chosse 3 for exit");
            System.out.print("Enter your choice: ");
            int z = sc.nextInt();
            switch(z){
            case 1: System.out.println("\nYou chose to register yourself.");
                System.out.println("\nChoose 1 to register yourself as user.");
                System.out.println("Choose 2 to register yourself as Candidate.");
                System.out.print("Enter your choice: ");
                int x = sc.nextInt();
                switch(x)
                {
                    case 1 :
                        System.out.print("\nEnter First Name: ");
                        String fname = sc.next();
                        System.out.print("Enter Last Name: ");
                        String lname = sc.next();
                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        if(age<18){
                            System.out.println("\nYou must be 18 years or older to participate in the voting process");
                            break;
                        }

                        System.out.print("Enter Address: ");
                        String Address = sc.nextLine();

                        String phone_No= "";
                        while (true) {
                            System.out.print("Enter Mobile Number : ");
                            phone_No = sc.nextLine();
                            int c=0;
                            for (int i = 0; i < phone_No.length(); i++) {
                                if (phone_No.length() != 10 || (phone_No.charAt(i) < '0' || phone_No.charAt(i) > '9')) {
                                    System.out.println("---Please Enter Valid Number..!---");
                                    break;
                                }else{
                                    c++;
                                }
                            }
                            if(c==10){
                                break;
                            }

                        }
                        String Birth_Date;
                        while (true) {
                            System.out.print("Enter Birth_Date (YYYY/MM/DD): ");
                            Birth_Date = sc.next();
                            if(isValidDate(Birth_Date)){
                                break;
                            }
                        }
                        
                        boolean b1=true;
                        String Gender="";
                        while (b1) {
                            System.out.print("Enter Gender:\n1.Male\n2.Female\n3.Other\nEnter Choice:");
                            int ch = sc.nextInt();
                            sc.nextLine();
                            b1 = false;
                            switch (ch) {
                                case 1:
                                    Gender = "Male";
                                    break;
                                case 2:
                                    Gender = "Female";
                                    break;
                                case 3:
                                    Gender = "Other";
                                    break;
                                default:
                                    System.out.println("Kindly Enter valid Choice");
                                    b1 = true;
                                    break;
                            }
                        }
                        
                        System.out.print("Enter Password: ");
                        String Password = sc.next();
                        String VoterID;
                        VoterID = user.generateVoterID(fname+lname);
                        System.out.println("Your Voter ID : " + VoterID);
                        User temp = new User(fname, lname, age, phone_No, Birth_Date, Address, Gender, false, Password, VoterID);
                        user.addUser(temp);
                        user.insertAtLast(temp);
                    break;

                    case 2:
                        System.out.print("\nEnter First Name: ");
                        String cfname = sc.next();
                        System.out.print("Enter Last Name: ");
                        String clname = sc.next();
                        System.out.print("Enter Age: ");
                        int cage = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Address: ");
                        String cAddress = sc.nextLine();
                        
                        String Phone_No= "";
                        while (true) {
                            System.out.print("Enter Mobile Number : ");
                            Phone_No = sc.next();
                            int c=0;
                            for (int i = 0; i < Phone_No.length(); i++) {
                                if (Phone_No.length() != 10 || (Phone_No.charAt(i) < '0' || Phone_No.charAt(i) > '9')) {
                                    System.out.println("---Please Enter Valid Number..!---");
                                    break;
                                }else{
                                    c++;
                                }
                            }
                            if(c==10){
                                break;
                            }
                        }

                        String cBirth_Date;
                        while (true) {
                            System.out.print("Enter Birth_Date (YYYY/MM/DD): ");
                            cBirth_Date = sc.next();
                            if(isValidDate(cBirth_Date)){
                                break;
                            }
                        }
                        boolean b2=true;
                        String cGender="";
                        while (b2) {
                            System.out.print("Enter Gender:\n1.Male\n2.Female\n3.Other\nEnter Choice:");
                            int ch1 = sc.nextInt();
                            sc.nextLine();
                            b2 = false;
                            switch (ch1) {
                                case 1:
                                    cGender = "Male";
                                    break;
                                case 2:
                                    cGender = "Female";
                                    break;
                                case 3:
                                    cGender = "Other";
                                    break;
                                default:
                                    System.out.println("Kindly Enter valid Choice");
                                    b2 = true;
                                    break;
                            }
                        }
                        boolean b3=true;
                        String cParty="";
                        while (b3) {
                            System.out.print("Enter Party :\n1.BJP\n2.Congress\n3.AAP\nEnter Choice:");
                            int pc = sc.nextInt();
                            b3 = false;
                            switch (pc) {
                                case 1:
                                    cParty = "BJP";
                                    break;
                                case 2:
                                    cParty = "Congress";
                                    break;
                                case 3:
                                    cParty = "AAP";
                                    break;
                                default:
                                    System.out.println("Kindly Enter valid Choice");
                                    b3 = true;
                                    break;
                            }
                        }
                        System.out.print("Enter Education Qualification: ");
                        String cEdu_Qua = sc.next();
                        System.out.print("Enter Password: ");
                        String Password1 = sc.next();
                        Candidate c1 = new Candidate(cfname, clname, cage, Phone_No, cBirth_Date, cAddress, cGender, cParty, cEdu_Qua, Password1);
                        candidate.addCandidate(c1);
                        candidate.insertAtLast(c1);
                    break;
                }

            break;

            case 2:

            System.out.println("Choose 1 to login as user.");
            System.out.println("Choose 2 to login as candidate.");
            System.out.println("Enter your choice: ");
            int m = sc.nextInt();
            switch(m){
                case 1:
                    String a,p;
                    while(true){
                        System.out.println("Enter your voter id: ");
                        a  = sc.next();
                        System.out.println("Enter your password: ");
                        p = sc.next();

                        if(user.isValidPassword(a, p)){
                            System.out.println("\nWelcome back to your account.\n");
                            break;
                        }else{
                            System.out.println("Invalid Password..! Try Again...!");
                        }
                    }
                    
                    int g;
                    boolean o1=true;
                    while(o1){
                    System.out.println("1. To cast your vote");
                    System.out.println("2. Display vote");
                    System.out.println("3. Delete your account.");
                    System.out.println("4. Update user Details");
                    System.out.println("5. Display User");
                   System.out.println("6. Exit.");
                    System.out.println("Enter your choice: ");
                    g= sc.nextInt();
                    switch(g)
                    {
                        case 1: v.castVote(a);
                        break;

                        case 2:v.display();
                        break;

                        case 3:System.out.println("You chose to delete your account.");
                        user.removeUser(a);
                        break;

                        case 4:System.out.println("Updating details..!!");
                        System.out.println("Enter 1 to update name \n Enter 2 to update Phone number \n Enter 3 to update address \n Enter 4 to update birth date ");
                        System.out.println("Enter your choice: ");
                        int C = sc.nextInt();
                        switch (C) {
                            case 1:
                                System.out.println("You chose to update name\n");
                                System.out.print("Enter First name to be updated: ");
                                String fn = sc.next();
                                System.out.print("Enter Last name  to be updated: ");
                                String ln=sc.next();
                                user.updateName(fn, ln, a);
                                break;
                            case 2:
                                System.out.println("You chose to update Phone number\n");
                                System.out.print("Enter Phone number to be updated: ");
                                String p1 = sc.next();
                                user.updatePhonenumber(p1, a);
                                break;
                            case 3:
                                System.out.println("You chose to update Address\n");
                                System.out.print("Enter Address to be updated: ");
                                String a1 = sc.next();
                                user.updateAddress(a1, a);
                                break;
                            case 4:
                                System.out.println("You chose to update Birthdate\n");
                                System.out.print("Enter Birthdate to be updated: ");
                                String b = sc.next();
                                user.updateAddress(b,a);
                                break;
                    }
                        break;

                        case 5:
                                user.display();
                                break;
                        case 6:System.out.println("Thank you..!!");
                                o1=false;
                        break;
                    }
                }
                break;

                case 2:
                    String a1,p1;
                    while (true) {
                        System.out.print("Enter your candidate id: ");
                        a1  = sc.next();
                        System.out.print("Enter your password: ");
                        p1 = sc.next();

                        if(candidate.isValidPassword(a1, p1)){
                            System.out.println("\nWelcome back to your account.\n");
                            break;
                        }else{
                            System.out.println("Invalid Password..! Try Again...!");
                        }
                    }
                    boolean o=true;
                    while(o){
                    System.out.println("1. To Give Your Vote");
                    System.out.println("2. Display vote");
                    System.out.println("3. Delete Candidate");
                    System.out.println("4. Update Candidate Details");
                    System.out.println("5. Display Candidate");
                    System.out.println("6. Create candidatedetails file");
                    System.out.println("7. Exit.");
                    System.out.println("Enter your choice: ");
                    int d =sc.nextInt();
                    switch(d)
                    {
                        case 1:v.castVote(a1);
                        break;

                        case 2:v.display();
                        break;

                        case 3:candidate.removeCandidate(a1);
                        break;

                        case 4:System.out.println("Updating details..!!");
                        System.out.println("Enter 1 to update name \n Enter 2 to update Phone number \n Enter 3 to update address \n Enter 4 to update birth date ");
                        System.out.println("Enter your choice: ");
                        int C = sc.nextInt();
                        switch (C) {
                            case 1:
                                System.out.println("You chose to update name\n");
                                System.out.print("Enter First name to be updated: ");
                                String fn = sc.next();
                                System.out.print("Enter Last name  to be updated: ");
                                String ln=sc.next();
                                candidate.updateName(fn, ln, a1);
                                break;
                            case 2:
                                System.out.println("You chose to update Phone number\n");
                                System.out.print("Enter Phone number to be updated: ");
                                String p2 = sc.next();
                                candidate.updatePhonenumber(p2, a1);
                                break;
                            case 3:
                                System.out.println("You chose to update Address\n");
                                System.out.print("Enter Address to be updated: ");
                                String a2 = sc.next();
                                candidate.updateAddress(a2, a1);
                                break;
                            case 4:
                                System.out.println("You chose to update Birthdate\n");
                                System.out.print("Enter Birthdate to be updated: ");
                                String b = sc.next();
                                candidate.updateAddress(b,a1);
                                break;
                        }
                        break;

                        case 5:
                                candidate.display();
                                break;

                        case 6: candidate.candidatefile();
                                break;
                        
                        case 7:System.out.println("Thank you..!!");
                                o=false;
                        break;
                        }
                    }
                    break;
                }
                break;
                case 3:
                    System.out.println("Thank You. Visit Again.");
                    e=false;
                    break;
            } 
        }

    }

        static boolean isValidDate(String inputDate) {
            String[] dateParts = inputDate.split("/");

            if (dateParts.length != 3 || dateParts[0].length() != 4 || dateParts[1].length() != 2  || dateParts[2].length() != 2) {
                System.out.println("Invalid date format. It should be in the format of YYYY/MM/DD");
                return false;
            }

            int day = Integer.parseInt(dateParts[2]);
            int month = Integer.parseInt(dateParts[1]);
            int year = Integer.parseInt(dateParts[0]);

            if (year >= 2006) {
                System.out.println("Year should be less than 2006");
                return false;
            }
            switch (month) {
                case 1: // January
                case 3: // March
                case 5: // May
                case 7: // July
                case 8: // August
                case 10: // October
                case 12: // December
                    if (day <= 31) {
                        return true;
                    } else {
                        System.out.println("There are only 31 days in this month");
                        return false;
                    }

                case 4: // April
                case 6: // June
                case 9: // September
                case 11: // November
                    if (day <= 30) {
                        return true;
                    } else {
                        System.out.println("There are only 30 days in this month");
                        return false;
                    }
                case 2: // February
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
                        } 
                        else
                        {
                            System.out.println("February has only 28 days in a non-leap year");
                            return false;
                        }
                    }
                default:
                    System.out.println("Invalid month entered");
                    return false;
            }
        }
}