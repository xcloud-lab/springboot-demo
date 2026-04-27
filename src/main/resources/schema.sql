create table if not exists user
(
    id    INTEGER not null
        primary key,
    name  TEXT    default NULL,
    age   INTEGER default NULL,
    email TEXT    default NULL
);