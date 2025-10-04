CREATE DATABASE  IF NOT EXISTS `employee_directory`;
USE `employee_directory`;

--
-- Table structure for table `employee`
--

DROP TABLE IF EXISTS `employee`;

CREATE TABLE `employee` (
  `id` int NOT NULL AUTO_INCREMENT,
  `first_name` varchar(45) DEFAULT NULL,
  `last_name` varchar(45) DEFAULT NULL,
  `email` varchar(45) DEFAULT NULL,
  `joining_date` DATE DEFAULT NULL,
  `department` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=latin1;

--
-- Data for table `employee`
--

INSERT INTO `employee` (`first_name`,`last_name`,`email`,`joining_date`,`department`) VALUES
('Leslie','Andrews','leslie@luv2code.com','2022-01-15','HR'),
('Emma','Baumgarten','emma@luv2code.com','2021-11-03','Finance'),
('Avani','Gupta','avani@luv2code.com','2023-07-24','Tech'),
('Yuri','Petrov','yuri@luv2code.com','2020-05-10','Tech'),
('Juan','Vega','juan@luv2code.com','2019-09-01','Finance'),
('David','Brown','david.brown@luv2code.com','2022-03-19','HR'),
('Sarah','Johnson','sarah.johnson@luv2code.com','2021-02-08','HR'),
('Michael','Davis','michael.davis@luv2code.com','2024-04-17','Tech'),
('Priya','Sharma','priya.sharma@luv2code.com','2020-12-05','HR'),
('Wei','Zhang','wei.zhang@luv2code.com','2023-08-11','Tech'),
('Anita','Kumar','anita.kumar@luv2code.com','2021-06-22','HR'),
('Carlos','Mendez','carlos.mendez@luv2code.com','2020-03-14','Finance'),
('Julia','Fischer','julia.fischer@luv2code.com','2022-09-30','Finance'),
('Omar','Hassan','omar.hassan@luv2code.com','2019-11-18','HR'),
('Sofia','Rossi','sofia.rossi@luv2code.com','2023-01-25','Finance'),
('Liam','Wilson','liam.wilson@luv2code.com','2021-07-09','Tech'),
('Noah','Martinez','noah.martinez@luv2code.com','2022-05-16','Finance'),
('Ava','Taylor','ava.taylor@luv2code.com','2020-08-21','HR'),
('Mia','Thomas','mia.thomas@luv2code.com','2023-03-12','HR'),
('Ethan','Moore','ethan.moore@luv2code.com','2021-10-04','Tech'),
('Chloe','Anderson','chloe.anderson@luv2code.com','2022-12-27','HR'),
('Isabella','Thompson','isabella.thompson@luv2code.com','2020-02-14','Finance'),
('Arjun','Patel','arjun.patel@luv2code.com','2024-01-08','Tech'),
('Neha','Singh','neha.singh@luv2code.com','2021-04-19','HR'),
('Lucas','Garcia','lucas.garcia@luv2code.com','2023-06-05','Finance'),
('Amelia','Martins','amelia.martins@luv2code.com','2020-09-23','HR'),
('Hiro','Tanaka','hiro.tanaka@luv2code.com','2022-11-11','Tech'),
('Emma','Dubois','emma.dubois@luv2code.com','2021-08-29','Finance'),
('Mateo','Silva','mateo.silva@luv2code.com','2023-02-17','Tech'),
('Nora','Schmidt','nora.schmidt@luv2code.com','2020-07-06','Finance'),
('Zara','Khan','zara.khan@luv2code.com','2022-04-13','HR'),
('Felix','Meyer','felix.meyer@luv2code.com','2024-03-22','Tech'),
('Isha','Reddy','isha.reddy@luv2code.com','2021-12-01','HR'),
('Daniel','Clark','daniel.clark@luv2code.com','2023-09-14','Finance'),
('Grace','Lewis','grace.lewis@luv2code.com','2020-01-28','HR'),
('Henry','Walker','henry.walker@luv2code.com','2022-08-07','Tech'),
('Aarav','Nair','aarav.nair@luv2code.com','2021-03-16','Tech'),
('Elena','Popov','elena.popov@luv2code.com','2023-05-30','Finance'),
('Marco','Bianchi','marco.bianchi@luv2code.com','2020-10-19','Finance'),
('Layla','Hughes','layla.hughes@luv2code.com','2022-06-24','HR'),
('Ibrahim','Saleh','ibrahim.saleh@luv2code.com','2024-02-11','HR'),
('Yara','Haddad','yara.haddad@luv2code.com','2021-09-08','Finance'),
('Seung','Kim','seung.kim@luv2code.com','2023-11-26','Tech'),
('Nina','Ivanova','nina.ivanova@luv2code.com','2020-04-03','Finance'),
('Tom','Baker','tom.baker@luv2code.com','2022-07-18','HR'),
('Riya','Chopra','riya.chopra@luv2code.com','2021-01-12','HR'),
('Jasper','Verhoeven','jasper.verhoeven@luv2code.com','2023-04-09','Tech'),
('Marek','Nowak','marek.nowak@luv2code.com','2020-11-25','Tech'),
('Aisha','Abdi','aisha.abdi@luv2code.com','2024-05-14','HR'),
('Jonas','Karlsson','jonas.karlsson@luv2code.com','2022-02-20','Tech');
