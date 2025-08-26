truncate table account cascade;
truncate table transaction cascade;

insert into account(id,account_number)
values ('12345','0123456789');

insert into transaction(id,amount,account_number,transaction_type)
values('100',2000,'1234567890',0),
       ('101',2000,'1234567890',1),
       ('102',2200,'9556543321',0),
       ('103',24000,'1234567890',1),
       ('104',8900,'5566873263',0),
       ('105',12556,'1234567890',1),
       ('106',3000,'1234567890',0);
