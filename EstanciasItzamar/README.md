# Estancias Itzamar - Sistema Web de Gestión de Estancias y Reservas

Proyecto desarrollado en Java (Jakarta EE / Servlets + JSP) con arquitectura por capas y patrón MVC conectado a MySQL.

## Requisitos
- JDK 17 o 21
- Apache Tomcat 10.1
- MySQL / MariaDB (XAMPP)

## Instalación rápida
1. Importa `sql/estancias_itzamar.sql` en phpMyAdmin o MySQL.
2. Verifica usuario y contraseña en `src/main/java/dao/ConexionBD.java` (por defecto `root` sin contraseña).
3. Abre el proyecto en Apache NetBeans (`File -> Open Project`) y ejecútalo en Apache Tomcat 10.1.
