-- MySQL dump 10.13  Distrib 8.0.41, for Win64 (x86_64)
--
-- Host: localhost    Database: volunteers
-- ------------------------------------------------------
-- Server version	8.0.41

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `community_service`
--

DROP TABLE IF EXISTS `community_service`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `community_service` (
  `service_id` int NOT NULL AUTO_INCREMENT,
  `org_id` int NOT NULL,
  `service_name` varchar(255) NOT NULL,
  `service_type` varchar(100) NOT NULL,
  `description` text,
  `category` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`service_id`),
  UNIQUE KEY `ak_service_name` (`service_name`),
  KEY `fk_community_service_org_id` (`org_id`),
  CONSTRAINT `fk_community_service_org_id` FOREIGN KEY (`org_id`) REFERENCES `organization` (`org_id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `community_service`
--

LOCK TABLES `community_service` WRITE;
/*!40000 ALTER TABLE `community_service` DISABLE KEYS */;
INSERT INTO `community_service` VALUES 
(1,1,'City Beneath the Stars','Meal Distribution','Providing meals to the homeless in the city center.','Disaster Response'),
(2,2,'Read to Rise','Educational Program','Offering free literacy programs for children and adults.','Education'),
(3,3,'Roots for Tomorrow','Environmental Action','Planting trees in urban areas to improve air quality.','Environment'),
(4,4,'Pulse of Care','Health Screening','Offering free health screenings and basic medical care.','Health'),
(5,5,'Paws & Hearts','Animal Rescue','Rescuing animals from shelters and finding them homes.','Animal Welfare'),
(6,6,'Code the Future','Educational Program','Free workshops to teach kids how to code and use technology.','Education'),
(7,7,'Crystal Clear Waters','Water Purification','Installing water filtration systems in rural areas.','Health'),
(8,8,'Lead the Way','Youth Leadership','Leadership development programs for young people.','Education'),
(9,9,'The Giving Table','Meal Distribution','Collecting and distributing food to families in need.','Disaster Response'),
(10,10,'Safe Streets Initiative','Disaster Relief','Educating communities on crime prevention and safety measures.','Public Safety');
/*!40000 ALTER TABLE `community_service` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `organization`
--

DROP TABLE IF EXISTS `organization`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `organization` (
  `org_id` int NOT NULL AUTO_INCREMENT,
  `org_name` varchar(255) NOT NULL,
  `contact_info` varchar(255) DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  `password` varchar(255) NOT NULL,
  `website` varchar(255) DEFAULT NULL,
  `mission_statement` text,
  PRIMARY KEY (`org_id`),
  UNIQUE KEY `ak_org_name` (`org_name`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `organization`
--

LOCK TABLES `organization` WRITE;
/*!40000 ALTER TABLE `organization` DISABLE KEYS */;
INSERT INTO `organization` VALUES 
(1,'City Outreach','123-456-7890','123 Main St, Cityville','itepRlGA0eF','www.cityoutreach.org','Providing support and services to the underprivileged.'),
(2,'Books for All','987-654-3210','456 Elm St, Booktown','PrIH9G0Tew2','www.booksforall.org','Promoting literacy and education worldwide.'),
(3,'Green Future','555-123-4567','789 Oak St, GreenCity','nOvasToBrL2','www.greenfuture.org','Protecting the environment through community action.'),
(4,'Health for All','222-333-4444','101 Maple St, Healthville','trinLb46o0U','www.healthforall.org','Delivering free health care to underserved communities.'),
(5,'Paws United','666-555-4444','202 Pine St, Petland','5UsTocrlp3s','www.pawsunited.org','Rescuing animals and providing them with forever homes.'),
(6,'Tech Reach','333-777-8888','303 Birch St, TechCity','7i4IqAs4odr','www.techreach.org','Bringing technology education to children and youth.'),
(7,'Pure Water','444-555-6666','404 Cedar St, Waterside','GAmlXapAHlD','www.purewater.org','Delivering clean water solutions to communities in need.'),
(8,'Young Leaders','555-666-7777','505 Fir St, Leadtown','X0NizuvIsa0','www.youngleaders.org','Empowering youth through leadership development.'),
(9,'Feeding Hands','111-222-3333','606 Pine St, Foodville','hedr0frufro','www.feedinghands.org','Providing food security to families in need.'),
(10,'Safe Communities','777-888-9999','707 Willow St, SafeTown','xicRipraq6s','www.safecommunities.org','Educating communities on safety and crime prevention.');
/*!40000 ALTER TABLE `organization` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `schedule`
--

DROP TABLE IF EXISTS `schedule`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `schedule` (
  `schedule_id` int NOT NULL AUTO_INCREMENT,
  `service_id` int NOT NULL,
  `schedule_date` date NOT NULL,
  `start_time` time NOT NULL,
  `end_time` time NOT NULL,
  `location` varchar(255) DEFAULT NULL,
  `max_volunteers` int DEFAULT NULL,
  PRIMARY KEY (`schedule_id`),
  KEY `fk_schedule_service_id` (`service_id`),
  CONSTRAINT `fk_schedule_service_id` FOREIGN KEY (`service_id`) REFERENCES `community_service` (`service_id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `schedule`
--

LOCK TABLES `schedule` WRITE;
/*!40000 ALTER TABLE `schedule` DISABLE KEYS */;
INSERT INTO `schedule` VALUES 
(1,1,'2025-03-20','10:00:00','14:00:00','City Park Amphitheater, Cityville',50),
(2,1,'2025-03-25','10:00:00','14:00:00','City Park Amphitheater, Cityville',50),
(3,2,'2025-03-22','09:00:00','12:00:00','Main Branch Library, Booktown',30),
(4,2,'2025-03-27','09:00:00','12:00:00','Main Branch Library, Booktown',30),
(5,3,'2025-03-25','08:00:00','12:00:00','Oakwood Community Garden, GreenCity',20),
(6,3,'2025-03-30','08:00:00','12:00:00','Oakwood Community Garden, GreenCity',20),
(7,4,'2025-03-26','09:00:00','13:00:00','Health Clinic Parking Lot, Healthville',40),
(8,4,'2025-03-27','09:00:00','13:00:00','Health Clinic Parking Lot, Healthville',40),
(9,5,'2025-01-30','11:00:00','15:00:00','Pet Adoption Center, Petland',25),
(10,5,'2025-02-04','11:00:00','15:00:00','Pet Adoption Center, Petland',25),
(11,6,'2025-02-10','13:00:00','17:00:00','TechReach HQ, TechCity',20),
(12,6,'2025-02-15','13:00:00','17:00:00','TechReach HQ, TechCity',20),
(13,7,'2025-04-03','08:00:00','12:00:00','Waterside School District, Waterside',50),
(14,7,'2025-04-08','08:00:00','12:00:00','Waterside School District, Waterside',50),
(15,8,'2025-04-05','10:00:00','14:00:00','Leadtown Youth Center',30),
(16,8,'2025-04-10','10:00:00','14:00:00','Leadtown Youth Center',30),
(17,9,'2025-04-07','12:00:00','16:00:00','Feeding Hands Community Center, Foodville',60),
(18,9,'2025-04-12','12:00:00','16:00:00','Feeding Hands Community Center, Foodville',60),
(19,10,'2025-04-10','09:00:00','13:00:00','SafeTown Municipal Building',40),
(20,10,'2025-04-15','09:00:00','13:00:00','SafeTown Municipal Building',40),
(21,1,'2025-06-05','08:00:00','14:00:00','City Park Amphitheater, Cityville',50),
(22,1,'2025-06-11','10:00:00','14:00:00','City Park Amphitheater, Cityville',50),
(23,2,'2025-06-02','09:00:00','12:00:00','Main Branch Library, Booktown',30),
(24,2,'2025-06-10','09:00:00','12:00:00','Main Branch Library, Booktown',30),
(25,3,'2025-07-05','08:00:00','12:00:00','Oakwood Community Garden, GreenCity',20),
(26,3,'2025-07-10','08:00:00','12:00:00','Oakwood Community Garden, GreenCity',20),
(27,4,'2025-07-20','09:00:00','13:00:00','Health Clinic Parking Lot, Healthville',40),
(28,4,'2025-07-25','09:00:00','13:00:00','Health Clinic Parking Lot, Healthville',40),
(29,5,'2025-08-01','11:00:00','15:00:00','Pet Adoption Center, Petland',25),
(30,5,'2025-08-14','11:00:00','15:00:00','Pet Adoption Center, Petland',25),
(31,6,'2025-08-10','13:00:00','17:00:00','TechReach HQ, TechCity',20),
(32,6,'2025-08-16','13:00:00','17:00:00','TechReach HQ, TechCity',20),
(33,7,'2025-09-03','08:00:00','12:00:00','Waterside School District, Waterside',50),
(34,7,'2025-09-08','08:00:00','12:00:00','Waterside School District, Waterside',50),
(35,8,'2025-09-05','10:00:00','14:00:00','Leadtown Youth Center',30),
(36,8,'2025-09-10','10:00:00','14:00:00','Leadtown Youth Center',30),
(37,9,'2025-10-07','12:00:00','16:00:00','Feeding Hands Community Center, Foodville',60),
(38,9,'2025-10-12','12:00:00','16:00:00','Feeding Hands Community Center, Foodville',60),
(39,10,'2025-10-10','09:00:00','13:00:00','SafeTown Municipal Building',40),
(40,10,'2025-10-15','09:00:00','13:00:00','SafeTown Municipal Building',40);
/*!40000 ALTER TABLE `schedule` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `volunteer`
--

DROP TABLE IF EXISTS `volunteer`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `volunteer` (
  `volunteer_id` int NOT NULL AUTO_INCREMENT,
  `first_name` varchar(255) NOT NULL,
  `last_name` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `phone_number` varchar(15) DEFAULT NULL,
  `status` enum('Active','Inactive') DEFAULT 'Active',
  `date_joined` date NOT NULL,
  PRIMARY KEY (`volunteer_id`),
  UNIQUE KEY `ak_email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `volunteer`
--

LOCK TABLES `volunteer` WRITE;
/*!40000 ALTER TABLE `volunteer` DISABLE KEYS */;
INSERT INTO `volunteer` VALUES 
(1,'Alice','Smith','alice.smith@email.com','alice123','555-1234','Active','2025-03-01'),
(2,'Bob','Jones','bob.jones@email.com','bob123','555-5678','Active','2025-03-05'),
(3,'Charlie','Brown','charlie.brown@email.com','charlie123','555-9876','Inactive','2025-02-20'),
(4,'Diana','White','diana.white@email.com','diana123','555-1112','Active','2025-03-15'),
(5,'Eva','Green','eva.green@email.com','eva123','555-2223','Active','2025-03-18'),
(6,'Frank','Black','frank.black@email.com','frank123','555-3334','Inactive','2025-01-10'),
(7,'Grace','Miller','grace.miller@email.com','grace123','555-4445','Active','2025-03-12'),
(8,'Hank','Davis','hank.davis@email.com','hank123','555-5556','Active','2025-02-25'),
(9,'Ivy','Martinez','ivy.martinez@email.com','ivy123','555-6667','Inactive','2025-03-01'),
(10,'Jack','Wilson','jack.wilson@email.com','jack123','555-7778','Active','2025-03-07'),
(11,'Priscilla','Chavez','priscilla.chavez@email.com','priscilla123','9054651272','Active','2025-01-01'),
(12,'Mylah','Cruz','mylah.cruz@email.com','mylah123','9052635881','Active','2025-01-01'),
(13,'Everlee','Henderson','everlee.hendersonz@email.com','everlee123','9054098810','Active','2025-01-01'),
(14,'Ariah','Medina','ariah.medina@email.com','ariah123','9052526194','Active','2025-01-01'),
(15,'Andrew','Aguirre','andrew.aguirre@email.com','andrew123','9059767384','Active','2025-01-01'),
(16,'Esther','Portillo','esther.portillo@email.com','esther123','9058422402','Active','2025-01-01'),
(17,'Emmalyn','Lopez','emmalyn.lopez@email.com','emmalyn123','9053680641','Active','2025-01-01'),
(18,'Emory','Soto','emory.soto@email.com','emory123','9051250369','Active','2025-01-01'),
(19,'Yousef','Mendoza','yousef.mendoza@email.com','yousef123','9053313779','Active','2025-01-01'),
(20,'Nora','Aguilar','nora.aguilar@email.com','nora123','9053813367','Active','2025-01-01');
/*!40000 ALTER TABLE `volunteer` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `volunteer_hours`
--

DROP TABLE IF EXISTS `volunteer_hours`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `volunteer_hours` (
  `hours_id` int NOT NULL AUTO_INCREMENT,
  `volunteer_id` int NOT NULL,
  `schedule_id` int NOT NULL,
  `hours_logged` int NOT NULL,
  `date_logged` date NOT NULL,
  PRIMARY KEY (`hours_id`),
  KEY `fk_schedule_id_hours` (`schedule_id`),
  KEY `fk_volunteer_participation` (`volunteer_id`,`schedule_id`),
  CONSTRAINT `fk_schedule_id_hours` FOREIGN KEY (`schedule_id`) REFERENCES `schedule` (`schedule_id`),
  CONSTRAINT `fk_volunteer_id_hours` FOREIGN KEY (`volunteer_id`) REFERENCES `volunteer` (`volunteer_id`),
  CONSTRAINT `fk_volunteer_participation` FOREIGN KEY (`volunteer_id`, `schedule_id`) REFERENCES `volunteer_participation` (`volunteer_id`, `schedule_id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `volunteer_hours`
--

LOCK TABLES `volunteer_hours` WRITE;
/*!40000 ALTER TABLE `volunteer_hours` DISABLE KEYS */;
INSERT INTO `volunteer_hours` VALUES 
(1,1,1,4,'2025-03-20'),
(2,2,2,3,'2025-03-22'),
(3,3,3,5,'2025-03-25'),
(4,4,4,4,'2025-03-27'),
(5,5,5,3,'2025-03-29'),
(6,6,6,5,'2025-03-31'),
(7,7,7,6,'2025-04-03'),
(8,8,8,3,'2025-04-05'),
(9,9,9,4,'2025-04-07'),
(10,10,10,5,'2025-04-10');
/*!40000 ALTER TABLE `volunteer_hours` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `volunteer_participation`
--

DROP TABLE IF EXISTS `volunteer_participation`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `volunteer_participation` (
  `volunteer_id` int NOT NULL,
  `schedule_id` int NOT NULL,
  `confirmation_status` enum('Pending','Confirmed') DEFAULT 'Pending',
  `role` enum('Coordinator','Assistant','Attendee') NOT NULL,
  PRIMARY KEY (`volunteer_id`,`schedule_id`),
  KEY `fk_schedule_id` (`schedule_id`),
  CONSTRAINT `fk_schedule_id` FOREIGN KEY (`schedule_id`) REFERENCES `schedule` (`schedule_id`),
  CONSTRAINT `fk_volunteer_id` FOREIGN KEY (`volunteer_id`) REFERENCES `volunteer` (`volunteer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `volunteer_participation`
--

LOCK TABLES `volunteer_participation` WRITE;
/*!40000 ALTER TABLE `volunteer_participation` DISABLE KEYS */;
INSERT INTO `volunteer_participation` VALUES 
(1,1,'Confirmed','Coordinator'),
(2,2,'Pending','Assistant'),
(3,3,'Confirmed','Attendee'),
(4,4,'Confirmed','Coordinator'),
(5,5,'Pending','Assistant'),
(6,6,'Confirmed','Attendee'),
(7,7,'Pending','Coordinator'),
(8,8,'Confirmed','Attendee'),
(9,9,'Confirmed','Assistant'),
(10,10,'Pending','Attendee'),
(11,1,'Confirmed','Coordinator'),
(12,2,'Pending','Assistant'),
(13,3,'Confirmed','Attendee'),
(14,4,'Confirmed','Coordinator'),
(15,5,'Pending','Assistant'),
(16,6,'Confirmed','Attendee'),
(17,7,'Pending','Coordinator'),
(18,8,'Confirmed','Attendee'),
(19,9,'Confirmed','Assistant'),
(20,10,'Pending','Attendee');
/*!40000 ALTER TABLE `volunteer_participation` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-04-05 22:52:42
