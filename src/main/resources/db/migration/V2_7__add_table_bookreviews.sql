create table review
(
    id  integer  not null GENERATED ALWAYS AS IDENTITY,
    rating  integer not null,
    review_text  varchar(1000),
    reviewer_name  varchar(100),
    created_at  timestamp not null,
    book_id integer not null,
    user_id integer not null,
    primary key (id),
    foreign key (book_id) references book (id),
    foreign key (user_id) references BOOKUSER (id)

);