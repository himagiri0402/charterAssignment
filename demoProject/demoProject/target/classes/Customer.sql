DROP DATABASE if exists customer;

CREATE DATABASE customer;

USE customer;





CREATE TABLE customer (

customer_id INT NOT NULL,

transaction_date date NOT NULL,

amount INT NOT NULL

);









INSERT INTO customer VALUES (1, '2025-08-15', 90 );

INSERT INTO customer VALUES (1, '2025-07-15', 100 );

INSERT INTO customer VALUES (1, '2025-04-15', 60 );

INSERT INTO customer VALUES (2, '2025-08-15', 150 );

INSERT INTO customer VALUES (2, '2025-07-15', 70 );

INSERT INTO customer VALUES (2, '2025-04-15', 130 );



select * from customer;







