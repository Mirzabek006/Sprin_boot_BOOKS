create table if not exists books
(
    id serial primary key ,
    title varchar,
    author varchar
);
insert into books(title,author)
values ('Shaytanat','Takhir Malik')
,('Spring Security','Jeyms Gosling');