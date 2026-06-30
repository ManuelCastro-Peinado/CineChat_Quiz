# 🎬 CineChat_Quiz – Chat y Quiz Multijugador sobre Cine

-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

**CineChat_Quiz** es una aplicación Android desarrollada como **Proyecto Fin de Grado** del ciclo de **Desarrollo de Aplicaciones Multiplataforma (DAM)**.

La aplicación combina un sistema de chat por salas con un cuestionario temático sobre cine, permitiendo que varios usuarios interactúen mediante conexión a un servidor utilizando una dirección IP. Además, incorpora música de fondo para ofrecer una experiencia más inmersiva durante el uso de la aplicación.

---

# Fase 1: Planificación y Estrategia

-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

Antes de la implementación se definieron los siguientes objetivos:

- **Objetivo principal:** Desarrollar una aplicación Android que combine comunicación entre usuarios y entretenimiento mediante un quiz temático.
- **Arquitectura Cliente-Servidor:** Comunicación entre la aplicación Android y un servidor mediante peticiones HTTP utilizando una dirección IP.
- **Gestión de usuarios:** Sistema de registro, inicio de sesión y mantenimiento de sesiones.
- **Interacción social:** Creación de salas de chat para compartir mensajes entre los usuarios.
- **Experiencia multimedia:** Integración de música de fondo para mejorar la experiencia durante el uso de la aplicación.

---

# Fase 2: Diseño de la Interfaz y Experiencia de Usuario

-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

La aplicación se ha diseñado para ofrecer una navegación sencilla e intuitiva:

- Pantalla de **Login** e **Inicio de Sesión**.
- Pantalla de **Registro** de nuevos usuarios.
- Listado dinámico de salas disponibles.
- Creación de nuevas salas de chat.
- Chat en tiempo real entre los usuarios.
- Integración de un **Quiz temático sobre cine**.
- Música de fondo reproducida mediante un servicio independiente.
- Interfaz adaptada para dispositivos Android utilizando componentes Material Design.

---

# Fase 3: Ejecución Técnica

-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

- **Lenguaje principal:** Java
- **Scripts de compilación:** Groovy
- **Entorno de desarrollo:** Android Studio
- **Comunicación con servidor:** Volley (HTTP)
- **Arquitectura:** Cliente-Servidor mediante dirección IP
- **Persistencia de sesión:** SharedPreferences
- **Listados dinámicos:** RecyclerView
- **Multimedia:** MediaPlayer + MusicService
- **Interfaz:** XML + Activities + Toolbar

---

# Características del Proyecto

-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

- Sistema completo de Login y Registro de usuarios.
- Gestión de sesiones mediante SharedPreferences.
- Comunicación con un servidor utilizando una dirección IP.
- Creación de salas de chat.
- Envío y recepción de mensajes.
- Actualización dinámica de conversaciones.
- Quiz temático sobre cine.
- Música de fondo reproducida mediante MediaPlayer.
- Uso de RecyclerView y adaptadores personalizados.
- Navegación intuitiva entre pantallas.
- Diseño moderno adaptado a dispositivos Android.

---

# Tecnologías Utilizadas

-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

- Java
- Android Studio
- Groovy
- Volley
- RecyclerView
- SharedPreferences
- MediaPlayer
- Android Services
- XML
- PHP
- MySQL
- XAMPP

---

# Arquitectura del Proyecto

-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

```text
                 Aplicación Android
                        │
                        │
             Peticiones HTTP (Volley)
                        │
                        ▼
          Servidor PHP (XAMPP + Apache)
                        │
                        ▼
                 Base de Datos MySQL
                        │
                        ▼
              Respuesta al Cliente Android
```

---

# Instalación

-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

## 1. Clonar el repositorio

```bash
git clone https://github.com/ManuelCastro-Peinado/CineChat_Quiz.git
```

---

## 2. Descargar los archivos del servidor

Copiar todos los archivos **PHP** del proyecto dentro de la carpeta **htdocs** de XAMPP.

Ejemplo en Windows:

```text
C:\xampp\htdocs\CineChat_Quiz\
```

---

## 3. Instalar XAMPP

Descargar e instalar XAMPP desde:

https://www.apachefriends.org/

Una vez instalado:

- Iniciar **Apache**.
- Iniciar **MySQL**.

---

## 4. Configurar la Base de Datos

Abrir **phpMyAdmin** desde:

```text
http://localhost/phpmyadmin
```

Después:

- Crear una nueva base de datos.
- Importar el archivo **.sql** incluido en el proyecto.
- Comprobar que todas las tablas se han creado correctamente.

---

## 5. Configurar la dirección IP del servidor

Modificar la dirección IP utilizada por la aplicación Android para que apunte al equipo donde está ejecutándose XAMPP.

Ejemplo:

```java
http://192.168.1.100/CineChat_Quiz/
```

> Todos los dispositivos Android deberán estar conectados a la misma red local que el servidor para poder acceder al chat y al quiz.

---

## 6. Abrir el proyecto

Abrir el proyecto desde **Android Studio** y sincronizar Gradle.

---

## 7. Ejecutar la aplicación

Ejecutar la aplicación en un dispositivo Android o emulador compatible conectado a la misma red que el servidor.

---

# Funcionalidades Principales

-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

✔ Registro de usuarios.

✔ Inicio de sesión.

✔ Gestión de sesiones.

✔ Creación de salas de chat.

✔ Chat en tiempo real.

✔ Comunicación con servidor mediante IP.

✔ Quiz temático sobre cine.

✔ Música de fondo durante la navegación.

✔ Interfaz moderna basada en Material Design.

✔ Persistencia de datos mediante MySQL.

---

# Autor

-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

**Manuel Castro Peinado**

🎓 Proyecto Fin de Grado

Desarrollo de Aplicaciones Multiplataforma (DAM)

Curso 2025-2026
