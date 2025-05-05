# Sunghoon's Project 

## Fire Incident Reporting & Emergency Response Management System

*What will the application do?*
The application will allow users to record fire incidents, track fire department responses, and analyze fire occurrence patterns.
It will store data, enabling users to save and reload fire incident records.
A graphical interface will be developed to visualize fire trends and emergency response efficiency.

*Who will use it?*
Fire departments, emergency response teams, and city officials will use this application to manage fire incidents and response records.
It will help fire stations track emergency calls, analyze fire trends, and improve resource allocation.
Researchers and safety planners can also use the data to develop better fire prevention strategies.

*Why is this project of interest to you?*
Last year, the Korean movie "Firefighters" gained widespread attention for realistically portraying the harsh working conditions of firefighters in Korea.
The film moved many people, raising awareness about the challenges firefighters face and the importance of improving emergency response systems.
Inspired by this, I wanted to develop an application that helps fire departments track incidents, analyze response efficiency, and contribute to better fire safety management.

*User Stories*
- As a user, I want to be able to report a fire incident by providing details such as location, severity, and time of occurrence.
- As a user, I want to be able to view a list of recorded fire incidents in different locations.
- As a user, I want to be able to track which fire department responded to a specific fire incident.
- As a user, I want to be able to update the status of a fire incident (e.g., ongoing, under control, extinguished).
- As a user, I want to be able to analyze fire occurrences by location to identify high-risk areas.
- As a user, I want to be able to save fire incident records and reload them later.
- As a user, I want to be able to visualize fire incidents and response times using graphical charts. 
- As a user, I want to be able to save all fire incidents and department responses to a file, so that my data is not lost when the program exits.
- As a user, I want to be able to load fire incident records from a file when I restart the application, so I can continue where I left off.

*Improvement with refactoring*
 In the current code, there are parts that violate Single Responsibility Principle (SRP) and Liskov Substitution Principle (LSP). 
 For example, the MainFrame class is responsible for setting up the GUI components as well as handling data loading and saving, meaning the responsibilities are not clearly separated. 
 To solve this problem, I could add a Controller class or Service class to separate the business logic and data management aspects. 
 Additionally, using design patterns can help improve the code’s extensibility and maintainability. 
 For example, applying the Observer Pattern could allow changes in the FireIncidentManager (such as adding a new incident) to be reflected in the GUI in real-time. 
 I could also apply the Factory Pattern to encapsulate the creation logic of different FireIncident and FireDepartment objects, reducing dependencies on object creation and increasing the flexibility of the code.
By refactoring in this way, I can clearly separate the responsibilities of each class and improve the structure of the code to make it easier to extend and maintain. 
 
