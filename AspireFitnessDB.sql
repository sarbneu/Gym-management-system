-- ============================================================
--  Aspire Fitness Database
--  Student: Sarbeshwor Neupane | ID: 2527665
--  Run this entire file in MySQL Workbench
-- ============================================================

-- STEP 1: Drop and recreate database
DROP DATABASE IF EXISTS AspireFitnessDB;
CREATE DATABASE AspireFitnessDB;
USE AspireFitnessDB;

-- ============================================================
--  CREATE TABLES
-- ============================================================

-- ROOM table
CREATE TABLE ROOM (
    RoomID      VARCHAR(6)                                      NOT NULL,
    RoomName    ENUM('Main Hall','Yoga Hall','Small Dance Room') NOT NULL,
    MaxCapacity INT                                             NOT NULL,
    PRIMARY KEY (RoomID)
) ENGINE=InnoDB;

-- STAFF table
CREATE TABLE STAFF (
    StaffID   VARCHAR(8)                                                              NOT NULL,
    FirstName VARCHAR(50)                                                             NOT NULL,
    Surname   VARCHAR(50)                                                             NOT NULL,
    Role      ENUM('Personal Trainer','Class Instructor','Gym Staff','Manager','Administration') NOT NULL,
    Phone     VARCHAR(15)                                                             NOT NULL,
    PRIMARY KEY (StaffID)
) ENGINE=InnoDB;

-- MEMBER table
CREATE TABLE MEMBER (
    MemberID             VARCHAR(8)   NOT NULL,
    FirstName            VARCHAR(50)  NOT NULL,
    Surname              VARCHAR(50)  NOT NULL,
    Address              VARCHAR(200) NOT NULL,
    Phone                VARCHAR(15)  NOT NULL,
    Email                VARCHAR(100) NOT NULL,
    DateOfBirth          DATE         NOT NULL,
    MedicalConditions    VARCHAR(500),
    MembershipStartDate  DATE         NOT NULL DEFAULT (CURRENT_DATE),
    PRIMARY KEY (MemberID)
) ENGINE=InnoDB;

-- CLASS table
CREATE TABLE CLASS (
    ClassCode    VARCHAR(8)                                                          NOT NULL,
    ClassName    VARCHAR(50)                                                         NOT NULL,
    Day          ENUM('Monday','Tuesday','Wednesday','Thursday','Friday','Saturday','Sunday') NOT NULL,
    ClassTime    VARCHAR(5)                                                          NOT NULL,
    MaxClassSize INT                                                                 NOT NULL,
    StaffID      VARCHAR(8)                                                          NOT NULL,
    PRIMARY KEY (ClassCode),
    FOREIGN KEY (StaffID) REFERENCES STAFF(StaffID)
) ENGINE=InnoDB;

-- FACILITYBOOKING table
CREATE TABLE FACILITYBOOKING (
    BookingID   VARCHAR(8) NOT NULL,
    BookingDate DATE       NOT NULL,
    StartTime   VARCHAR(5) NOT NULL,
    EndTime     VARCHAR(5) NOT NULL,
    MemberID    VARCHAR(8) NOT NULL,
    RoomID      VARCHAR(6) NOT NULL,
    PRIMARY KEY (BookingID),
    FOREIGN KEY (MemberID) REFERENCES MEMBER(MemberID),
    FOREIGN KEY (RoomID)   REFERENCES ROOM(RoomID)
) ENGINE=InnoDB;

-- CLASSBOOKING table
CREATE TABLE CLASSBOOKING (
    ClassBookingID VARCHAR(8) NOT NULL,
    BookingDate    DATE       NOT NULL DEFAULT (CURRENT_DATE),
    MemberID       VARCHAR(8) NOT NULL,
    ClassCode      VARCHAR(8) NOT NULL,
    PRIMARY KEY (ClassBookingID),
    FOREIGN KEY (MemberID)  REFERENCES MEMBER(MemberID),
    FOREIGN KEY (ClassCode) REFERENCES CLASS(ClassCode)
) ENGINE=InnoDB;


-- ============================================================
--  INSERT DATA
-- ============================================================

-- Rooms
INSERT INTO ROOM VALUES
    ('RM0001','Main Hall',80),
    ('RM0002','Yoga Hall',25),
    ('RM0003','Small Dance Room',10);

-- Staff
INSERT INTO STAFF VALUES
    ('STF00001','James','Harrison','Class Instructor','07700900001'),
    ('STF00002','Priya','Sharma','Personal Trainer','07700900002'),
    ('STF00003','Leon','Carter','Gym Staff','07700900003'),
    ('STF00004','Maria','Lopez','Manager','07700900004');

