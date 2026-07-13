insert into countries (id, name, square, language)
values (1, 'Russia', 150000, 'RU');

insert into countries (id, name, square, language)
values (2, 'USA', 90000, 'EN');

insert into countries (id, name, square, language)
values (3, 'Germany', 50000, 'DE');

insert into countries (id, name, square, language)
values (4, 'England', 45000, 'EN');

select * from countries;


insert into cities (id, country_id, name, population)
values (1, 1, 'Moskow', 15000);

insert into cities (id, country_id, name, population)
values (2, 2, 'New York', 17000);

insert into cities (id, country_id, name, population)
values (3, 1, 'Spb', 25000);

insert into cities (id, country_id, name, population)
values (4, 4, 'London', 11000);

insert into cities (id, country_id, name, population)
values (5, 3, 'Chicago', 14000);

insert into cities (id, country_id, name, population)
values (6, 3, 'Muenchen', 13000);

insert into cities (id, country_id, name, population)
values (7, 1, 'Novosibirsk', 19000);

insert into cities (id, country_id, name, population)
values (8, 4, 'Liverpool', 16000);