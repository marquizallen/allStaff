#ALL Staff - Project Setup Guide

##Introduction

This guide provides step-by-step instructions for setting up the All Staff application after installing all the required software and tools.

It covers the process of downloading the project repository, configuring the PostgreSQL database, initializing and populating the database tables, and configuring the application to ensure that it runs properly.

Before proceeding, make sure that you have completed all the prerequisites outlined in the [Installation Guide](INSTALLATION.md).

---
##Table of Contents

1. [Downloading the Project Repository](#1-downloading-the-project-repository)
2. [Database Setup](#2-setting-up-your-database)
3. [Database Population](#3-populating-the-database)
4. [Lombok](#4-injecting-lombok)
5. [Data Initialization](#5-data-initialization)

---

##1. Downloading the Project Repository

1.) Open your web browser and navigate to the GitHub repository.

2.) Once you're on the repository's main page, locate and click the green Code button.

3.) In the dropdown menu, locate and click Download ZIP.

4.) Wait for the repository to finish downloading. Once completed, navigate to your computer's Downloads folder and locate the downloaded ZIP file.

5.) Right-click the downloaded ZIP file and select Extract All (Windows) or Uncompress (macOS).

6.) Once extracted, open the resulting folder. You should now have access to all the files and folders included in the repository.

Note: Downloading a repository as a ZIP file does not include its Git commit history or version control information. It only downloads the files from the selected branch.

---
##2. Setting Up Your Database


1.) Open your pgAdmin 4 application from the Launchpad or search it up on your Terminal.

<img src="docs/images/database_setup/psql_1.png" width="500">



2.) Expand the Servers tab. When prompted, enter the password for the *postgres* user that you created during the PostgreSQL installation.

<img src="docs/images/database_setup/psql_2.png" width="500">



3.) Once the correct password is entered, expand the PostgreSQL 17 (or your version) tab, right click on Databases tab, then click Create, then "Database..."

<img src="docs/images/database_setup/psql_3.png" width="500">



4.) Enter *employee_management* as the database name, then click Save.

<img src="docs/images/database_setup/psql_4.png" width="500">



5.) Once the database is created, right-click on Login/Group Roles tab, then click Create, and then "Login/Group Roles".

<img src="docs/images/database_setup/psql_5.png" width="500">


6.) Under the **General** tab, enter *management* in the **Name** field. Next, navigate to the **Definition** tab and enter *password1234* in the **Password** field. Finally, proceed to the **Privileges** tab and enable all the privileges listed below, then click Save.

<img src="docs/images/database_setup/psql_6.png" width="300"; margin-right: 5%> 
<img src="docs/images/database_setup/psql_7.png" width="300"; margin-right: 5%> 
<img src="docs/images/database_setup/psql_8.png" width="300"; margin-right: 5%> 


7.) Once the role is saved, expand the Databases tab, right-click on the **employee_management** database, and then click Properties.

<img src="docs/images/database_setup/psql_9.png" width="500">


8.) Redirect to **Security** tab, then click the plus button to add a Grantee. Click the dropdown arrow from the newly added grantee then scroll down and find *management*.

<img src="docs/images/database_setup/psql_10.png" width="500">


9.) Make sure to check all the privileges available on the **Privileges** tab. And finally, click Save.

<img src="docs/images/database_setup/psql_11.png" width="500">

---
##3.) Populating The Database

1.) Open Spring Tools For Eclipse Launcher and browse your desired workbench. I highly recommend to create a folder in your Desktop for easier navigation.


<img src="docs/images/database_populate/db1.0.png" width="500">


2.) Click the **Import projects...** tab. Once the Import window pops up, expand the **General Tab** then click "Existing Projects into Workspace". After clicking, click the **Next > ** button. 

<img src="docs/images/database_populate/db1.1.png" width="500">


3.) Browse for the ZIP file that you've extracted, then click **Finish**. The entire project should load up shortly after.

<img src="docs/images/database_populate/db1.2.png" width="500">


4.) Once the project has finished loading, right-click the project folder, select **Run As**, and then click **Spring Boot App**.
Running the application will automatically initialize the database by creating the necessary tables and inserting the initial rows.
This will not contain any actual application data yet.