-- Members
INSERT INTO MEMBER VALUES
    ('MBR00001','Alice','Johnson','12 Oak Street, Birmingham, B1 1AA','07700800001','alice.j@email.com','1990-04-15','Mild asthma','2024-01-10'),
    ('MBR00002','Brian','Smith','34 Pine Avenue, Birmingham, B2 2BB','07700800002','brian.s@email.com','1985-08-22',NULL,'2024-02-01'),
    ('MBR00003','Chloe','Williams','56 Elm Road, Birmingham, B3 3CC','07700800003','chloe.w@email.com','1998-11-30','Knee injury - avoid high impact','2024-03-15');

-- Classes
INSERT INTO CLASS VALUES
    ('CLS00001','Yoga Basics','Monday','09:00',20,'STF00001'),
    ('CLS00002','Zumba','Wednesday','18:00',25,'STF00001'),
    ('CLS00003','Pilates','Friday','10:00',15,'STF00002'),
    ('CLS00004','Tai Chi','Tuesday','07:30',12,'STF00002');

-- Facility Bookings
INSERT INTO FACILITYBOOKING VALUES
    ('BKG00001','2026-03-11','10:00','12:00','MBR00001','RM0001'),
    ('BKG00002','2026-03-12','14:00','16:00','MBR00002','RM0002'),
    ('BKG00003','2026-03-13','09:00','11:00','MBR00003','RM0003');

-- Class Bookings
INSERT INTO CLASSBOOKING VALUES
    ('CBK00001','2026-03-10','MBR00001','CLS00001'),
    ('CBK00002','2026-03-10','MBR00001','CLS00002'),
    ('CBK00003','2026-03-10','MBR00002','CLS00003'),
    ('CBK00004','2026-03-10','MBR00003','CLS00001');


-- ============================================================
--  QUERIES
-- ============================================================

-- Query 1: List all members
SELECT MemberID, FirstName, Surname, Email
FROM MEMBER
ORDER BY Surname;

-- Query 2: Number of classes per instructor
SELECT
    s.StaffID,
    CONCAT(s.FirstName,' ',s.Surname) AS Instructor,
    COUNT(c.ClassCode) AS TotalClasses
FROM STAFF s
LEFT JOIN CLASS c ON s.StaffID = c.StaffID
GROUP BY s.StaffID;

-- Query 3: Member class bookings this week
SELECT
    m.FirstName,
    m.Surname,
    c.ClassName,
    c.Day,
    c.ClassTime
FROM CLASSBOOKING cb
JOIN MEMBER m ON cb.MemberID = m.MemberID
JOIN CLASS  c ON cb.ClassCode = c.ClassCode;

-- Query 4: Facility bookings for Main Hall
SELECT
    fb.BookingID,
    CONCAT(m.FirstName,' ',m.Surname) AS Member,
    fb.BookingDate,
    fb.StartTime,
    fb.EndTime
FROM FACILITYBOOKING fb
JOIN MEMBER m ON fb.MemberID = m.MemberID
WHERE fb.RoomID = 'RM0001';

-- Query 5: Class timetable with instructor names
SELECT
    c.ClassName,
    c.Day,
    c.ClassTime,
    CONCAT(s.FirstName,' ',s.Surname) AS Instructor
FROM CLASS c
JOIN STAFF s ON c.StaffID = s.StaffID;

-- Query 6: Members who booked more than 1 class (billing check)
SELECT
    m.MemberID,
    CONCAT(m.FirstName,' ',m.Surname) AS Member,
    COUNT(cb.ClassBookingID) AS ClassesBooked
FROM MEMBER m
JOIN CLASSBOOKING cb ON m.MemberID = cb.MemberID
GROUP BY m.MemberID
HAVING COUNT(cb.ClassBookingID) > 1;

-- Query 7: Most active members (class + facility bookings combined)
SELECT
    m.MemberID,
    CONCAT(m.FirstName,' ',m.Surname) AS Member,
    COUNT(cb.ClassBookingID) + COUNT(fb.BookingID) AS TotalActivities
FROM MEMBER m
LEFT JOIN CLASSBOOKING    cb ON m.MemberID = cb.MemberID
LEFT JOIN FACILITYBOOKING fb ON m.MemberID = fb.MemberID
GROUP BY m.MemberID
ORDER BY TotalActivities DESC;
