create table if not exists users (
    id varchar(255) primary key,
    name varchar(255) not null,
    email varchar(255) not null,
    password varchar(255),
    profile_description text
);

insert into users (id, name, email, password, profile_description)
values
    ('1', 'Ivan', 'ivan@example.com', '123', 'Test user'),
    ('2', 'Maria', 'maria@example.com', '123', 'Test user')
on conflict (id) do nothing;
