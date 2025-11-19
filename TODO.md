# Proyecto: Mini CRM en Android

Desarrolla una aplicación móvil que permita registrar, buscar y gestionar clientes como si fuera un pequeño CRM empresarial.  
El proyecto consistirá en crear una aplicación de gestión de clientes en **Android Studio**, usando **Kotlin**, **XML**, persistencia local y una interfaz profesional.

## Requisitos funcionales

### Pantalla principal
- Mostrar la lista de clientes en un **RecyclerView** con:
    - Nombre
    - Correo
    - Teléfono
- **FloatingActionButton** para añadir nuevos clientes.

### Formulario de cliente (Activity 2)
- Campos **EditText** para:
    - Nombre
    - Email
    - Teléfono
- **Validaciones:**
    - Campos obligatorios.
    - Email con formato correcto.
    - Teléfono con al menos **9 dígitos**.
- Botón **Guardar** para insertar o actualizar el cliente.

### Persistencia
- Guardar los datos en **SQLite** usando `SQLiteOpenHelper`.
- Permitir **editar** y **eliminar** registros.
- Cargar automáticamente la información al iniciar la app.

## Extras (opcional para nota alta)
- Implementar **búsqueda en tiempo real** (filtro por nombre o correo).
- Añadir un **contador total de clientes**.
- Confirmación con **AlertDialog** antes de borrar.

## README.md obligatorio
- Instrucciones para abrir y ejecutar el proyecto.
- Capturas de pantalla funcionales.
- Breve explicación del modelo de datos.
