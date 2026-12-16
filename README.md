# 🏡 FernanBnb — Gestión de Alojamientos y Reservas 🏡
Práctica obligatoria del Tema 3 (Programación Orientada a Objetos en Java) para **1º DAM**.

---

## 📑 Índice

- [INTRODUCCIÓN](#-introducción-)
- [ESTRUCTURA DEL PROYECTO](#-estructura-del-proyecto-)
- [REQUISITOS MÍNIMOS](#-requisitos-mínimos-)
- [DESCARGA Y EJECUCIÓN DESDE GITHUB](#-descarga-y-ejecución-desde-github-)
  - [Opción 1: Descargar como archivo ZIP (Recomendada)](#opción-1-descargar-como-archivo-zip-recomendada)
  - [Opción 2: Clonar el repositorio con Git](#opción-2-clonar-el-repositorio-con-git)
  - [Ejecución alternativa desde terminal (CMD)](#ejecución-alternativa-desde-terminal-cmd)
- [MANUAL DE USUARIO](#-manual-de-usuario-)
  - [MENÚ PRINCIPAL](#menú-principal)
  - [PERFIL DE USUARIO (HUÉSPED)](#perfil-de-usuario-huésped)
  - [PERFIL DE PROPIETARIO](#perfil-de-propietario)
  - [PERFIL DE ADMINISTRADOR](#perfil-de-administrador)
  - [GESTIÓN DE RESERVAS Y DISPONIBILIDAD](#gestión-de-reservas-y-disponibilidad)
- [DOCUMENTACIÓN Y DIAGRAMA UML](#-documentación-y-diagrama-uml-)
- [COLABORADORES](#-colaboradores-)

---

## INTRODUCCIÓN 📖
**FernanBnb** es una aplicación de consola desarrollada en Java mediante Programación Orientada a Objetos (POO) como práctica obligatoria del Tema 3 en **1º DAM**. El software simula una plataforma de alquiler vacacional que conecta a **Propietarios** de viviendas con **Usuarios** (huéspedes) que desean realizar reservas.

El sistema permite registrar perfiles, gestionar viviendas, comprobar disponibilidad sin solapamiento de fechas, establecer periodos de no disponibilidad y administrar las reservas activas de cada cuenta.

> [!NOTE]
> **Reglas principales del modelo de negocio:**
> * Cada **Propietario** puede registrar y administrar **1 vivienda** (`Vivienda`).
> * Cada **Usuario** puede mantener hasta **2 reservas activas** de forma simultánea (`reserva1` y `reserva2`).
> * Cada **Vivienda** puede almacenar hasta **2 reservas o bloqueos de disponibilidad** simultáneos sin solapamiento de fechas.
> * Toda la gestión de fechas de entrada, salida y creación de reserva está implementada con `java.time.LocalDate`.

---

## ESTRUCTURA DEL PROYECTO 🗂️
El repositorio está organizado siguiendo una arquitectura modular por paquetes:

```text
practicaObligatoriaTema3/
├── docs/
│   └── UML_DIAGRAMA_DE_CLASES_PRACTICA3.docx.pdf   # Diagrama de clases UML del paquete modelos
├── ejecutable/
│   ├── practicaObligatoriaTema3.bat              # Script lanzador para Windows
│   └── practicaObligatoriaTema3.jar              # Empaquetado ejecutable de Java
├── src/
│   ├── menus/
│   │   └── Menus.java                            # Plantillas y menús de consola
│   ├── modelos/
│   │   ├── Propietario.java                      # Lógica y atributos del propietario
│   │   ├── Reserva.java                          # Lógica de reservas, precios y solapamientos
│   │   ├── Usuario.java                          # Lógica y atributos del usuario huésped
│   │   └── Vivienda.java                         # Lógica y atributos del alojamiento
│   ├── utils/
│   │   ├── Utils.java                            # Utilidades generales de entrada/salida
│   │   └── Validaciones.java                     # Validaciones de correo, teléfono, fechas y datos
│   └── view/
│       └── Main.java                             # Punto de entrada de la aplicación y flujo principal
└── .gitignore
```

---

## REQUISITOS MÍNIMOS 💻
Para poder ejecutar el programa en tu equipo es necesario disponer de:
- **Sistema Operativo:** Windows 10 / Windows 11 (para el lanzador `.bat`) o cualquier sistema con soporte Java (para el `.jar`).
- **Java Runtime Environment / JDK:** **Java 25** (o compatible con el bytecode compilado).

> [!WARNING]
> Si no tienes Java instalado o no está configurado en la variable de entorno `PATH` del sistema, al abrir el `.bat` aparecerá el error `"java" no se reconoce como un comando interno o externo`. Asegúrate de tener Java instalado antes de ejecutarlo.

Para comprobar si tienes Java instalado y qué versión estás usando:
1. Abre la consola del **Símbolo del sistema (CMD)** buscándola en el menú Inicio de Windows.
2. Escribe el siguiente comando y pulsa **Enter**:
   ```cmd
   java -version
   ```
3. Verifica que se muestra la versión de Java instalada en tu equipo.

---

## DESCARGA Y EJECUCIÓN DESDE GITHUB 🚀

### Opción 1: Descargar como archivo ZIP (Recomendada)
Esta es la forma más rápida de probar el programa sin necesidad de tener Git instalado:

1. **Accede al repositorio en GitHub:** Abre la página principal de `practicaObligatoriaTema3` y asegúrate de estar en la rama **`master`**.
2. **Descarga el proyecto comprimido:** Haz clic en el botón verde **`<> Code`** (arriba a la derecha del listado de archivos) y selecciona **`Download ZIP`**.
3. **Descomprime la carpeta:**
   - Ve a tu carpeta de **Descargas** y localiza el archivo `practicaObligatoriaTema3-master.zip`.
   - Haz clic derecho sobre él y selecciona **`Extraer todo...`** (o usa WinRAR / 7-Zip).
   > [!IMPORTANT]
   > Es imprescindible **extraer el archivo ZIP antes de ejecutar el programa**. Si abres el `.bat` directamente desde dentro del ZIP sin descomprimirlo, Windows no encontrará el archivo `.jar` asociado.
4. **Localiza la carpeta `ejecutable`:** Entra en la carpeta extraída `practicaObligatoriaTema3-master` y abre la subcarpeta **`ejecutable`**. Dentro encontrarás dos archivos:
   - `practicaObligatoriaTema3.bat` (Archivo por lotes de Windows)
   - `practicaObligatoriaTema3.jar` (Archivo ejecutable JAR)
5. **Inicia la aplicación:** Haz **doble clic** sobre **`practicaObligatoriaTema3.bat`**. Se abrirá una ventana de consola en Windows con el programa listo para usar.

---

### Opción 2: Clonar el repositorio con Git
Si tienes Git instalado y prefieres clonar el proyecto desde la terminal:

1. Abre una terminal (CMD, PowerShell o Git Bash) en la carpeta donde quieras guardar el proyecto.
2. Clona el repositorio:
   ```bash
   git clone https://github.com/JoaquinRecalde/practicaObligatoriaTema3.git
   ```
3. Entra en la carpeta del ejecutable y lánzalo:
   ```cmd
   cd practicaObligatoriaTema3\ejecutable
   practicaObligatoriaTema3.bat
   ```

---

### Ejecución alternativa desde terminal (CMD)
Si estás en Linux/macOS o prefieres lanzar el archivo `.jar` manualmente sin usar el `.bat`, abre una terminal dentro de la carpeta `ejecutable` y ejecuta:
```bash
java -Dfile.encoding=UTF-8 -jar practicaObligatoriaTema3.jar
```

> [!TIP]
> El parámetro `-Dfile.encoding=UTF-8` garantiza que las tildes, la letra `ñ` y los bordes de las tablas en consola se visualicen correctamente.

---

## MANUAL DE USUARIO 👨‍🏫

### MENÚ PRINCIPAL
Al arrancar la aplicación, el usuario puede iniciar sesión, registrar una nueva cuenta (como **Usuario** o como **Propietario**) o utilizar los datos de simulación precargados para probar todas las funcionalidades directamente.

<img width="469" height="468" alt="image" src="https://github.com/user-attachments/assets/6bdf8ae4-25e5-485a-bb34-6c77d492c374" />


---

### PERFIL DE USUARIO (HUÉSPED)
Al acceder con una cuenta de **Usuario**, dispones de las siguientes operaciones:
- **Buscar y reservar viviendas:** Permite consultar los alojamientos disponibles indicando la localidad, fecha de entrada, número de noches y huéspedes, comprobando automáticamente que no haya solapamientos ni se supere el aforo máximo.
- **Ver mis reservas activas:** Muestra en formato ficha detallada las reservas vigentes (hasta un máximo de 2 por usuario), incluyendo fechas, número de noches, huéspedes y precio total calculado (`precioNoche * noches`).
- **Cancelar una reserva:** Permite anular una reserva existente mediante su identificador (`ID`), liberando automáticamente el hueco tanto en el perfil del usuario como en la vivienda.
- **Editar perfil:** Permite actualizar el nombre, correo electrónico, contraseña o teléfono (validado a 9 dígitos).

<img width="468" height="350" alt="image" src="https://github.com/user-attachments/assets/fcaa01bc-a888-4d20-b2a1-525a2fffa618" />


---

### PERFIL DE PROPIETARIO
Al acceder con una cuenta de **Propietario**, dispones de las siguientes funcionalidades:
- **Registrar vivienda:** Permite dar de alta un alojamiento indicando nombre, localidad, dirección, capacidad máxima de huéspedes y tarifa por noche.
- **Ver y editar mi vivienda:** Muestra la ficha del alojamiento asignado y permite modificar cualquiera de sus datos (nombre, localidad, dirección, capacidad máxima o precio por noche).
- **Ver reservas de mi vivienda:** Lista todas las reservas activas y periodos de bloqueo registrados sobre el alojamiento.
- **Establecer periodo de no disponibilidad:** Permite bloquear un rango de fechas en el calendario de la vivienda (por ejemplo, por mantenimiento o uso propio), verificando previamente que no exista ninguna reserva solapada en esas fechas.
- **Editar perfil:** Permite modificar los datos personales del propietario.

<img width="473" height="399" alt="image" src="https://github.com/user-attachments/assets/265beace-27f5-4d4e-985b-4f1313580840" />

### PERFIL DE ADMINISTRADOR

> [!IMPORTANT]
> **Credenciales por defecto del administrador:**
> * **Usuario:** `root`
> * **Contraseña:** `root`

Al acceder como **Administrador**, dispones de las siguientes funcionalidades:

- **Ver todas las viviendas en alquiler:** Muestra el listado completo de alojamientos registrados en la plataforma junto con su información principal.
- **Ver todos los usuarios del sistema:** Lista los usuarios registrados en la aplicación para consultar sus datos y actividad.
- **Ver todas las reservas de viviendas:** Muestra todas las reservas registradas en el sistema sobre las viviendas.
- **Cancelar una reserva:** Permite anular una reserva existente dentro de la gestión general de la plataforma.
- **Ver mi perfil:** Muestra la información de la cuenta de administrador con la que has iniciado sesión.
- **Modificar mi perfil:** Permite actualizar los datos asociados al perfil del administrador.
- **Cerrar sesión:** Cierra la sesión actual de administrador y regresa al menú principal sin detener la aplicación.
- **Apagar el programa:** Finaliza por completo la ejecución del programa.

<img width="468" height="403" alt="image" src="https://github.com/user-attachments/assets/716fc877-d84d-42bf-b261-ae35606df193" />


---

### GESTIÓN DE RESERVAS Y DISPONIBILIDAD
- **Control de solapamientos:** Antes de confirmar cualquier reserva o bloqueo de fechas, el sistema verifica mediante `seSolapanReservas()` que el intervalo `[fechaEntrada, fechaSalida)` no entre en conflicto con ninguna otra reserva activa de esa vivienda.
- **Visualización formateada en consola:** Tanto los perfiles como las viviendas y reservas cuentan con métodos `pinta()` que dibujan tablas estructuradas en consola con toda la información relevante.

---

## DOCUMENTACIÓN Y DIAGRAMA UML 📐
En la carpeta [`docs/`](docs/UML_DIAGRAMA_DE_CLASES_PRACTICA3.docx.pdf) se encuentra disponible el **Diagrama de Clases UML** completo del paquete `modelos` (`Usuario`, `Propietario`, `Vivienda` y `Reserva`), detallando todos sus atributos, visibilidades, métodos y relaciones de multiplicidad (`1` a `0..1` y `1` a `0..2`).

---

## COLABORADORES 🤝
Proyecto desarrollado en equipo para **1º DAM**:

- **Joaquín Recalde** — GitHub: [@JoaquinRecalde](https://github.com/JoaquinRecalde)
- **Antonio J. Velasco** — GitHub: [@AntonioJVelasco](https://github.com/AntonioJVelasco)
