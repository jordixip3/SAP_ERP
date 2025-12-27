# SAP ERP System

Un sistema ERP empresarial completo desarrollado en Java con interfaz Swing, que incluye módulos de Recursos Humanos (HR), Finanzas (FI) y Gestión de Materiales (MM).

## Características

### Módulos Implementados

- **HR (Human Resources)**: Gestión completa de empleados con CRUD operations, búsqueda y filtrado
- **FI (Financials)**: Gestión de cuentas contables, transacciones y balance general
- **MM (Materials Management)**: Catálogo de materiales y control de inventario

### Tecnologías

- **Java**: JDK 8+
- **Base de Datos**: SQLite con JDBC driver
- **UI**: Java Swing
- **Arquitectura**: MVC pattern

## Requisitos

- Java JDK 8 o superior
- SQLite JDBC Driver (se descarga automáticamente)

## Instalación

### 1. Descargar Dependencias

Ejecuta el script para descargar automáticamente el driver de SQLite:

```batch
download_dependencies.bat
```

Este script descargará `sqlite-jdbc-3.44.1.0.jar` en la carpeta `lib/`.

### 2. Compilar y Ejecutar

```batch
build_run.bat
```

Este script:
- Limpia el directorio `build/`
- Compila todos los archivos `.java`
- Ejecuta la aplicación

## Credenciales por Defecto

- **Usuario**: `admin`
- **Contraseña**: `admin123`
- **Rol**: ADMIN

## Estructura del Proyecto

```
SAP_ERP/
├── src/
│   └── com/
│       └── saperp/
│           ├── Main.java                    # Punto de entrada
│           ├── core/
│           │   └── DatabaseConnection.java  # Conexión a BD
│           ├── modules/
│           │   ├── security/               # Autenticación
│           │   │   ├── User.java
│           │   │   └── AuthService.java
│           │   ├── hr/                     # Módulo HR
│           │   │   ├── Employee.java
│           │   │   └── HRService.java
│           │   ├── fi/                     # Módulo FI
│           │   │   ├── Account.java
│           │   │   ├── Transaction.java
│           │   │   └── FIService.java
│           │   └── mm/                     # Módulo MM
│           │       ├── Material.java
│           │       ├── Inventory.java
│           │       └── MMService.java
│           └── ui/
│               ├── LoginFrame.java         # Pantalla de login
│               ├── MainDashboard.java      # Dashboard principal
│               └── panels/
│                   ├── HRPanel.java        # Panel HR
│                   ├── FIPanel.java        # Panel FI
│                   └── MMPanel.java        # Panel MM
├── lib/
│   └── sqlite-jdbc-3.44.1.0.jar           # Driver SQLite
├── init_db.sql                             # Script de inicialización
├── build_run.bat                           # Script de compilación
├── download_dependencies.bat               # Script de descarga
└── saperp.db                              # Base de datos SQLite (generada automáticamente)
```

## Uso

### Módulo HR (Human Resources)

- **Ver empleados**: Tabla con todos los empleados
- **Agregar empleado**: Completar formulario y hacer clic en "Add"
- **Editar empleado**: Seleccionar empleado de la tabla, modificar campos y hacer clic en "Update"
- **Eliminar empleado**: Seleccionar empleado y hacer clic en "Delete"
- **Buscar**: Usar el campo de búsqueda para filtrar por nombre, departamento o puesto

### Módulo FI (Financials)

#### Pestaña Accounts
- Crear nuevas cuentas contables (ASSET, LIABILITY, EQUITY, REVENUE, EXPENSE)
- Ver todas las cuentas y sus balances

#### Pestaña Transactions
- Registrar transacciones con débitos y créditos
- Las transacciones actualizan automáticamente el balance de las cuentas

#### Pestaña Balance Sheet
- Visualizar resumen de totales por tipo de cuenta

### Módulo MM (Materials Management)

#### Pestaña Materials Catalog
- Agregar materiales con código, nombre, precio, etc.
- Ver catálogo completo de materiales

#### Pestaña Inventory
- Registrar entradas de inventario (cantidades positivas)
- Registrar salidas de inventario (cantidades negativas)
- Ver stock actual por almacén

## Base de Datos

La base de datos `saperp.db` se crea automáticamente al iniciar la aplicación por primera vez. El script `init_db.sql` contiene:

- Esquema de tablas
- Usuario admin por defecto
- Datos de ejemplo para cada módulo

### Tablas

- `users`: Usuarios del sistema
- `employees`: Empleados (HR)
- `accounts`: Cuentas contables (FI)
- `transactions`: Transacciones financieras (FI)
- `materials`: Catálogo de materiales (MM)
- `inventory`: Inventario por almacén (MM)

## Desarrollo

Para agregar nuevos módulos o funcionalidades:

1. Crear modelo en `src/com/saperp/modules/[modulo]/`
2. Crear servicio con lógica de negocio
3. Crear panel UI en `src/com/saperp/ui/panels/`
4. Integrar en `MainDashboard.java`

## Solución de Problemas

### Error "El sistema no puede encontrar el archivo java.exe"

Asegúrate de tener Java instalado y configurado en tu PATH:
```batch
java -version
```

### Error de compilación

Verifica que todas las dependencias estén en `lib/`:
```batch
dir lib
```

### Base de datos corrupta

Elimina `saperp.db` y vuelve a ejecutar la aplicación para recrearla:
```batch
del saperp.db
build_run.bat
```

## Licencia

Proyecto educativo - Uso libre

## Autor

Desarrollado como sistema ERP de demostración
