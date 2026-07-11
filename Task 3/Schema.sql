create table Product (
    id      serial unique not null,
    name    char(100) not null,
    price   numeric(10,2) check(price >= 0)
);

insert into Product (name, price) values ('Ноут', 55000.00);
insert into Product (name, price) values ('Телефон', 28000.00);
insert into Product (name, price) values ('Наушники', 1500.00);
insert into Product (name, price) values ('Клава', 1200.00);

select * from Product;

select * from Product where price > 2000;

update Product set price = price * 1.1 where id = 1;

delete from Product where id = 4;

select * from Product order by id;