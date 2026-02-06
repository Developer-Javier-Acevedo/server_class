create table students (
    id bigserial primary key,
    full_name varchar(150) not null,
    email varchar(150),
    country_code varchar(2) not null,
    timezone varchar(50),
    photo_url varchar(500),
    age int,
    native_language varchar(10) not null,
    target_language varchar(10) not null,
    target_level varchar(5) not null,
    desired_level varchar(5) not null,
    interests varchar(1000),
    created_at timestamp not null
);

-- Opcional pero recomendable
create index idx_students_country_code on students(country_code);
create index idx_students_created_at on students(created_at);
