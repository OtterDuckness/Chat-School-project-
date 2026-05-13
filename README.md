# 📡 Java Socket Chat (Client–Server)

---

## 🇬🇧 English

### 📌 Description
This project is a **simple client-server chat application** developed in Java using **TCP sockets**.  
It was created as part of a university assignment for *Servicios y Procesos*.

The goal was to build a minimal but functional system that demonstrates:
- Communication between client and server
- Use of threads
- Basic graphical interfaces with JavaFX
- Deployment in a virtual machine (Ubuntu)

The project intentionally keeps the code **simple and beginner-level**.

---

### ⚙️ Features
- TCP socket communication (`ServerSocket`, `Socket`)
- Multiple clients using threads
- Real-time messaging
- Simple username system
- JavaFX GUI (client + server)
- Separate listening thread (avoids GUI freezing)
- Works locally and over network (Windows ↔ Ubuntu VM)

---

### 🧱 Project Structure

src/
├── Servidor.java
├── ServidorApp.java
├── Cliente.java
├── App.java
├── ClienteHandler.java
└── EscucharMensajes.java


---

### 🚀 How It Works
1. Server starts and waits for connections  
2. Client connects using IP + port  
3. Each client runs in its own thread  
4. Messages are sent using:
   - `writeUTF()`
   - `readUTF()`
5. GUI updates in real time

---

### 🧠 What We Learned
- TCP sockets in Java  
- Client-server architecture  
- Threads (`Thread`) for multiple clients  
- Preventing GUI freeze with background thread  
- Basic JavaFX GUI  
- Communication using streams  

---

### 🛠 Technologies
- Java  
- JavaFX  
- TCP sockets  
- Threads  
- VirtualBox + Ubuntu  

---

### ▶️ Run

#### Server

Run ServidorApp.java


#### Client

Run App.java


> Change `HOST` in `Cliente.java` if connecting to another machine.

---

### ⚠️ Notes
- Port: `5000`  
- TCP only  
- No database / login system  
- Simple student-level project  

---

## 🇪🇸 Español

### 📌 Descripción
Este proyecto es una **aplicación de chat cliente-servidor** desarrollada en Java usando **sockets TCP**.  
Forma parte de la asignatura *Servicios y Procesos*.

El objetivo es crear un sistema simple que demuestre:
- Comunicación cliente-servidor  
- Uso de hilos  
- Interfaz gráfica básica con JavaFX  
- Despliegue en Ubuntu  

---

### ⚙️ Funcionalidades
- Comunicación TCP (`ServerSocket`, `Socket`)
- Múltiples clientes con hilos
- Mensajes en tiempo real
- Sistema simple de usuario
- GUI con JavaFX (cliente y servidor)
- Hilo de escucha (no bloquea la interfaz)
- Funciona en red (Windows ↔ Ubuntu)

---

### 🧱 Estructura

src/
├── Servidor.java
├── ServidorApp.java
├── Cliente.java
├── App.java
├── ClienteHandler.java
└── EscucharMensajes.java


---

### 🚀 Funcionamiento
1. El servidor espera conexiones  
2. El cliente se conecta  
3. Cada cliente usa un hilo  
4. Mensajes con:
   - `writeUTF()`
   - `readUTF()`  
5. La GUI se actualiza en tiempo real  

---

### 🧠 Qué hemos aprendido
- Sockets TCP en Java  
- Arquitectura cliente-servidor  
- Uso de hilos (`Thread`)  
- Evitar bloqueo de GUI  
- JavaFX básico  
- Comunicación con streams  

---

### 🛠 Tecnologías
- Java  
- JavaFX  
- Sockets TCP  
- Hilos  
- VirtualBox + Ubuntu  

---

### ▶️ Ejecución

#### Servidor

Ejecutar ServidorApp.java


#### Cliente

Ejecutar App.java


> Cambiar `HOST` en `Cliente.java` si es necesario.

---

### ⚠️ Notas
- Puerto: `5000`  
- Solo TCP  
- Sin base de datos  
- Proyecto simple (nivel estudiante)  
