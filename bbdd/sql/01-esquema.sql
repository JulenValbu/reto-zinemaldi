create database if not exists zinemaldi;
use zinemaldi;

create table peliculas (
    titulo varchar(150) primary key,
    director varchar(100) not null,
    duracion int not null, 
    añolanzamiento int not null,
    genero varchar(50),
    paisorigen varchar(50),
    sinopsis text
);

create table sala (
    numsala int primary key,
    capacidad int not null,
    titulo varchar(150) not null,
    foreign key (titulo) references peliculas(titulo) on delete cascade on update cascade
);

create table entradas (
    identradas int primary key,
    precio decimal(8, 2) not null,
    stock int not null default 0,
    titulo varchar(150) not null,
    foreign key (titulo) references peliculas(titulo) on delete cascade on update cascade
);

create table compradores (
    dni varchar(15) primary key,
    correo varchar(100) not null,
    nombre varchar(50) not null,
    apellido varchar(50) not null,
    telefono varchar(20)
);

create table salas_entradas (
    numsala int,
    identradas int,
    dia date not null,
    hora time not null,
    primary key (numsala, identradas),
    foreign key (numsala) references sala(numsala) on delete cascade on update cascade,
    foreign key (identradas) references entradas(identradas) on delete cascade on update cascade
);

create table entradas_compradores (
    identradas int,
    dni varchar(15),
    cantidad int not null default 1,
    primary key (identradas, dni),
    foreign key (identradas) references entradas(identradas) on delete cascade on update cascade,
    foreign key (dni) references compradores(dni) on delete cascade on update cascade
);