<img src="docs/images/database_populate/db2.png" width="500">


5.) Once the application has successfully started and the database initialization is complete, stop the application by simply clicking the **Stop** icon on the top left side of the IDE.

---
##4.) Injecting Lombok

1.) Before proceeding with the tables and rows population process, we must first install and configure Lombok.

2.) Go to **Help** then click **Install New Software...**

<img src="docs/images/database_populate/lombok1.png" width="500">


3.) Click **Add**. Enter *Lombok* on the Name field, then paste *https://projectlombok.org/p2* on the Location field.

<img src="docs/images/database_populate/lombok2.png" width="500">


4.) Check the **Lombok** box, click **Next**, accept the license terms, and click **Finish**. Next, restart your IDE.

<img src="docs/images/database_populate/lombok3.png" width="500">


5.) After restarting, go the **pom.xml** and inject **Lombok** dependency manually by typing the following:

<img src="docs/images/database_populate/lombok4.png" width="500">

##### Why do we need Lombok?

Lombok helps reduce boilerplate code by automatically generating commonly used methods such as getters, setters, constructors, 
and more. This keeps our Java classes cleaner, shorter, and easier to maintain.

---
##5.) Data Initialization

1.) On your Package Explorer, go to **src / main / java /employee_management / Controllers / DataInitializers / DataInitializer.java** 

<img src="docs/images/database_populate/db3.png" width="500">


2.) Within the **DataInitializer** class, you will see two different methods in the **Main()** method:

<img src="docs/images/database_populate/db6.png" width="400">


The **createManagementAcc(String[]args)** will create the management account that you can use to sign in on the application. 
You may also change the credentials if you wish to.

<img src="docs/images/database_populate/db4.png" width="400">


The **addNewEmployees(String[]args)** method inserts three sample records into **personal_info** table. You may also modify or add employee information as needed.

<img src="docs/images/database_populate/db5.png" width="400">


3.) To begin the initialization process, call the **createManagementAcc()** method on Main() with your preferred credentials to create a sign-in account. 

4.) On the Package Explorer, right click on the **DataInitalizer.java** class then click **Run As > Java Application**.

5.) After successfully creating a sign-in account, click the Stop icon on the top left side of the IDE.
46) Remove the **createManagementAcc(args)** method on Main(), and put addNewEmployees(args) to populate the **personal_info** tables.


7.) Right click on the **DataInitializer.java** once again, and then click **Run As > Java Application**.

8.) After successfully initializing data, click the Stop icon on the top left side of the IDE.
59.) Refresh your pgAdmin4 application, then expand the **employee_management** database, and then click **Schemas > Tables**.


10.) On the **Tables** tab, you should see 9 different tables:

* dates
* employment_info
* inactive_employees
* managers_user
* ongoing_shifts
* personal_info
* schedule
* shift_summary
* time_now

Right-click on the managers_user then click **View/Edit Data > All Rows**, you should see the username that you've 
initialized
and the encoded password.


Right-click on the personal_info then click **View/Edit Data > All Rows**, you should see the three sample records that you've initialized on the DataInitializer class.
	

11.) On the left hand corner of the IDE is the Boot Dashboard. Extend the **local** tab, and look for the project.

<img src="docs/images/database_populate/boot_dash.png" width="350">

12.) If the specific project (in this example, it's named *ems-project*) is found, right-click it, then click **Restart**. If prompted which application to run, select
**EmsProjectApplication**.

13.) Once the application has successfully started, right-click the project again and select **Open Web Browser**. This should open the application's Log In page in your browser.

<img src="docs/images/database_populate/login.png" width="600">

14.) Enter the login credentials you initialized earlier. If both username and password are correct, you will be successfully redirected to the **Dashboard** page.

15.) Navigate to the **Employees** and go to **Inactive Employees**. It will show the employees that you initialized earlier.

16.) Click the **Manage Employee** button and fill up the following field. 

17.) Then click **Submit** to put the new hire on board!

** And you're all set! ** Enjoy exploring the application, and have fun! 

I encourage you to check the [Quick Tutorial](TUTORIAL.md) to see how the application works!

	







