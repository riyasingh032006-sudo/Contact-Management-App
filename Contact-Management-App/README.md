# 📱 Contact Management Application

A robust, object-oriented Java console application built as part of my **College Summer Internship Program**. This tool allows users to manage personal contacts efficiently with automatic local file persistence.

## 🌟 Features
- **Add New Contacts:** Dynamically save names, phone numbers, and emails.
- **Search Functionality:** Case-insensitive searching to quickly retrieve specific contact cards.
- **File Persistence:** Automatically saves details to a local `contacts.txt` file so data is preserved when the program closes.
- **Input Validation:** Prevents application crashes from empty inputs or incorrect formatting.

## 📂 Project Structure
- `Contact.java` - The data model defining attributes for an individual contact.
- `ContactBook.java` - The logical engine managing storage array lists and file I/O operations.
- `ContactApp.java` - The central user interface loop utilizing a CLI console menu.

## 🛠️ How to Run
1. Open the project folder in your terminal or IDE.
2. Compile the files:  
   `javac Contact.java ContactBook.java ContactApp.java`
3. Run the application:  
   `java ContactApp`