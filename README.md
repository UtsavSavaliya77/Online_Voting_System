# Sem2 Group Project

This repository contains two Java applications developed as part of a Semester 2 group project:

1. **Online Voting System** (`MAIN1.java`)
2. **Event Management System** (`Main.java`)

## 🗳️ Online Voting System

A comprehensive voting system that allows users to register as voters or candidates and participate in democratic elections.

### Features

#### For Voters:
- **User Registration**: Register with personal details (name, age, address, phone, etc.)
- **Voter ID Generation**: Automatic generation of unique voter IDs
- **Age Validation**: Ensures only users 18+ can participate
- **Voting**: Cast votes for political parties (BJP, Congress, AAP)
- **Account Management**: Update personal details, delete account
- **Vote Display**: View current vote counts

#### For Candidates:
- **Candidate Registration**: Register as a political candidate
- **Party Affiliation**: Choose from BJP, Congress, or AAP
- **Profile Management**: Update candidate information
- **Vote Casting**: Candidates can also vote
- **File Export**: Generate candidate details file

### Database Schema
The system uses MySQL database with the following main tables:
- `user` - Voter information
- `candidate` - Candidate information  
- `party` - Political party vote counts

### Key Classes
- `User` - Manages voter data and operations
- `Candidate` - Manages candidate data and operations
- `Vote` - Handles voting operations and vote counting
- `DatabaseConnection` - Database connectivity

---

## 🎉 Event Management System

A venue booking system for events with hotel and party plot options.

### Features

#### For Customers:
- **User Registration/Login**: Create account or sign in
- **Event Booking**: Book events at hotels or party plots
- **Venue Selection**: Choose from available hotels and party plots
- **Cost Calculation**: Automatic cost calculation based on duration/plates
- **Booking History**: View and manage bookings
- **Password Management**: Change passwords securely

#### For Admins:
- **Admin Management**: Add new admin users
- **Venue Management**: Add new hotels and party plots
- **Booking Overview**: View all bookings
- **System Administration**: Manage the entire platform

### Database Schema
Uses MySQL with tables:
- `user` - Customer and admin accounts
- `venue` - Hotel and party plot information
- `event` - Event bookings

### Key Classes
- `Customer` - Customer account management
- `Admin` - Admin account management
- `Hotel` - Hotel venue management
- `PartyPlot` - Party plot venue management
- `Event` - Event booking management
- `BinarySearchTree` - Data structure for event management

---

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- MySQL Database Server
- MySQL Connector/J (included as `mysql-connector-j-9.4.0.jar`)

### Database Setup
1. Create a MySQL database named `gp`
2. Set up the required tables:
   - `user` table for voting system
   - `candidate` table for candidates
   - `party` table for vote counts
   - `venue` table for event management
   - `event` table for bookings

### Database Connection
Update the database connection details in the code:
```java
private static final String URL = "jdbc:mysql://localhost:4306/gp";
private static final String USER = "root";
private static final String PASSWORD = "";
```

### Running the Applications

#### Online Voting System
```bash
javac MAIN1.java
java MAIN1
```

#### Event Management System
```bash
javac Main.java
java Main
```

## 📁 Project Structure

```
Sem2-Group-Project/
├── MAIN1.java              # Online Voting System
├── Main.java               # Event Management System
├── DatabaseConnection.class
├── User.class
├── Candidate.class
├── Vote.class
├── mysql-connector-j-9.4.0.jar
└── README.md
```

## 🔧 Technical Features

### Data Structures Used
- **Linked Lists**: For user and candidate management
- **HashMaps**: For efficient data storage and retrieval
- **Binary Search Trees**: For event management
- **File I/O**: For data persistence and reports

### Security Features
- Password validation and encryption
- Age verification for voting eligibility
- Input validation for all user inputs
- Secure database connections using prepared statements

### User Interface
- Console-based interactive menus
- Input validation and error handling
- Clear navigation and user feedback
- File export capabilities

## 🎯 Key Functionalities

### Voting System
- Democratic election process
- Real-time vote counting
- Candidate and voter management
- Secure authentication

### Event Management
- Multi-venue booking system
- Cost calculation and billing
- Booking history and management
- Admin panel for system control

## 📝 Usage Examples

### Voting System
1. Register as a voter or candidate
2. Login with credentials
3. Cast votes for preferred parties
4. View vote results
5. Manage account settings

### Event Management
1. Register as customer or admin
2. Browse available venues
3. Book events with cost calculation
4. Manage bookings and account

## 🤝 Contributing

This is a semester project. For improvements or suggestions, please contact the development team.

## 📄 License

This project is developed for educational purposes as part of a semester group project.

## 👥 Team

Developed by the Semester 2 Group Project team.

---

**Note**: This project demonstrates the integration of Java programming concepts including object-oriented programming, database connectivity, data structures, and file handling in real-world applications.
