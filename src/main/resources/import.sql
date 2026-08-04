-- This file allow to write SQL commands that will be emitted in test and dev.
-- The commands are commented as their support depends of the database
-- insert into myentity (id, field) values(1, 'field-1');
-- insert into myentity (id, field) values(2, 'field-2');
-- insert into myentity (id, field) values(3, 'field-3');
-- alter sequence myentity_seq restart with 4;

insert into customers (id, name, last_name, account_number, phone, address) values (1, 'Ale', 'Caballero', '001', '595', 'FER');
insert into customers (id, name, last_name, account_number, phone, address) values (2, 'Alexis', 'Ortiz', '002', '595', 'SA');
insert into customers (id, name, last_name, account_number, phone, address) values (3, 'Jose', 'Gonzalez', '003', '595', 'SL');
insert into customers (id, name, last_name, account_number, phone, address) values (4, 'Felix', 'Pedrozo', '004', '595', 'ASU');

insert into products (id, name, description) values (1, 'Laptop', '15-inch laptop with 16GB RAM');
insert into products (id, name, description) values (2, 'Mouse', 'Wireless ergonomic mouse');
insert into products (id, name, description) values (3, 'Monitor', '27-inch 4K monitor');
insert into products (id, name, description) values (4, 'Keyboard', 'Mechanical keyboard');

insert into orders (id, customer_id, product_id) values (1, 1, 1);
insert into orders (id, customer_id, product_id) values (2, 1, 2);
insert into orders (id, customer_id, product_id) values (3, 2, 3);
insert into orders (id, customer_id, product_id) values (4, 3, 1);
insert into orders (id, customer_id, product_id) values (5, 4, 4);

alter sequence customers_seq restart with 5;
alter sequence products_seq restart with 5;
alter sequence orders_seq restart with 6;