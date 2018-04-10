drop table code;
create table code(
	id INTEGER,
	code TEXT(1) NOT NULL,
	description TEXT(20) NOT NULL,
	type TEXT(10) NOT NULL
);	

insert into code values (0,	'o',	'open',	'run');
insert into code values (1,	's',	'success',	'run');
insert into code values (2,	'f',	'fail',	'run');
insert into code values (3,	'e',	'error',	'run');
insert into code values (4,	'e',	'error',	'log');
insert into code values (5,	'i',	'info',	'log');
insert into code values (6,	'd',	'debug',	'log');