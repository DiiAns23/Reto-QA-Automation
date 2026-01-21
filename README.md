# Reto Técnico QA Automation - ReqRes API

Proyecto de automatización de pruebas para la API de ReqRes.in utilizando RestAssured, Serenity BDD, Screenplay con enfoque en Cucumber.

## Requisitos Previos

- Java JDK 17
- Gradle 9
- IntelliJ IDEA

## Estructura del Proyecto

```
src/
└── test/
    ├── java/
    │   └── com/reqres/automation/
    │       ├── interactions      # ResInteraction
    │       ├── models
    │       ├── questions
    │       ├── runners           # CucumberTestSuite (Cucumber)
    │       ├── stepdefinitions   # UsuariosStepDefinitions (Screenplay)
    │       └── tasks
    │
    └── resources/
        ├── features/             # Archivos .feature (Gherkin)
        └── serenity.properties   # Configuración de Serenity
```

## Configuración

### 1. Clonar el repositorio

```bash
git clone <url-repositorio>
cd reto-qa-automation
```

### 2. Instalar dependencias

```bash
gradle clean build -x test
```


## Escenarios

El proyecto incluye 5 escenarios principales:

1. **Listar Usuarios** - Valida que se puedan obtener usuarios de la API
2. **Registrar Usuario** - Valida el registro exitoso con credenciales válidas
3. **Registro Fallido** - Valida error al intentar registrar sin datos obligatorios
4. **Actualizar Usuario** - Valida la actualización de información de usuario
5. **Eliminar Usuario** - Valida la eliminación exitosa de un usuario

## Ejecución

### Ejecutar todas las pruebas

```bash
gradle clean test
```

### Ejecutar por tags específicos

```bash
gradle clean test -Dcucumber.filter.tags="@ListarUsuarios"
gradle clean test -Dcucumber.filter.tags="@RegistrarUsuario"
gradle clean test -Dcucumber.filter.tags="@ActualizarUsuario"
```

### Generar reporte de Serenity

```bash
gradle clean test aggregate
```

Los reportes se generan en: `target/site/serenity/index.html`

## Visualizar Reportes

Después de ejecutar las pruebas, abre el reporte en tu navegador:

```bash
# Linux/Mac
open target/site/serenity/index.html

# Windows
start target/site/serenity/index.html
```

## Patrón Screenplay

El proyecto implementa el patrón Screenplay con los siguientes componentes:

### Interactions
- **ConsumeGet**: Interacción para peticiones GET
- **ConsumePost**: Interacción para peticiones POST
- **ConsumePut**: Interacción para peticiones PUT
- **ConsumeDelete**: Interacción para peticiones DELETE

### Questions
- **ResponseStatusCode**: Valida códigos de estado HTTP
- **ResponseBodyField**: Extrae y valida campos del JSON
- **UsersCount**: Cuenta usuarios en la respuesta

### Tasks
- **ListUsers**: Encapsula la lógica para listar usuarios

## Ejemplo de Uso

```java
// Given - Configuración
actor.attemptsTo(ConsumeGet.fromEndpoint("/users/2"));

// When - Acción
actor.attemptsTo(
    ConsumePut.toEndpoint("/users/2")
        .withBody(userRequest)
);

// Then - Validación
actor.should(
    seeThat("El código de estado", ResponseStatusCode.is(), equalTo(200)),
    seeThat("El nombre", ResponseBodyField.called("name"), equalTo("morpheus"))
);
```

## Dependencias Principales

- **Serenity BDD**: 4.0.1
- **Cucumber**: 7.14.0
- **RestAssured**: 5.3.2
- **JUnit 5**: 5.10.0
- **Lombok**: Para builders y getters/setters

## Validaciones Implementadas

### Given Steps
- Validación de disponibilidad de API
- Verificación de código HTTP 200
- Confirmación de respuesta no vacía

### When Steps
- Almacenamiento de respuesta en modelos
- Ejecución de operaciones CRUD

### Then Steps
- Validación de códigos de estado
- Verificación de estructura JSON usando JsonPath
- Validación de campos específicos
- Comprobación de mensajes de error

## Manejo de Errores

El proyecto incluye:
- Logging detallado con `.log().all()`
- Validaciones de campos nulos
- Manejo de respuestas vacías
- Mensajes descriptivos en assertions

## Colección de Postman

La colección de Postman está incluida en el directorio `postman/` con los siguientes requests:

1. List Users
2. Register User
3. Update User
4. Delete User

## Autor

Proyecto desarrollado como parte del Reto Técnico QA Automation por Diego Obín

## Contacto

Para dudas o consultas: dobin@bdgsa.net

## Licencia

Este proyecto es parte de una evaluación técnica.
