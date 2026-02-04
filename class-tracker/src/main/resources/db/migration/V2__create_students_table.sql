create table students (
  id bigserial primary key,
  full_name varchar(150) not null,
  email varchar(150),
  country_code char(2) not null,
  timezone varchar(50),
  photo varchar(250),
  created_at timestamp not null default now()
);

create index idx_students_country on students(country_code);
