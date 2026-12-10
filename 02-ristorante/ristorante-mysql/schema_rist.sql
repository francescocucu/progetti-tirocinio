create database ristorante;
use ristorante;

create table menu (
id int primary key auto_increment,
nome varchar (100),
giorno varchar (100)
);

create table vini (
id int primary key auto_increment,
colore varchar (100) not null,
nome varchar (100) not null,
anno int not null, 
produttore varchar (100) not null
);

create table portate (
id int primary key auto_increment,
tipo varchar (100) not null
);

create table piatti (
id int primary key auto_increment,
nome varchar (100) not null,
prezzo decimal (6,2) not null,
id_portata int,
foreign key (id_portata) references portate (id)
);

create table ingredienti (
id int primary key auto_increment,
nome varchar (100) not null
);

create table menu_piatti (
primary key (id_menu, id_piatto),
id_menu int,
foreign key (id_menu) references menu (id),
id_piatto int,
foreign key (id_piatto) references piatti (id)
);

create table menu_vini (
primary key (id_menu, id_vino),
id_menu int,
foreign key (id_menu) references menu (id),
id_vino int,
foreign key (id_vino) references vini (id)
);

create table piatti_ingredienti (
primary key (id_piatto, id_ingrediente),
id_piatto int,
foreign key (id_piatto) references piatti (id),
id_ingrediente int,
foreign key (id_ingrediente) references ingredienti (id)
); 





