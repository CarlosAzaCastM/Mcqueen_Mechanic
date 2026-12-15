<p align="center"><img src="docs/logo.svg" alt="Mcqueen_Mechanic" width="120"></p>

# Mcqueen_Mechanic

Aplicación de escritorio en Java (Swing) para gestionar las citas de un taller mecánico: registro e inicio de sesión, agenda de servicios y cola de turnos respaldada en PostgreSQL.

![Java](https://img.shields.io/badge/Java_22-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=flat-square&logo=postgresql&logoColor=white)

## Características principales

- Inicio de sesión y registro de usuarios (`InicioSesion.java`, `Registro.java`), con menú principal tras autenticarse (`Menu.java`).
- Agendar servicios/citas del taller (`AgendarServicio.java`) y ver el contexto del servicio (`ContextoServicio.java`).
- Cola de turnos de citas (`ColaFrame.java`): carga las citas desde la base de datos ordenadas por fecha, las encola con una estructura `Queue` (FIFO) y las muestra resaltando la cita del usuario actual.
- Modificación de registros (`Modificar.java`).
- Conexión a PostgreSQL vía JDBC (`Conexion.java`, driver `org.postgresql:postgresql` en el `pom.xml`) sobre tablas como `appointments` y `vehicles`.
- Interfaz de escritorio Swing con formularios de NetBeans (`.form` + AbsoluteLayout) y selector de fecha JCalendar.

## Tech Stack

- **Frontend (escritorio):** Java Swing con formularios de NetBeans, AbsoluteLayout y JCalendar (`com.toedter:jcalendar`).
- **Backend / lógica:** Java 22 (`maven.compiler.release` en `pom.xml`), clase principal `com.mycompany.mcqueenmechanic.McqueenMechanic`.
- **Base de datos:** PostgreSQL mediante JDBC.
- **Build:** Maven (`pom.xml`, empaquetado `jar`).

## Instalación y uso

Requisitos: JDK 22, Maven y una base de datos PostgreSQL accesible con las tablas que usa la aplicación; ajusta los parámetros de conexión en `Conexion.java` a tu entorno local antes de ejecutar.

```bash
git clone https://github.com/CarlosAzaCastM/Mcqueen_Mechanic.git
cd Mcqueen_Mechanic
mvn compile
mvn exec:java
```

La clase principal configurada en el `pom.xml` es `com.mycompany.mcqueenmechanic.McqueenMechanic`, que abre la ventana de inicio de sesión. También puede abrirse como proyecto Maven en NetBeans.
