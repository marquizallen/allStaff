
# All Staff Tools and Software Installations

#####Prerequisites:
The following software and tools must be installed before setting up and running the project:

* PostgreSQL - relational database management system.
* pgAdmin 4 - graphical tool for managing the PostgreSQL database
* Spring Tools for Eclipse (STS) - IDE for developing and running Spring Boot applications.
* Java Development Kit (JDK) 23 or 25 - required for compiling and running the application.

---
#####PostgreSQL
#####Step 1: Download PostgreSQL

1.) Visit the official download page: <https://www.postgresql.org/download/macosx/>

2.) Select **Download the Installer.**

3.) Choose the macOS version and PostgreSQL version you want.

4.) Download the *.dmg* installer.

#####Step 2: Run The Installer

1.) Open the downloaded *.dmg* file.

2.) Launch the PostgreSQL installer.

3.) Follow the installation wizard.

4.) Select the components you need:

   - PostgreSQL Server
   - pgAdmin 4
   - Command Line Tools
   - Stack Builder (Optional)

5.) Choose an installation directory.

6.) Set a password for the PostgreSQL *postgres* superuser.

7.) Keep the default port 5432.

8.) Complete the installation and move the installer to the trash.

---
#####Spring Tools For Eclipse (STS)
#####Step 1: Download Spring Tools For Eclipse

1.) Visit the official download page: <https://spring.io/tools#eclipse>

2.) Download the compatible version for your device. (I have the MACOS X86-64)

#####Step 2: Install the application

1.) Open Downloads folder and open the downloaded *.dmg* file.

2.) In the window that opens, drag the Spring Tools For Eclipse (or Spring Tools Suite4) into the application
folder.

3.) Follow the wizard installer, until the installation is complete.

---
#####Java (JDK 23 or 25)

1.) Download the macOS *.dmg* installer from Oracle Java downloads. JDK 23 would be ideal for this application.

2.) Open the *.dmg* file and double click the .*pkg* installer inside.

3.) Click Continue/Install, enter your mac password and wait for the setup to finish.

4.) Open Terminal and run: **java --version**. This will return the current version of Java in your system.

---
## Next Step: Application Setup

Now that all the required software and development tools have been installed, you're ready to configure and run the All Staff application.

Proceed to the setup guide for instructions on configuring the PostgreSQL database, preparing the application environment, and running the project.

**[Continue to the Setup Guide](SETUP.md)**


