# My Personal Project

## Introduction
This project aims to create an application that creates a connection between students and universities, I want this to be from a perspective of a college counselor. The application will maintain two primary lists: one for students (X) and one for universities (Y). Each student profile will include academic grades and extracurricular activities (ECs), while each university profile will able to put out their available degrees and specific admission requirements (with grades and ECs). The college counselor will be able to match students with suitable universities based on these criteria. Additionally, the application will also help the college counselor change the student grades and ECs, as well as university requirements.

The primary users of this application will be college counselors, high school students and univerisites. College counselors can use the tool to provide more informed and personalized advice to students, while students can benefit from a clearer understanding of which universities align with their academic and extracurricular profiles. Additionally, universities can keep changing their requirements and grades for specific degrees which will be available for students. This project is of particular interest to me because I have a friend currently in high school who is struggling to find the right university. By designing this application, I hope to create a program that can assist students, like my friend, in making more informed decisions about their univerisites. 

## User Stories
- As a user, I want to be able to **add** a student to the system with their name, academic grades, extracurricular activities name, GPA, location preferences.

- As a user, I want to be able to **add** a university to the system with its degree programs, admission requirements, location, acceptance rate.

- As a user, I want to be able to **view** a list of all students in the system, including their grades, extracurricular activities, and university matches. 

- As a user, I want to be able to **alter** students grades and their location preferences. 

- As a user, I want to be able to **match** students with suitable universities based on their grades, extracurricular activities, and university requirements

- As a user, I want to be able to **save** my program with all the data exactly as it was at the time of saving.

- As a user, I want to be able to recieve an option to **load** my saved program or start a new one.  

- As a user, I want to be able to **add** multiple statistics to a student that would be displayed on the screen. 

- As a user, I want to be able to **load** data that has previously saved as soon as the application is opened.  


## Instructions for End User
– You can generate the first required action related to the user story "adding multiple Xs to a Y" by first adding a list of universities using the "Add Universities" button from the main menu.

– You can generate the second required action related to the user story "adding multiple Xs to a Y" by selecting "Add Student and Their Universities" and associating students with the universities you created.

– You can locate my visual component by observing the success or error image shown when adding a student or university — a thumbs-up image appears if valid, and an invalid icon if not.

– You can save the state of my application by clicking "Save Data" from the main menu.

– You can reload the state of my application by launching the program and selecting "Load Saved Data" when prompted.

## Phase 4: Task 2
Sample Event Log: 

Sun Mar 30 15:01:33 PDT 2025
Student Ansh' was added.

Sun Mar 30 15:01:33 PDT 2025
University 'UBC' added to student 'Ansh'.

Sun Mar 30 15:01:44 PDT 2025
Course 'Math' with grade 89.0 added to student 'Ansh'.

Sun Mar 30 15:01:44 PDT 2025
Extracurricular 'Basketball' (Sports) added to student 'Ansh'.

Sun Mar 30 15:01:51 PDT 2025
Student 'Ansh' was removed


## Phase 4: Task 3 

Phase 4: Task 3 

Looking at the UML class diagram and the overall design of the application, one area I would refactor is the structure of the UI classes. Many of the window classes in the ui package (such as AddStudentWindow, AddUniversityWindow, EditStudentWindow, etc). Share similar patterns: they create forms, gather user input and display results or confirmation dialogs. At the moment, each class currently handles these tasks independently, leading to a duplicated layout and setup logic. 

If I had more time, I would create an abstract class or interface that defines shared behavior for setting up common UI components like buttons, labels and form fields. Window classes could then extend or implement this base class to reuse methods for layout and functionality. This would make the UI code cleaner, reduce duplication and improve consistency across windows. Additionally, it would easier to implement more windows if needed. 
