# Memory Mate

Memory Mate is a simple personal diary desktop application I built using Java and Swing. The idea behind this project was to create a digital space where users can write and manage their daily thoughts instead of maintaining a physical diary.

While building this project, I mainly focused on understanding Java GUI development, file handling, and how desktop applications work behind the scenes.

---

## Technologies Used

- Java SE  
- Java Swing  
- Java I/O  
- OOP Concepts  

---

## Features

- Write and save daily diary entries  
- View previously saved entries  
- Delete unwanted diary notes  
- Automatically store entries as text files  
- Simple and clean desktop interface built with Swing  

Each diary entry is saved with the current date and time, which helps keep entries organized automatically.

---

## How the Project Works

The application starts with a home screen containing two options:

- Write New Entry  
- View Entries  

When the user writes something and clicks save, the content gets stored as a text file using Java I/O. All entries are saved inside a dedicated folder created automatically by the application.

The View Entries section reads all saved files from the folder and displays them in a list. When an entry is selected, its content is loaded and shown on the screen. Users can also delete entries directly from the application.

---

## Concepts Used

While developing this project, I worked with:

- Java Swing components like JFrame, JButton, JTextArea, JList, and JScrollPane  
- Event handling using ActionListeners  
- File handling operations such as creating, reading, writing, and deleting files  
- Object-Oriented Programming concepts like classes and objects  
- Layout managers for organizing the interface properly  

---

## Project Structure

```bash
MemoryMate
 └── src
     └── memorymate
         ├── Main.java
         ├── HomeFrame.java
         ├── WriteEntryFrame.java
         ├── ViewEntriesFrame.java
         └── DiaryManager.java
---
```





## What I Learned

This project helped me understand how desktop applications are built using Java. I learned how GUI applications respond to user actions, how file storage works using Java I/O, and how to organize a project into multiple reusable classes.

I also improved my understanding of event-driven programming and gained practical experience working with Swing layouts and components.

---

## Future Improvements

- Password protection  
- File encryption  
- Search functionality  
- Edit existing entries  
- Improved UI design  

---

## Running the Project

1. Install Java JDK  
2. Open the project in Visual Studio Code or any Java IDE  
3. Run `Main.java`  
4. Start writing diary entries



## video 


https://github.com/user-attachments/assets/b9424daa-107a-4f75-adde-ddc792eae487



