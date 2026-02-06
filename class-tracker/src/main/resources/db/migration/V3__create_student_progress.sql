create table student_progress (
    student_id bigint primary key,
    current_level varchar(5) not null,
    goal_level varchar(5) not null,
    last_session_at timestamp,
    total_minutes int not null default 0,
    updated_at timestamp not null default now(),

    constraint fk_student_progress_student
        foreign key (student_id)
        references students(id)
        on delete cascade,

    constraint ck_student_progress_total_minutes
        check (total_minutes >= 0)
);

create index idx_student_progress_updated_at on student_progress(updated_at);
