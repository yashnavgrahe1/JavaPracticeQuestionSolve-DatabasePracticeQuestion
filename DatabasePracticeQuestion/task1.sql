-- Active: 1796986786007@@127.0.0.1@3306@employee
USE employee;

CREATE TABLE IF NOT EXISTS employee (
    eid int(10),
    ename varchar(100),
    esal double(10, 2),
    eemail varchar(100),
    econtact varchar(15),
    eaddress varchar(300),
    ecity varchar(100)
);

INSERT INTO
    employee
VALUES (
        1,
        'Rahul Sharma',
        45000.00,
        'rahul@gmail.com',
        '9876543210',
        '12 MG Road',
        'Indore'
    ),
    (
        2,
        'Priya Verma',
        52000.50,
        'priya@gmail.com',
        '9826012345',
        '45 Vijay Nagar',
        'Indore'
    ),
    (
        3,
        'Amit Patel',
        38000.00,
        'amit@gmail.com',
        '9755098765',
        '78 Arera Colony',
        'Bhopal'
    ),
    (
        4,
        'Neha Singh',
        60000.00,
        'neha@gmail.com',
        '9993011223',
        '23 Civil Lines',
        'Jabalpur'
    ),
    (
        5,
        'Rohan Joshi',
        41500.75,
        'rohan@gmail.com',
        '9893044556',
        '89 Freeganj',
        'Ujjain'
    );

SELECT * FROM employee;