create table locadora(
cod_dvd	int primary key not null, 
nome varchar(40) not null,
genero varchar(40) not null,
preco real not null,
descricao varchar(100) not null);

insert into locadora values 
(1,'Sudno','R-pós-punk',19.99,
' banda pós-punk formada em 2017
na cidade de Minsk, na Bielorrússia. '), 
(2,'In the name of god','Power Metal'
,29.99,'Powerwolf é uma banda alemã
de power metal formada em 2003.');