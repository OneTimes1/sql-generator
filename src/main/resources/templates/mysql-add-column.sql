delimiter //
drop procedure if exists aaa;
create procedure aaa()
begin
declare
colnum  int;
select count(*) into colnum from information_schema.columns where table_schema = DATABASE()  and table_name = '#{0}'  and column_name = '#{1}';
if colnum = 0 then
alter table #{0}  add #{1} #{2} COMMENT '#{3}';
end if;
end //
delimiter ;
call aaa;
drop procedure if exists aaa;
