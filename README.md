# Kuntur: gestión de tutorías académicas

Aplicación de escritorio en Java para organizar tutorías entre estudiantes y tutores, con un administrador que gestiona materias, asignaciones, estadísticas y reportes. Proyecto académico en equipo, segundo ciclo, Instituto Superior Tecnológico del Azuay, mayo de 2025.

**Propósito:** conectar a estudiantes de zonas rurales con tutores universitarios voluntarios, para que reciban tutorías de distintas materias sin salir de su comunidad.

Página de presentación del proyecto: https://kuntur-tutorias-4hvwxh3.gamma.site/

## Capturas

| Inicio | Inicio de sesión |
|---|---|
| ![Pantalla de inicio](docs/inicio.png) | ![Inicio de sesión](docs/login.png) |

| Panel del administrador | Estadísticas |
|---|---|
| ![Panel del administrador](docs/admin.png) | ![Estadísticas](docs/estadisticas.png) |

| Estudiante: solicitar tutoría | Tutor: solicitudes |
|---|---|
| ![Solicitar tutoría](docs/solicitar-tutoria.png) | ![Solicitudes del tutor](docs/tutor-solicitudes.png) |

Reporte PDF generado por la aplicación:

![Reporte PDF](docs/reporte-pdf.png)

Todas las capturas usan la base de ejemplo con datos ficticios.

## Funciones principales

- **Tres roles** (administrador, tutor y estudiante), cada uno con su propio menú. El login usa cédula y contraseña.
- **Ciclo completo de una tutoría**: el estudiante la solicita, el tutor la acepta o la rechaza, la finaliza registrando la asistencia y el estudiante la califica (`PENDIENTE` → `ACEPTADA`/`RECHAZADA` → `FINALIZADA` → `CALIFICADO`).
- **Reglas al solicitar**: fecha al menos 2 días después, duración máxima de 2 horas y sin superponerse con otra tutoría.
- **Administración**: registro, edición y eliminación de tutores, estudiantes, materias y asignaciones (materia + tutor). No permite borrar registros que tengan tutorías o asignaciones asociadas.
- **Estadísticas y reportes**: gráficos de pastel, barras y líneas (JFreeChart) y reportes PDF (iText) de estudiantes, materias, tutores y tutorías por estado.
- **Validaciones**: cédula ecuatoriana con dígito verificador, edad, teléfono de 10 dígitos, formato de correo y contraseña de al menos 8 caracteres con letras y números. Las contraseñas se guardan con BCrypt.

## Stack y arquitectura

Java · Swing (FlatLaf) · db4o 7.2 (base de objetos en un archivo) · JFreeChart 1.0.19 · iText 5.5.12 · JCalendar 1.4 · JavaFX 13 · BCrypt (spring-security-crypto) · NetBeans/Ant

Separación por paquetes: `Interfaces_*` (ventanas Swing por rol), `controlador` (clases `*CRUD`, reportes y gráficos) y `modelo` (entidades y validaciones).

```mermaid
flowchart LR
    U[Administrador / Tutor / Estudiante] --> V[Ventanas Swing por rol]
    V --> C[Controladores CRUD]
    C --> DB[(db4o<br/>data/kuntur.yap)]
    C --> R[Reportes PDF<br/>iText]
    C --> G[Gráficos<br/>JFreeChart]
```

## Cómo ejecutarlo

### Requisitos
- Windows (el SDK de JavaFX configurado es el de Windows).
- JDK 13 o superior (probado con JDK 21).
- NetBeans con soporte para proyectos Ant.

### Pasos
1. **JavaFX 13** (lo usa la pantalla de inicio del estudiante): descarga el [JavaFX SDK 13 para Windows x64](https://download2.gluonhq.com/openjfx/13/openjfx-13_windows-x64_bin-sdk.zip) y descomprímelo para que quede esta ruta:
   ```
   Librerias/openjfx-13_windows-x64_bin-sdk/javafx-sdk-13/lib/
   ```
   El resto de librerías ya está en `Librerias/`.
2. **Configuración**: copia `Kuntur/config.example.properties` como `Kuntur/config.properties` (no se sube a git) y completa los valores:
   ```properties
   # Código que pide el formulario de registro de administradores
   KUNTUR_CODIGO_ADMIN=cambia_este_codigo
   # Archivo de la base de datos (relativo a la carpeta Kuntur/)
   DB_PATH=data/kuntur.yap
   # Opcional: carpeta de los reportes PDF (por defecto <carpeta del usuario>/Kuntur/Reportes)
   # REPORTES_DIR=C:/Users/tu_usuario/Documents/Kuntur/Reportes
   ```
3. **Base de ejemplo**: abre el proyecto `Kuntur/` en NetBeans, compílalo y ejecuta la clase `datos.GenerarDatosEjemplo` (clic derecho → *Run File*). También por consola, desde `Kuntur/`:
   ```bash
   java -cp "build/classes;../Librerias/*" datos.GenerarDatosEjemplo
   ```
   Crea `data/kuntur.yap` con datos ficticios: nombres inventados, correos `@ejemplo.com`, celular `0990000000` y cédulas con provincia 99, que no existe pero pasa la validación de la app. Con `--reemplazar` vuelve a crearla.
4. **Ejecutar**: corre el proyecto en NetBeans (clase principal `main.main`).

### Usuarios de prueba

| Rol | Cédula | Contraseña |
|---|---|---|
| Administrador | 9900000010 | Admin2025 |
| Tutor | 9900000028 | Tutor2025 |
| Estudiante | 9900000036 | Estudiante2025 |

### Base de datos existente con contraseñas en texto plano (opcional)
Una base creada con la versión anterior guarda las contraseñas sin hash. Se convierten solas cuando cada usuario inicia sesión, o todas de una vez con:
```bash
java -cp "build/classes;../Librerias/*" datos.MigrarContrasenas
```

## Mi rol en el proyecto original (mayo de 2025)

Fui Scrum Master y desarrollador en un equipo de 3 personas.

## Revisión posterior (diciembre de 2026)

Después de la entrega revisé el proyecto por mi cuenta para dejarlo publicable:

- **Configuración externa**: el código de registro de administradores, la ruta de la base y la carpeta de reportes se leen de `config.properties` o de variables de entorno.
- **Base de ejemplo con datos ficticios**: generador incluido en el repositorio. La base real del proyecto no se publica.
- **Corrección de fallos**: búsqueda de tutorías por ID e IDs únicos, pantalla de inicio del estudiante, reportes PDF que dependían de OneDrive, porcentajes de los gráficos y textos de la interfaz.
- **Contraseñas con BCrypt**, con migración de las existentes.
- **Limpieza**: librerías sin uso, rutas de equipos personales y ortografía.

## Estado del proyecto y próximos pasos

Proyecto académico terminado en mayo de 2025. Se probó con usuarios de prueba.

Próximos pasos:
- Guardar las relaciones por identificador en lugar de por nombre (hoy una asignación guarda el nombre de la materia y del tutor).
- Sacar el acceso a la base de las ventanas y dejarlo solo en los controladores.
- Añadir pruebas unitarias (JUnit) para validaciones, tutorías y contraseñas.
- Migrar de Ant a Maven para manejar las dependencias.
