create table if not exists numero(
    digitos varchar(5) primary key,
    cantidad decimal(2) check ( cantidad >= 0 )
);

INSERT INTO numero (digitos, cantidad) VALUES
   ('00001', 10),
   ('01234', 25),
   ('12345', 30),
   ('22222', 5),
   ('33333', 12),
   ('44444', 20),
   ('54321', 8),
   ('67890', 15),
   ('77777', 50),
   ('99999', 3);


