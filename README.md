# CRM App

Aplicación sencilla de gestión de clientes desarrollada en Android con Kotlin. Permite agregar, editar y eliminar clientes, con validaciones básicas y un diseño amigable para dispositivos modernos.

---

## Características

- Añadir clientes con nombre, correo y teléfono.
- Editar clientes existentes.
- Eliminar clientes mediante pulsado largo.
- Validaciones:
    - Correo con formato correcto.
    - Teléfono válido (empieza por 6, 7, 8 o 9 y formateado uniformemente).
    - Nombre con capitalización tipo `.title()`.
- Adaptación automática a dispositivos con notch o barra de navegación.
- Diseño moderno con CardView y FloatingActionButton.
- Mensaje indicativo cuando no hay clientes registrados.

---

## Estructura del proyecto

- `Actividades/` – Contiene las Activities principales (`ActividadPrincipal` y `ActividadFormularioCliente`).
- `Adaptadores/` – Adaptador de RecyclerView (`AdaptadorListaClientes`).
- `Modelos/` – Modelos de datos (`Cliente`).
- `Base_de_datos/` – Clase para la gestión de SQLite (`BaseDeDatosClientes`).
- `res/layout/` – Layouts de Activities e ítems de RecyclerView.
- `res/drawable/` – Recursos gráficos y fondos redondeados.
- `res/values/` – Colores, estilos y strings.
- `res/font/` – Tipografía utilizada (`Roboto`).

---

## Instalación

1. Clonar el repositorio.
2. Abrir el proyecto en Android Studio.
3. Ejecutar en un emulador o dispositivo real con Android 6.0+.
4. Asegurarse de tener las dependencias de Material Components y RecyclerView.

---

## Uso

1. Al abrir la app, verás la lista de clientes (vacía al inicio).
2. Pulsa el botón **+** para agregar un cliente.
3. Mantén pulsado un cliente para mostrar la opción de eliminar.
4. Pulsa un cliente para editar sus datos.

---

## Capturas de pantalla

Aquí puedes incluir las imágenes de la app:

- Pantalla principal (sin clientes):  
  ![Pantalla principal](imagenes/img1.png)

- Formulario de cliente:  
  ![Formulario](imagenes/img2.png)

- Pantalla principal (cliente creado):
  ![Pantalla principal con cliente](imagenes/img5.png)
  
- Mensaje de confirmación de eliminación de cliente:  
  ![Eliminar cliente](imagenes/img3.png)

---

## Tecnologías

- Kotlin
- Android SDK
- RecyclerView
- Material Components
- SQLite

---

## Colores y estilo

- `colorPrimary`: #9C27B0
- `fondo_suave`: #F5F5F5
- `black`: #000000
- `white`: #FFFFFF
- `gray`: #757575

Fuente principal: **Roboto Regular**  
CardViews con esquinas redondeadas y sombras suaves.

---

## Autora
Cintia Jurado
