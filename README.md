\# MotorPH Employee App – GUI Version



This project is a Graphical User Interface (GUI) implementation of the MotorPH Employee App, designed to manage employee records with improved usability and input validation.



It is built using \*\*Java\*\*, \*\*Swing\*\*, and \*\*Apache Maven\*\*, following the approved Change Request (MPHCR01-Feature 1).



---



\## 🔧 Features



\- ✅ Secure employee login

\- ✅ View all employee records in a table

\- ✅ Input error handling for:

&nbsp; - Invalid Employee Number

&nbsp; - Invalid Pay Coverage

\- ✅ Reads from `employees.csv` and `login\_credentials.csv`

\- ✅ Follows proper Java packaging and Maven structure



---



\## 📁 Project Structure



MotorPHEmployeeAppGUI/

├── pom.xml

├── .gitignore

├── README.md

├── src/

│ └── main/

│ ├── java/

│ │ └── com/

│ │ └── motorph/

│ │   |── motorphemployeeappgui/

│ │    |   └── gui/

| |    |   |   ├── EmployeeViewerGUI.java

| |    |   |   ├── LoginScreen.java

│ │    |   └── model/

│ │    |   |   ├── Employee.java

│ │    |   └── util/

│ │   |   |   ├── AuthManager.java

│ │   |   |   ├── EmployeeManager.java

│ │   |   └── MotorPHEmployeeAppGUI.java

│ └── resources/

│ ├── employees.csv

│ └── login\_credentials.csv





---



\## 🖥️ How to Run



\### Prerequisites



\- NetBeans (or any Java IDE that supports Maven)

\- Java JDK 17 or above

\- Maven



---



\### Running the App in NetBeans



1\. Clone or download this repository to your computer.

2\. Open NetBeans.

3\. Go to `File > Open Project`.

4\. Select the unzipped `MotorPHEmployeeAppGUI` folder.

5\. Ensure the following CSV files are placed inside:

src/main/resources/

├── employees.csv

└── login\_credentials.csv

6\. In the `gui` package, right-click `LogInScreen.java` and select \*\*Run File\*\*.



---



\## 🔐 Default Login Credentials



You may use any of the following accounts to log in (from `login\_credentials.csv`):



| Last Name    | First Name     |

|--------------|----------------|

| Garcia       | Manuel III     |

| Lim          | Antonio        |

| Aquino       | Bianca Sofia   |

| Reyes        | Isabella       |

| Hernandez    | Eduard         |

| Villanueva   | Andrea Mae     |

| San Jose     | Brad           |

| Romualdez    | Alice          |

| Atienza      | Rosie          |

| Alvaro       | Roderick       |

| Salcedo      | Anthony        |

| Lopez        | Josie          |

| Farala       | Martha         |

| Martinez     | Joshua         |



\*Note: The login requires an exact match of \*\*Last Name\*\* and \*\*First Name\*\*.\*



---



\## ⚙️ Maven Details



\*\*Main Class (from `pom.xml`)\*\*:

```xml

<exec.mainClass>com.motorph.motorphemployeeappgui.MotorPHEmployeeAppGUI</exec.mainClass>



Use this for command line execution (if needed):

mvn clean compile exec:java



🧾 Notes

This project was built based on the approved change request MPHCR01 as part of the MotorPH software upgrade to improve usability and ensure better error handling through a GUI interface.



📘 License

This is a student project submitted for academic purposes and is not intended for commercial use.



