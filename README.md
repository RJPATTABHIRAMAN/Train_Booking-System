# 🚆 Railway Ticket Booking System (Java)

A console-based **Railway Ticket Booking System** implemented in **Core Java** using OOP concepts, Collections Framework, and Queue-based seat allocation.  
This project simulates real railway booking operations including **Confirmed Tickets**, **RAC (Reservation Against Cancellation)**, and **Waiting List Management**.

---

## 📌 Features

### ✔ Book Ticket  
- Books ticket using Name, Age, Gender, Berth Preference  
- Priority for **senior citizens** and **female passengers**  
- Berth allocation: Lower, Upper, Middle  

### ✔ RAC Management  
- Passengers move to RAC if confirmed berths are full  
- Only 1 RAC slot available  

### ✔ Waiting List  
- After RAC is full, requests move to Waiting List (1 slot)

### ✔ Ticket Cancellation  
- When a confirmed ticket is cancelled  
  - RAC → Confirmed  
  - Waiting List → RAC  
- System reallocates berths automatically  

### ✔ View Options  
- View Confirmed Tickets  
- View RAC Tickets  
- View Waiting List Tickets  
- View Available Tickets  

---

## 🧠 Technologies Used

- Core Java  
- OOP  
- Collections (ArrayList, LinkedList, Queue, Optional)  
- Scanner for input  
- Stream API  

---


---

## 🚀 How It Works

### 🎟 Berth Allocation Rules
- Age > 60 → Lower berth auto-allocation  
- Female passengers → Lower berth preference  
- If preferred berth exists → assign  
- Else → assign first available berth  

### 🔄 Cancellation Process
1. Remove confirmed passenger  
2. RAC passenger → Confirmed  
3. Waiting List passenger → RAC  
4. Update available berth list  

---

## 🧪 Console Menu


## 📘 Sample Output

---

## 👨‍💻 Author

**R.J. Pattabhiraman**  
Java Developer | Spring Boot | DSA | Full Stack Developer  

⭐ If you liked this project, consider starring the repository!

---



## 🗂 Project Structure

