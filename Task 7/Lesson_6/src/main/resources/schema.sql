create table if not exists account (
                         id serial primary key,
                         name varchar(20),
                         email varchar(20),
                         password varchar(20),
                         profileDescription varchar(100)
);
