drop table run;
CREATE TABLE run (
	id INTEGER PRIMARY KEY AUTOINCREMENT,
	created_by TEXT(200),
	sart_dtt TEXT(20),
	end_dtt TEXT(20),
	comments TEXT(1000),
	status INTEGER
);

drop table run_log;
CREATE TABLE run_log (
	id INTEGER PRIMARY KEY AUTOINCREMENT,
	runid INTEGER NOT NULL,
	ctreated_dtt TEXT(20) NOT NULL,
	created_by TEXT(20) NOT NULL,
	details TEXT(1000) NOT NULL,
	log_type INTEGER
) ;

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

   drop view v_runlogreport;
   
   create view v_runlogreport
   as
   select run.id as 'runid',
	run.created_by as run_createdby,
	sart_dtt as run_startdtt,
	end_dtt as run_enddtt,
	comments as runcomment,
	rs.description as runstatus,
	run_log.id as logid,
	ctreated_dtt as logdtt,
	run_log.created_by as log_createdby,
	details as log_details,
	lt.description
	from run
	join run_log on run_log.runid=run.id
	join code rs on rs.id=run.status
	join code lt on lt.id=run_log.log_type
	;

