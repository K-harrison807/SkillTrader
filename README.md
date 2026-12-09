# Campus SkillTrader 🎓💼

We know most students like to say they are broke, why not trade skills??

Campus SkillTrader is a desktop application built in Java that serves as a cashless, peer-to-peer matchmaking platform for university students. 

The project solves a major campus pain point: **student financial stress**. Instead of spending money they don't have on services (like fixing a crashed laptop), students trade their skills. A student who can fix a computer might trade their time with a student who can offer mathematics tutoring or graphic design. By removing money from the equation, this app reduces financial strain on both students and their parents.

![Login](https://github.com/K-harrison807/SkillTrader/blob/main/Skilltrader/campusSkillTraderScreenshots/loginScreen.png)
![Menu](https://github.com/K-harrison807/SkillTrader/blob/main/Skilltrader/campusSkillTraderScreenshots/menu.png)
![Profile](https://github.com/K-harrison807/SkillTrader/blob/main/Skilltrader/campusSkillTraderScreenshots/profile.png)
![Skills](https://github.com/K-harrison807/SkillTrader/blob/main/Skilltrader/campusSkillTraderScreenshots/skills.png)
![SkillDetails](https://github.com/K-harrison807/SkillTrader/blob/main/Skilltrader/campusSkillTraderScreenshots/skillDetails.png)
![SearchBox](https://github.com/K-harrison807/SkillTrader/blob/main/Skilltrader/campusSkillTraderScreenshots/searchBox.png)
![Trades](https://github.com/K-harrison807/SkillTrader/blob/main/Skilltrader/campusSkillTraderScreenshots/searchBox.png)



## 🚀 Key Features

* **Cashless Ecosystem:** Designed purely for peer-to-peer student skill exchanges.
* **Smart Matchmaking Engine:** Queries the SQL database to instantly pair students based on "Skill Offered" vs. "Skill Requested."
* **Asynchronous Match Timer (Multithreading):** Utilizes Java Threads to run a 60-second real-time search background worker. If a live match is not found within 1 minute, the app seamlessly saves the user's profile to the pool and updates their status.
* **GUI:** Built with a clean, responsive layout using **Java Swing**.


## ⚙️ How It Works (The Matchmaking Logic)

1. **Registration:** The student enters their Name, Contact Info (Email/Phone), **Skill They Have**, and **Skill They Need**.
2. **The Search:** The app initiates a background "Thread" that polls the database for an exact reciprocal match:
  Student A (Has: Java, Wants: PC Repair) Student B (Has: PC Repair, Wants: Java)
3. **Timeout Rule:** The thread counts down for 60 seconds. 
   * **If matched:** The app immediately displays the contact details of both students on screen.
   * **If no match:** The application saves the student's entry into the database pool so they can be matched passively when another student signs up.

## Run in NetBeans

1. Open this folder as a NetBeans project.
2. Right-click the project and choose **Run**. The splash screen opens first.
3. Use one of the demo accounts below, or set up MySQL and register a real account.

## Login credentials

|               Email              | Password |
 | keabetswe.harrison@campus.edu | keabetswe123 |


## Set up MySQL

run mysql


## Project files

- src/Skilltrader.java — run this main file
- src/CampusSkillTrader.java — screens and user interactions.
- src/Database.java — JDBC login and registration helper.
- database/skilltrader.sql — complete copy-paste MySQL database script.

## Current scope

The interface works fully as a polished starter/demo. Login and registration use MySQL when Connector/J and the database are configured. The skills, chat, trade requests and profile are currently sample in-memory data; the supplied schema includes tables ready for connecting those features in the next iteration.

## 💻 Future Enhancements

* Move from a desktop app to a central web/mobile API.
