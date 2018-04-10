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