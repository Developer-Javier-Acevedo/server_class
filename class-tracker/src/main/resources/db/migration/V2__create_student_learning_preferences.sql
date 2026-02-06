create table student_learning_preferences (
    student_id bigint not null,
    preference varchar(30) not null,
    constraint fk_student_learning_preferences_student
        foreign key (student_id)
        references students(id)
        on delete cascade
);

-- Evita duplicados tipo (CONVERSATIONAL, CONVERSATIONAL)
create unique index ux_student_learning_pref
    on student_learning_preferences(student_id, preference);
