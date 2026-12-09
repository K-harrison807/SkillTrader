-- ================================================================
-- CAMPUS SKILLTRADER DATABASE
-- Copy everything in this file, paste into MySQL Workbench and run it.
-- Database name: skilltrader
-- ================================================================

DROP DATABASE IF EXISTS skilltrader;
CREATE DATABASE skilltrader
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
USE skilltrader;

-- 1. Student accounts
CREATE TABLE users (
    user_id         INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    student_number  VARCHAR(20) NOT NULL UNIQUE,
    full_name       VARCHAR(100) NOT NULL,
    email           VARCHAR(150) NOT NULL UNIQUE,
    password_hash   CHAR(64) NOT NULL,
    bio             VARCHAR(500),
    profile_colour  VARCHAR(7) DEFAULT '#5B31C4',
    is_online       BOOLEAN NOT NULL DEFAULT FALSE,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- 2. Skill categories shown in Browse Skills
CREATE TABLE categories (
    category_id     INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    category_name   VARCHAR(60) NOT NULL UNIQUE,
    colour_code     VARCHAR(7) NOT NULL DEFAULT '#5B31C4'
) ENGINE=InnoDB;

-- 3. A skill a student offers or wants to learn
CREATE TABLE skills (
    skill_id         INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    owner_id         INT UNSIGNED NOT NULL,
    category_id      INT UNSIGNED NOT NULL,
    skill_name       VARCHAR(100) NOT NULL,
    description      TEXT NOT NULL,
    skill_type       ENUM('OFFER','NEED') NOT NULL DEFAULT 'OFFER',
    level            ENUM('BEGINNER','INTERMEDIATE','ADVANCED') DEFAULT 'BEGINNER',
    is_active        BOOLEAN NOT NULL DEFAULT TRUE,
    created_at       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_skills_owner FOREIGN KEY (owner_id) REFERENCES users(user_id) ON DELETE CASCADE,
    CONSTRAINT fk_skills_category FOREIGN KEY (category_id) REFERENCES categories(category_id),
    INDEX ix_skills_name (skill_name),
    INDEX ix_skills_owner (owner_id)
) ENGINE=InnoDB;

-- 4. A request to exchange one skill for another
CREATE TABLE trade_requests (
    trade_id             INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    requester_id         INT UNSIGNED NOT NULL,
    receiver_id          INT UNSIGNED NOT NULL,
    requested_skill_id   INT UNSIGNED NOT NULL,
    offered_skill_id     INT UNSIGNED NULL,
    request_message      VARCHAR(500),
    status               ENUM('PENDING','ACCEPTED','DECLINED','CANCELLED') NOT NULL DEFAULT 'PENDING',
    created_at           TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    responded_at          TIMESTAMP NULL,
    CONSTRAINT fk_trade_requester FOREIGN KEY (requester_id) REFERENCES users(user_id) ON DELETE CASCADE,
    CONSTRAINT fk_trade_receiver FOREIGN KEY (receiver_id) REFERENCES users(user_id) ON DELETE CASCADE,
    CONSTRAINT fk_trade_requested_skill FOREIGN KEY (requested_skill_id) REFERENCES skills(skill_id),
    CONSTRAINT fk_trade_offered_skill FOREIGN KEY (offered_skill_id) REFERENCES skills(skill_id),
    INDEX ix_trade_receiver_status (receiver_id, status)
) ENGINE=InnoDB;

-- 5. Private chat messages between two students
CREATE TABLE messages (
    message_id       INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    sender_id        INT UNSIGNED NOT NULL,
    receiver_id      INT UNSIGNED NOT NULL,
    message_text     TEXT NOT NULL,
    is_read          BOOLEAN NOT NULL DEFAULT FALSE,
    sent_at          TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_message_sender FOREIGN KEY (sender_id) REFERENCES users(user_id) ON DELETE CASCADE,
    CONSTRAINT fk_message_receiver FOREIGN KEY (receiver_id) REFERENCES users(user_id) ON DELETE CASCADE,
    INDEX ix_messages_conversation (sender_id, receiver_id, sent_at)
) ENGINE=InnoDB;

-- 6. In-app notifications for messages and trade requests
CREATE TABLE notifications (
    notification_id   INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    user_id           INT UNSIGNED NOT NULL,
    notification_type ENUM('MESSAGE','TRADE_REQUEST','TRADE_UPDATE','SYSTEM') NOT NULL,
    notification_text VARCHAR(255) NOT NULL,
    related_trade_id  INT UNSIGNED NULL,
    is_read           BOOLEAN NOT NULL DEFAULT FALSE,
    created_at        TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_notification_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    CONSTRAINT fk_notification_trade FOREIGN KEY (related_trade_id) REFERENCES trade_requests(trade_id) ON DELETE SET NULL,
    INDEX ix_notification_user_read (user_id, is_read)
) ENGINE=InnoDB;

-- Useful views for reports / displaying data
CREATE VIEW vw_available_skills AS
SELECT s.skill_id, s.skill_name, s.description, s.level, c.category_name,
       u.full_name AS offered_by, u.email AS offered_by_email
FROM skills s
JOIN users u ON u.user_id = s.owner_id
JOIN categories c ON c.category_id = s.category_id
WHERE s.skill_type = 'OFFER' AND s.is_active = TRUE;

CREATE VIEW vw_unread_notifications AS
SELECT n.notification_id, u.email, u.full_name, n.notification_type,
       n.notification_text, n.created_at
FROM notifications n
JOIN users u ON u.user_id = n.user_id
WHERE n.is_read = FALSE;

-- Categories
INSERT INTO categories (category_name, colour_code) VALUES
('Programming', '#2563EB'),
('Creative Design', '#9333EA'),
('Academic Support', '#16A34A'),
('Technical Support', '#EA580C'),
('Web Development', '#0891B2'),
('Database', '#DB2777');

-- Six group accounts. Passwords are SHA-256 values created by MySQL.
INSERT INTO users (student_number, full_name, email, password_hash, bio, profile_colour) VALUES
('20260001', 'Happyness Tamia Madlophe', 'happyness.madlophe@campus.edu', SHA2('happy123',256), 'Java student and study partner.', '#2563EB'),
('20260002', 'Malwandie Gule', 'malwandie.gule@campus.edu', SHA2('malwandie123',256), 'Creative design enthusiast.', '#9333EA'),
('20260003', 'Voughan Buhr', 'voughan.buhr@campus.edu', SHA2('voughan123',256), 'Maths tutor and spreadsheet helper.', '#16A34A'),
('20260004', 'Keabetswe Harrison', 'keabetswe.harrison@campus.edu', SHA2('keabetswe123',256), 'PC troubleshooting and software setup.', '#EA580C'),
('20260005', 'Sibusiso Mhlongo', 'sibusiso.mhlongo@campus.edu', SHA2('sibusiso123',256), 'Web design and front-end basics.', '#0891B2'),
('20260006', 'Oscar Sithole', 'oscar.sithole@campus.edu', SHA2('oscar123',256), 'MySQL and database design support.', '#DB2777');

-- Each group member has an offered skill and a skill they want in return.
INSERT INTO skills (owner_id, category_id, skill_name, description, skill_type, level) VALUES
(1,1,'Java Programming','Help with Java assignments, object-oriented programming and exam preparation.','OFFER','INTERMEDIATE'),
(1,2,'Graphic Design','Looking for help with posters and presentation design.','NEED','BEGINNER'),
(2,2,'Graphic Design','Canva posters, simple logos and presentation design.','OFFER','INTERMEDIATE'),
(2,1,'Java Programming','Looking for Java programming support.','NEED','BEGINNER'),
(3,3,'Maths Tutoring','Algebra, calculus and test revision support.','OFFER','ADVANCED'),
(3,4,'PC Repairs','Looking for laptop troubleshooting support.','NEED','BEGINNER'),
(4,4,'PC Repairs','Basic hardware checks, software setup and laptop troubleshooting.','OFFER','INTERMEDIATE'),
(4,3,'Maths Tutoring','Looking for maths revision assistance.','NEED','BEGINNER'),
(5,5,'Web Design','Responsive pages using HTML and CSS.','OFFER','INTERMEDIATE'),
(5,6,'Database Basics','Looking for help with MySQL queries.','NEED','BEGINNER'),
(6,6,'Database Basics','MySQL tables, relationships, queries and simple reports.','OFFER','INTERMEDIATE'),
(6,5,'Web Design','Looking for HTML and CSS assistance.','NEED','BEGINNER');

-- Example conversation and a trade request, so the interface has data to demonstrate.
INSERT INTO messages (sender_id, receiver_id, message_text) VALUES
(1,3,'Hi Voughan, I saw that you offer Maths Tutoring. Can you help me prepare for the test?'),
(3,1,'Sure! I would like some help with Java Programming in return.');

INSERT INTO trade_requests (requester_id, receiver_id, requested_skill_id, offered_skill_id, request_message) VALUES
(1,3,5,1,'Would you like to trade Maths Tutoring for Java Programming?');

INSERT INTO notifications (user_id, notification_type, notification_text, related_trade_id) VALUES
(3,'MESSAGE','Happyness Tamia Madlophe sent you a new chat message.',NULL),
(3,'TRADE_REQUEST','Happyness Tamia Madlophe sent you a trade request for Maths Tutoring.',1);

-- Optional verification queries. Run them after the script to inspect the result.
SELECT 'Database created successfully.' AS result;
SELECT user_id, full_name, email, student_number FROM users ORDER BY user_id;
SELECT * FROM vw_available_skills;
