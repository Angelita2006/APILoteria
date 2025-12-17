## Descripción de la API

Esta API es un servicio diseñado para facilitar la compra de décimos para la lotería de Navidad. Permite a los usuarios interactuar con los números de lotería disponibles, proporcionando funcionalidades para listar, obtener y comprar décimos específicos.


### Estructura de Datos

Hay un objeto principal llamado **Numero**, que tiene la siguiente estructura:

- **Propiedades:**
    - `digitos` (string): Los 5 dígitos del número.
    - `cantidad` (integer): La cantidad de décimos disponibles de este número.

Ambas propiedades son requeridas.


### Rutas y operaciones

Todas las URIs de la API comienzan por la ruta base `/api/v1`, para esta versión de la API. Hay un único recurso: los **números** de la lotería (URI `/api/v1/numeros`). Esta sección incluye varias operaciones sobre este recurso.

#### Rutas disponibles

- Listar todos los números
    - **Ruta:** `/api/v1/numeros`
    - **Método:** GET
    - **Descripción:** Devuelve la lista completa de objetos `Numero` disponibles.
    - **Respuesta exitosa (200):** Contiene una lista de números en formato JSON.

- Obtener un número por sus dígitos
    - **Ruta:** `/api/v1/numeros/{digitos}`
    - **Método:** GET
    - **Parámetros:**
        - `digitos`: Los 5 dígitos que identifican el número pedido (requerido).
    - **Descripción:** Permite obtener información específica sobre un número.
    - **Respuestas:**
        - **200:** Número encontrado (devuelve un objeto `Numero`).
        - **404:** Indica que el número no existe.

- Comprar una cantidad indicada de décimos
    - **Ruta:** `/api/v1/numeros/{digitos}`
    - **Método:** PATCH
    - **Descripción:** Facilita la compra de varios décimos para un número específico.
    - **Cuerpo de la solicitud:**
        - Contiene un número entero que indica la cantidad de décimos a comprar (por ejemplo, `2` para comprar dos décimos).
    - **Respuestas:**
        - **204:** Compra realizada exitosamente (sin cuerpo).
        - **404:** Indica que el número no existe.
        - **409:** Si no hay suficientes décimos disponibles del número pedido. El cuerpo de la respuesta será un texto indicando cuántos décimos hay realmente disponibles.


