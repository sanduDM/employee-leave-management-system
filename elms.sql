CREATE DATABASE ELMS;
USE ELMS;

CREATE TABLE Department (
 Dept_ID INT PRIMARY KEY AUTO_INCREMENT,
 Dept_Name VARCHAR(100),
 Tel_No VARCHAR(15),
 Dept_Head VARCHAR(100)
);

CREATE TABLE Employee (
 Employee_ID INT PRIMARY KEY AUTO_INCREMENT,
 First_Name VARCHAR(50),
 Last_Name VARCHAR(50),
 Address VARCHAR(150),
 Email VARCHAR(100),
 Tel_No VARCHAR(15),
 Join_Date DATE,
 Dept_ID INT,
 FOREIGN KEY (Dept_ID) REFERENCES Department(Dept_ID)
);

CREATE TABLE Leave_Request (
 Leave_ID INT PRIMARY KEY AUTO_INCREMENT,
 Leave_Type VARCHAR(50) NOT NULL,
 Reason VARCHAR(255),
 Apply_Date DATE NOT NULL,
 Leave_Bal_Days INT DEFAULT 0,
 Leave_Starting_Date DATE NOT NULL,
 Leave_Ending_Date DATE NOT NULL,
 Employee_ID INT NOT NULL,
 Dept_ID INT NOT NULL,
 FOREIGN KEY (Employee_ID) REFERENCES Employee(Employee_ID),
 FOREIGN KEY (Dept_ID) REFERENCES Department(Dept_ID)
);

CREATE TABLE Leave_Status (
 Status_ID INT PRIMARY KEY AUTO_INCREMENT,
 Leave_ID INT NOT NULL,
 Employee_ID INT NOT NULL,
 Status_Approval VARCHAR(20) DEFAULT 'Pending',
 Leave_Duration INT DEFAULT 0,
 FOREIGN KEY (Leave_ID) REFERENCES Leave_Request(Leave_ID),
 FOREIGN KEY (Employee_ID) REFERENCES Employee(Employee_ID)
);

CREATE TABLE ADMIN (
 username VARCHAR(50) PRIMARY KEY,
 password VARCHAR(50) NOT NULL
);

INSERT INTO Department (Dept_ID, Dept_Name, Tel_No, Dept_Head) VALUES
(1, 'HR', '0112312905', 'Thuva'),
(2, 'IT', '0115443005', 'Baary'),
(3, 'Finance', '0115443001', 'Aasif'),
(4, 'Marketing', '0114345500', 'Mohammed'),
(5, 'IM', '0114300550', 'Kobi');

INSERT INTO Employee 
(Employee_ID, First_Name, Last_Name, Address, Email, Tel_No, Join_Date, Dept_ID) 
VALUES
(1, 'Mucksith', 'Baary', 'Ampara', 'Mucksith@gmail.com', '0770404033', '2025-10-11', 5),
(2, 'salah', 'hudin', 'Gurunagala', 'sala@gmail.com', '0710504344', '2025-09-10', 5),
(3, 'taleel', 'Aasif', 'Trinco', 'aasif@gmail.com', '0740304343', '2025-08-08', 3),
(4, 'paul', 'Varshan', 'Batticaloa', 'paul@gmail.com', '0774360290', '2025-01-02', 2),
(5, 'Kobi', 'Shanth', 'Jaffna', 'kobi@gmail.com', '0770435677', '2025-01-31', 5),
(6, 'Gowth', 'Manan', 'Jaffna', 'gowth@gmail.com', '0775145696', '2025-01-15', 4),
(7, 'Raji', 'Thanan', 'Batticaloa', 'raji@gmail.com', '0768390910', '2025-03-10', 1),
(8, 'Rahu', 'Raman', 'Jaffna', 'rahu@gmail.com', '0755376910', '2025-04-05', 3),
(9, 'Gaja', 'nansa', 'Colombo', 'gaja@gmail.com', '0767312583', '2025-05-10', 1);

INSERT INTO Leave_Request
(Leave_ID, Leave_Type, Reason, Apply_Date, Leave_Bal_Days, Leave_Starting_Date, Leave_Ending_Date, Employee_ID, Dept_ID)
VALUES
(1, 'Full Day', 'fever', '2025-11-29', 0, '2024-11-30', '2025-12-02', 1, 1),
(2, 'Half Day', 'cold',  '2025-11-29', 0, '2025-12-01', '2025-12-05', 2, 2),
(3, 'Half Day', 'fever', '2025-11-29', 0, '2025-11-30', '2025-12-02', 6, 4);

INSERT INTO Leave_Status
(Status_ID, Leave_ID, Employee_ID, Status_Approval, Leave_Duration)
VALUES
(1, 1, 1, 'Approved', 0),
(2, 2, 2, 'Approved', 0),
(3, 3, 6, 'Rejected', 0);

DESCRIBE Employee;


ALTER TABLE admin
ADD role VARCHAR(20);

UPDATE admin SET role = 'Admin' WHERE username = 'admin';

INSERT INTO admin (Username, password, role) VALUES
('aasif', '9090', 'user'),
('baary', '2003', 'admin'),
('elms', '1234', 'admin');






