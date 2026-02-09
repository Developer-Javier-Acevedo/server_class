create table student_class_progress (
  id bigserial primary key,
  student_id bigint not null,
  class_at timestamp not null,
  duration_minutes int not null default 60,
  topic varchar(200) not null,             
  content_seen text,                         
  notes text,                                
  performance smallint not null default 3,   
  needs_reinforcement boolean not null default false,
  reinforcement_notes text,                  
  homework text,                             
  homework_done boolean,                     
  created_at timestamp not null default now(),
  updated_at timestamp not null default now(),
  constraint fk_student_class_progress_student
    foreign key (student_id) references students(id)
    on delete cascade,

  constraint ck_student_class_progress_duration
    check (duration_minutes > 0),

  constraint ck_student_class_progress_performance
    check (performance >= 1 and performance <= 5)
);

create index idx_student_class_progress_student_id
  on student_class_progress(student_id);

create index idx_student_class_progress_class_at
  on student_class_progress(class_at);

create index idx_student_class_progress_needs_reinforcement
  on student_class_progress(needs_reinforcement);

