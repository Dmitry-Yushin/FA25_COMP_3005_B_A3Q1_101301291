
	COMP 3005 B – Fall 2025

Project Name: PostgreSQL_CRUD_App
Project type: Assignment 3 Question 1
Student name: Dmitry Yushin
Student ID: 101301291
Date started: Monday, October 27, 2025
Date Finished: Saturday, November 1, 2025

Used Programming Languages: Java, SQL.
Used Technologies: Visual Studio Code, PostgreSQL 18, pgAdmin 4, Java Database Connectivity (JDBC).

Video Instructions Link: https://mediaspace.carleton.ca/media/COMP+3005+-+Assignment+3+Question+1/1_cwhvdzx9


	Included Files:

1. App.java - Main application class

2. DBConfig.java - Database connection class

3. postgresql-42.7.8.jar - Java Database Connectivity driver

4. README.txt - Instructions file

5. SQL_Queries.txt - List of used SQL queries



	Instructions to Compile the Project:

1. Upload and set up an official PostgreSQL (version 8 or later is recommended) and pgAdmin 4 (at the same package) applications.

2. Create a PostregSQL database using pgAdmin 4 application.

3. Prepare or set up a programming tool which supports Java language.

4. Create a new project containing containing /src and /lib packages.

5. Upload all source files from GitHub platform, then insert App.java and DBConfig.java files into /src package, and insert postgresql-42.7.8.jar file into /lib package.

6. Open the project through the chosen programming tool, and then open App.java and DBConfig.java files.

5. Edit DBConfig class by replacing the following parameters with the exact values:
5.1) <HOST> - PostgreSQL host ('localhost' by default)
5.2) <PORT> - PostgreSQL port ('5432' by default)
5.3) <DATADASE> - PostgreSQL database name created (program messeges are adapted to 'students' database name)
5.4) <USERNAME> - PostgreSQL account username
5.5) <PASSWORD> - PostgreSQL account password
5.6) students - Database table name ('students' by default, do not include ' and " symbols)

7. Run App.java code through the programming tool or by terminal (from the file location directory).

8. It is recommended to firstly fill the database table using pgAdmin application (must match with the DBConfig class database table name) or "1. Set the default data" servise option (during runtime).

9. Follow all the instructions written in the terminal and interact with the program using a keyboard (write into the terminal).

10. If, for some reason, the program is wished to finish immediatelly, enter ^C (CTRL + C) combination into the terminal.

11. If the program affection on the table is preferred to be visualized, choose "2. List all students" service option or execute "SELECT * FROM <TABLE>" SQL query for the operated database (replace <TABLE> with the exact table name). Also, all used SQL queries are listed in SQL_Queries.txt file (applied to 'students' table).
