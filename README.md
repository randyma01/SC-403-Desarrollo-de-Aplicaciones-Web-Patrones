# 🛒 TechShop — Portafolio Web (SC-403)

> **Tienda Virtual Full Stack desarrollada semana a semana con Spring Boot, Thymeleaf, Spring Security, JPA/MySQL y Firebase Storage**  
> Portafolio oficial de prácticas del curso **[SC-403] Desarrollo de Aplicaciones Web y Patrones (DAWP)** — Universidad Fidélitas.

[![Live Demo](https://img.shields.io/badge/Render-App%20Desplegada-46E3B7?style=for-the-badge&logo=render&logoColor=black)](https://tienda-gb0a.onrender.com)
[![GitHub Repo](https://img.shields.io/badge/GitHub-Repositorio-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/randyma01/SC-403-Desarrollo-de-Aplicaciones-Web-Patrones)
[![Database Aiven](https://img.shields.io/badge/Aiven.io-MySQL%20Cloud-FF3554?style=for-the-badge&logo=mysql&logoColor=white)](https://aiven.io)
[![Firebase Storage](https://img.shields.io/badge/Firebase-Storage-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)](https://firebase.google.com)

🌐 **Aplicación en vivo (Render):** [https://tienda-gb0a.onrender.com](https://tienda-gb0a.onrender.com)  
📦 **Repositorio oficial (GitHub):** [https://github.com/randyma01/SC-403-Desarrollo-de-Aplicaciones-Web-Patrones](https://github.com/randyma01/SC-403-Desarrollo-de-Aplicaciones-Web-Patrones)

---

## 📌 Tabla de Contenidos
1. [Descripción del Proyecto](#-descripción-del-proyecto)
2. [Despliegue en Producción y Evidencia](#-despliegue-en-producción-y-evidencia)
3. [Autor e Información Académica](#-autor-e-información-académica)
4. [Características Principales](#-características-principales)
5. [Bitácora de Desarrollo Semanal (Semanas 1–12)](#-bitácora-de-desarrollo-semanal-semanas-112)
6. [Arquitectura del Sistema](#-arquitectura-del-sistema)
7. [Stack Tecnológico](#-stack-tecnológico)
8. [Estructura del Repositorio](#-estructura-del-repositorio)
9. [Requisitos Previos](#-requisitos-previos)
10. [Instalación y Puesta en Marcha](#-instalación-y-puesta-en-marcha)
11. [Configuración, Secretos y Despliegue en Render](#-configuración-secretos-y-despliegue-en-render)
12. [Documentación y Entregables](#-documentación-y-entregables)
13. [Licencia y Contexto Académico](#-licencia-y-contexto-académico)

---

## 📖 Descripción del Proyecto

**TechShop** es una aplicación web transaccional de comercio electrónico desarrollada de forma incremental a lo largo del cuatrimestre para el curso **SC-403 Desarrollo de Aplicaciones Web y Patrones**. Integra patrones empresariales modernos del ecosistema **Spring Boot 4** sobre una arquitectura en capas (**MVC**):

* Permite a los **clientes y usuarios registrados** (`ROLE_USER`) explorar el catálogo de productos tecnológicos, filtrar por categoría (`@OneToMany` / `@ManyToOne`), cambiar el idioma de la interfaz en tiempo real (Español, Inglés, Francés y Portugués), registrarse con activación por correo electrónico, gestionar su carrito de compras y facturar pedidos.
* Proporciona a los **vendedores y administradores** (`ROLE_VENDEDOR`, `ROLE_ADMIN`) módulos completos de mantenimiento (CRUD) de **Categorías**, **Productos** (con carga de imágenes a **Firebase Storage**), **Usuarios**, así como un módulo de **Consultas Avanzadas** (Derivadas, JPQL y SQL Nativo) protegidos dinámicamente desde base de datos con **Spring Security**.

---

## 🌐 Despliegue en Producción y Evidencia

El sistema se encuentra configurado para desplegarse en **Render** conectado al repositorio de **GitHub** mediante un contenedor **Docker** multi-etapa ([`InitializrSpringbootProject/Dockerfile`](InitializrSpringbootProject/Dockerfile)), consumiendo una base de datos **MySQL** gestionada en **Aiven.io** y almacenamiento de archivos en **Google Firebase Storage**.

* **URL de la aplicación desplegada:** [https://tienda-gb0a.onrender.com](https://tienda-gb0a.onrender.com)
* **Base de datos en la nube:** MySQL en [Aiven.io](https://aiven.io) (`techshop`, esquema administrado por [`creaTablas.sql`](InitializrSpringbootProject/src/main/resources/creaTablas.sql))
* **Repositorio oficial:** [randyma01/SC-403-Desarrollo-de-Aplicaciones-Web-Patrones](https://github.com/randyma01/SC-403-Desarrollo-de-Aplicaciones-Web-Patrones)

### Evidencia Visual de los Módulos Principales

| Módulo / Vista | Captura de la Aplicación en Ejecución |
| :--- | :---: |
| **1. Inicio y Catálogo de Productos**<br/>Exploración pública del catálogo con pestañas dinámicas por categoría (`@OneToMany`), precios formateados, control de existencias, selector multi-idioma (`ES/EN/FR/PT`) y botón de agregado al carrito. | ![Inicio y Catálogo](docs/evidence/01_inicio_catalogo.png) |
| **2. Inicio de Sesión (`Spring Security`)**<br/>Autenticación basada en base de datos (`UsuarioDetailsService` + `BCrypt`), manejo de sesión con foto de perfil y enlaces a registro y recuperación de contraseña. | ![Login Spring Security](docs/evidence/02_login.png) |
| **3. Gestión de Categorías (CRUD + Firebase)**<br/>Listado de categorías con previsualización de imágenes almacenadas en Firebase Storage, estado activo/inactivo, totalizador y operaciones de creación, edición y eliminación. | ![CRUD Categorías](docs/evidence/03_categorias_crud.png) |
| **4. Gestión de Productos (CRUD + `@ManyToOne`)**<br/>Mantenimiento completo de productos vinculados a su categoría, validación con Jakarta Bean Validation, control de inventario y carga de imágenes. | ![CRUD Productos](docs/evidence/04_productos_crud.png) |
| **5. Consultas Avanzadas (Derivadas, JPQL y SQL)**<br/>Comparativa funcional de los tres mecanismos de consulta de Spring Data JPA filtrando productos por rango de precios (`precioInf` – `precioSup`). | ![Consultas Avanzadas](docs/evidence/05_consultas_avanzadas.png) |
| **6. Gestión de Usuarios y Roles**<br/>Panel administrativo para gestionar cuentas de usuario, fotografías de perfil, asignación automática de roles (`ADMIN`, `VENDEDOR`, `USER`) y estado de activación. | ![Gestión de Usuarios](docs/evidence/06_usuarios_gestion.png) |
| **7. Registro de Usuario y Activación SMTP**<br/>Formulario de auto-registro con envío de correo de activación mediante `JavaMailSender` (Gmail SMTP) y recuperación de cuenta. | ![Registro de Usuario](docs/evidence/07_registro_nuevo.png) |
| **8. Carrito de Compras y Facturación**<br/>Carrito en sesión HTTP con cálculo de subtotales, actualización de cantidades, eliminación de ítems y generación transaccional de `Factura` y `Venta`. | ![Carrito de Compras](docs/evidence/08_carrito_compras.png) |

---

## 👤 Autor e Información Académica

| Campo | Detalle |
| :--- | :--- |
| **Estudiante** | **Randy Alejandro Martínez Sandí** (`randyma01`) |
| **Curso** | `[SC-403]` Desarrollo de Aplicaciones Web y Patrones |
| **Institución** | Universidad Fidélitas |
| **Tipo de Proyecto** | Portafolio Individual de Prácticas Semanales (Valor 10%) |

---

## 🚀 Características Principales

* **Arquitectura MVC en Capas**: Separación estricta en `controller`, `service`, `repository` y `domain` con inyección de dependencias por constructor.
* **Catálogo y Asociaciones JPA**: Relación bidireccional `@OneToMany` / `@ManyToOne` entre `Categoria` y `Producto`, reflejada en pestañas de filtrado y tarjetas interactivas.
* **Consultas Avanzadas con Spring Data JPA**: Implementación de consultas derivadas (`findByPrecioBetweenOrderByPrecioAsc`), consultas `JPQL` (`@Query`) y consultas `SQL` nativas (`nativeQuery = true`).
* **Seguridad Dinámica desde Base de Datos**: `SecurityConfig` carga las reglas de autorización directamente desde la tabla `ruta` y autentica usuarios contra MySQL con `UsuarioDetailsService` y contraseñas cifradas con `BCryptPasswordEncoder`.
* **Registro y Activación por Correo Electrónico**: Flujo completo de registro (`/registro/nuevo`), envío de correo HTML con enlace de activación vía `JavaMailSender` y recuperación de contraseña (`/registro/recordar`).
* **Carrito de Compras y Facturación Transaccional**: Gestión de ítems en `HttpSession` (`CarritoService`), validación de stock disponible, actualización de inventario y persistencia atómica de `Factura` y líneas de `Venta`.
* **Almacenamiento de Imágenes en la Nube**: Integración con **Google Firebase Storage** (`FirebaseStorageService`) para subir y servir fotografías de categorías, productos y usuarios.
* **Internacionalización (i18n)**: Soporte completo para **4 idiomas** (`es`, `en`, `fr`, `pt`) mediante `SessionLocaleResolver`, `LocaleChangeInterceptor` y archivos `messages*.properties`.
* **Diseño Responsivo y Reutilizable**: Fragmentos modulares de Thymeleaf con Bootstrap 5.3.3 y Font Awesome 6.5.2 integrados vía WebJars.

---

## 🗓 Bitácora de Desarrollo Semanal (Semanas 1–12)

El repositorio registra el avance progresivo semana a semana con un total de **12 commits** documentados:

| Semana | Fecha | Commit | Tema / Entregable Implementado |
| :---: | :---: | :---: | :--- |
| **Semana 1** | 2026-09-12 | `55d0863` | Creación del repositorio, instalación de herramientas, proyecto base Spring Boot, HTML/CSS estático y `Dockerfile`. |
| **Semana 2** | 2026-09-20 | `dbdd887` | Integración de Bootstrap 5, Font Awesome vía WebJars, fragmentos Thymeleaf e internacionalización (`es`, `en`, `fr`, `pt`). |
| **Semana 3** | 2026-09-26 | `b46717e` | Modelado de base de datos (`creaTablas.sql`), conexión MySQL/JPA y arquitectura MVC inicial (`Categoria`). |
| **Semana 4** | 2026-10-06 | `0b212bb` | CRUD completo de Categorías, manejo de errores/toasts e integración con **Firebase Storage**. |
| **Semana 5** | 2026-10-13 | `27421ba` | CRUD completo de Productos y migración de la base de datos MySQL a la nube en **Aiven.io**. |
| **Semana 6** | 2026-10-18 | `2275cb0` | Asociación `@ManyToOne` entre `Producto` y `Categoria` con selector dinámico en formularios. |
| **Semana 7** | 2026-10-26 | `6a2c018` | Asociación `@OneToMany` en `Categoria`, `IndexController` y catálogo público con pestañas y tarjetas. |
| **Semana 8** | 2026-11-02 | `5b07ebd` | Módulo de Consultas (`ConsultaController`): Consultas Derivadas, JPQL y SQL Nativo por rango de precios. |
| **Semana 9** | 2026-11-08 | `9278f51` | Introducción a **Spring Security**: formulario de login personalizado, control de acceso y página `403`. |
| **Semana 10** | 2026-11-15 | `3ae601e` | Seguridad persistente con Base de Datos (`Usuario`, `Rol`, `Ruta`, `UsuarioDetailsService` y `BCrypt`). |
| **Semana 11** | 2026-11-26 | `c6c58d7` | CRUD de Usuarios, auto-registro, activación de cuentas y recuperación de contraseña vía SMTP (`JavaMailSender`). |
| **Semana 12** | 2026-11-30 | `cfd43f9` | Carrito de Compras en sesión (`Item`, `CarritoService`), facturación transaccional (`Factura`, `Venta`) y vista de factura. |

---

## 🏗 Arquitectura del Sistema

La aplicación sigue una arquitectura en capas basada en el patrón **MVC** sobre **Spring Boot 4**, empaquetada en un contenedor **Docker** desplegado desde **GitHub** hacia **Render**, con persistencia en **MySQL (Aiven.io)**, almacenamiento de archivos en **Firebase Storage** y envío de correos vía **Gmail SMTP**:

```mermaid
flowchart TD
    Client["🌐 Navegador Web / Cliente<br/>HTTPS + Bootstrap 5.3 + Thymeleaf (i18n)"]

    subgraph Delivery [" CI/CD y Contenedor "]
        direction LR
        GitHub["🐙 GitHub Repo<br/>randyma01/SC-403-Desarrollo-de-Aplicaciones-Web-Patrones"] -->|Deploy automático desde main| RenderBuild["🐳 Render Docker Build<br/>Dockerfile - Maven + JRE 21 Alpine"]
    end

    subgraph Render [" Render Web Service - Spring Boot 4 MVC "]
        direction TB
        Security["🔐 Spring Security<br/>SecurityConfig + Rutas BD + BCrypt"]
        Controller["🎮 Controladores MVC<br/>Index, Categoria, Producto, Consulta, Usuario, Registro, Carrito"]
        Service["⚙️ Capa de Servicios<br/>Negocio, CarritoService, FacturaService, CorreoService, FirebaseStorage"]
        Repository["🗄️ Repositorios Spring Data JPA<br/>7 interfaces + Hibernate ORM"]
        Security --> Controller --> Service --> Repository
    end

    subgraph Cloud [" Servicios Cloud y Secretos "]
        direction TB
        DB[("🐬 MySQL 8.x en Aiven.io<br/>Base de datos techshop")]
        Storage["☁️ Firebase Storage<br/>Google Cloud Storage SDK"]
        Mail["✉️ Gmail SMTP<br/>JavaMailSender (Activación/Recordar)"]
        Secrets["🔑 Render Environment & Secret Files<br/>SPRING_MAIL_* y /etc/secrets/*.json"]
    end

    Client <-->|HTTP/HTTPS| Security
    RenderBuild -.->|Ejecuta app.jar| Render
    Secrets -.->|Inyecta configuración| Render
    Repository <-->|JDBC / HikariCP| DB
    Service <-->|Subida y URLs firmadas| Storage
    Service -->|Envío de correos| Mail

    style Client fill:#e1f5fe,stroke:#0288d1,stroke-width:2px,color:#01579b
    style Delivery fill:#fff8e1,stroke:#f9a825,stroke-width:2px,color:#5d4037
    style Render fill:#f3e5f5,stroke:#7b1fa2,stroke-width:2px,color:#4a148c
    style Cloud fill:#e8f5e9,stroke:#388e3c,stroke-width:2px,color:#1b5e20
    style Security fill:#ffffff,stroke:#ab47bc,stroke-width:1px
    style Controller fill:#ffffff,stroke:#ab47bc,stroke-width:1px
    style Service fill:#ffffff,stroke:#ab47bc,stroke-width:1px
    style Repository fill:#ffffff,stroke:#ab47bc,stroke-width:1px
    style DB fill:#ffffff,stroke:#4caf50,stroke-width:1px
    style Storage fill:#ffffff,stroke:#4caf50,stroke-width:1px
    style Mail fill:#ffffff,stroke:#4caf50,stroke-width:1px
    style Secrets fill:#ffffff,stroke:#4caf50,stroke-width:1px
```

---

## 💻 Stack Tecnológico

| Componente | Tecnología | Descripción |
| :--- | :--- | :--- |
| **Lenguaje** | Java 17 / 21 | Compilación con `java.version 17` y runtime JRE 21 Alpine en contenedor |
| **Framework** | Spring Boot 4.1.1 | Núcleo web MVC, validación, perfiles e inyección de dependencias |
| **Seguridad** | Spring Security + BCrypt | Autenticación por formulario, roles dinámicos en BD y control de sesión |
| **Motor de Vistas** | Thymeleaf + `springsecurity6` | Plantillas HTML del lado del servidor, fragmentos e i18n (`ES`/`EN`/`FR`/`PT`) |
| **Frontend / UI** | Bootstrap 5.3.3 + Font Awesome 6.5.2 | Integrados vía WebJars junto con jQuery 3.7.1 y Popper.js 2.11.7 |
| **Persistencia** | Spring Data JPA / Hibernate 7 | Mapeo objeto-relacional, relaciones JPA y consultas derivadas/JPQL/SQL |
| **Base de Datos** | MySQL en Aiven.io | Base de datos relacional alojada en la nube (`techshop`) |
| **Almacenamiento** | Google Firebase Storage (`firebase-admin`) | Subida de imágenes de categorías, productos y usuarios |
| **Correo Electrónico** | Spring Boot Mail (`JavaMailSender`) | Envío de correos de activación y recuperación vía Gmail SMTP |
| **Contenedorización** | Docker (Multi-stage Alpine) | Construcción reproducible con Maven 3.9.6 + Eclipse Temurin 21 |
| **Despliegue Cloud** | Render | Web Service conectado al repositorio GitHub |

---

## 📁 Estructura del Repositorio

```text
SC-403-Desarrollo-de-Aplicaciones-Web-Patrones/
├── InitializrSpringbootProject/                 # Proyecto Spring Boot Maven
│   ├── Dockerfile                               # Imagen multi-etapa para despliegue en Render
│   ├── pom.xml                                  # Dependencias Maven y empaquetado target/app.jar
│   └── src/main/
│       ├── java/com/tienda/
│       │   ├── ProjectConfig.java               # i18n, vistas estáticas y resolver de plantillas
│       │   ├── SecurityConfig.java              # Reglas dinámicas desde BD, login/logout y BCrypt
│       │   ├── StorageConfig.java               # Cliente Firebase Storage (/etc/secrets o classpath)
│       │   ├── TiendaApplication.java           # Clase principal Spring Boot
│       │   ├── controller/                      # 8 controladores MVC (Index, Categoria, Producto, Consulta, Usuario, Registro, Carrito, Error)
│       │   ├── domain/                          # 9 entidades/modelos (Categoria, Producto, Usuario, Rol, Ruta, Factura, Venta, Item, EstadoFactura)
│       │   ├── repository/                      # 7 repositorios Spring Data JPA
│       │   └── service/                         # 10 servicios de negocio, seguridad, correo y Firebase Storage
│       └── resources/
│           ├── firebase/                        # Credenciales JSON de Firebase (ignorado por Git)
│           ├── static/                          # CSS, JS (rutinas.js), imágenes, audios, videos y favicons
│           ├── templates/                       # Vistas y fragmentos Thymeleaf por módulo
│           │   ├── carrito/                     # Listado, modificación y vista de factura
│           │   ├── categoria/                   # CRUD de categorías
│           │   ├── consultas/                   # Tabs, tarjetas y formularios de consultas
│           │   ├── general/                     # Layout común (head, header, footer, toasts)
│           │   ├── producto/                    # CRUD de productos
│           │   ├── registro/                    # Nuevo usuario, activación, recordar y salida
│           │   └── usuario/                     # Administración de usuarios
│           ├── application.properties           # Configuración general y variables de entorno
│           ├── application-dev.properties       # Credenciales locales (ignorado por Git)
│           ├── creaTablas.sql                   # Script SQL de esquema, roles, rutas y datos iniciales
│           └── messages*.properties             # Textos internacionalizados (ES, EN, FR, PT)
├── docs/
│   ├── evidence/                                # Capturas de la aplicación y del historial de commits
│   └── portfolio/                               # Documento entregable del Portafolio en PDF
├── .gitignore                                   # Exclusiones de secretos (Firebase JSON y application-dev)
└── README.md                                    # Documentación general del portafolio
```

---

## ⚙️ Requisitos Previos

Para ejecutar el proyecto localmente:
* **JDK 17** o superior instalado y configurado.
* **Apache NetBeans IDE** (recomendado en el curso) u otro IDE compatible con Maven.
* Acceso a internet para descargar dependencias Maven y conectarse a **Aiven.io** / **Firebase Storage** (o una instancia local de MySQL 8 ejecutando `creaTablas.sql`).
* *(Opcional)* **Docker** si deseas construir y probar el contenedor localmente.

---

## 🛠 Instalación y Puesta en Marcha

1. **Clonar el repositorio**:
   ```bash
   git clone https://github.com/randyma01/SC-403-Desarrollo-de-Aplicaciones-Web-Patrones.git
   cd SC-403-Desarrollo-de-Aplicaciones-Web-Patrones
   ```

2. **Configurar secretos locales** *(solo la primera vez)*:
   * Coloca el archivo JSON de cuenta de servicio de Firebase en `InitializrSpringbootProject/src/main/resources/firebase/` (ignorado por `.gitignore`).
   * Crea `InitializrSpringbootProject/src/main/resources/application-dev.properties` (ignorado por `.gitignore`) con tus credenciales SMTP de Gmail:
     ```properties
     spring.mail.username=tu_correo@gmail.com
     spring.mail.password=tu_clave_de_aplicacion_de_16_digitos
     ```

3. **Inicializar la base de datos** *(si utilizas MySQL local)*:
   * Ejecuta [`InitializrSpringbootProject/src/main/resources/creaTablas.sql`](InitializrSpringbootProject/src/main/resources/creaTablas.sql) en MySQL Workbench para crear el esquema `techshop`, las tablas, roles, rutas de seguridad y usuarios de prueba (`juan`, `rebeca`, `pedro`).

4. **Compilar y ejecutar en NetBeans (o terminal)**:
   * En **NetBeans**: *File → Open Project* → seleccionar `InitializrSpringbootProject` → **Clean and Build** → **Run**.
   * En **terminal**:
     ```bash
     cd InitializrSpringbootProject
     mvn clean package -DskipTests
     java -jar target/app.jar
     ```
   * Abre en el navegador `http://localhost` (puerto `80` por defecto, o `--server.port=8080`).

---

## 🔒 Configuración, Secretos y Despliegue en Render

Por seguridad, las credenciales sensibles **no se versionan en GitHub** (`firebase/*.json` y `application-dev.properties` están excluidos en `.gitignore`).

### Cómo funciona la configuración
* [`application.properties`](InitializrSpringbootProject/src/main/resources/application.properties) utiliza el perfil `dev` en local y lee `${SPRING_MAIL_USERNAME:}` y `${SPRING_MAIL_PASSWORD:}` desde variables de entorno en producción.
* [`StorageConfig.java`](InitializrSpringbootProject/src/main/java/com/tienda/StorageConfig.java) busca primero el JSON de Firebase en `/etc/secrets/<firebase.json.file>` (ruta estándar de **Render Secret Files**) y, si no existe, recurre al `classpath` local.

### Parámetros de despliegue en Render (`Web Service`)
* **Repository:** `https://github.com/randyma01/SC-403-Desarrollo-de-Aplicaciones-Web-Patrones`
* **Runtime:** `Docker`
* **Root Directory:** `InitializrSpringbootProject`
* **Environment Variables** (*Dashboard → Environment*):
  * `SPRING_MAIL_USERNAME` = `<tu-correo@gmail.com>`
  * `SPRING_MAIL_PASSWORD` = `<app-password-16-caracteres>`
* **Secret Files** (*Dashboard → Environment → Secret Files*):
  * Subir el JSON de credenciales de Firebase con el mismo nombre configurado en `firebase.json.file` (Render lo monta en `/etc/secrets/`).

---

## 📚 Documentación y Entregables

* **Evidencia de la Aplicación y Commits**: Capturas organizadas en [`docs/evidence/`](docs/evidence/).
* **Portafolio Entregable (PDF)**: Documento formal con el registro de commits semanales y evidencias del curso en [`docs/portfolio/`](docs/portfolio/).
* **Script SQL (MySQL / Aiven)**: [`InitializrSpringbootProject/src/main/resources/creaTablas.sql`](InitializrSpringbootProject/src/main/resources/creaTablas.sql).

---

## 📄 Licencia y Contexto Académico

Proyecto desarrollado con fines estrictamente académicos para la carrera de Ingeniería en Sistemas de Computación en la **Universidad Fidélitas**, curso **SC-403 Desarrollo de Aplicaciones Web y Patrones**.  
Autor: **Randy Alejandro Martínez Sandí** © 2026.
