# Conversor de Monedas

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJIDEA-000000.svg?style=for-the-badge&logo=intellij-idea&logoColor=white)
![Gson](https://img.shields.io/badge/Gson-Library-blue?style=for-the-badge)

Una aplicación de consola robusta y eficiente para la conversión de divisas en tiempo real, consumiendo la API de ExchangeRate-API.

---
## Tabla de Contenidos
- [Descripción](#-descripción)
- [Características](#-características)
- [Arquitectura del Sistema](#-arquitectura-del-sistema)
- [Requisitos Previos](#-requisitos-previos)
- [Instalación y Configuración](#-instalación-y-configuración)
- [Uso](#-uso)
- [Tecnologías](#-tecnologías)
- [Autor](#-autor)

---

## Descripción

Este proyecto es un **Conversor de Monedas** desarrollado en Java que permite a los usuarios realizar conversiones entre diferentes divisas internacionales de manera instantánea. La aplicación se conecta a la API de **ExchangeRate-API** para obtener tasas de cambio actualizadas, garantizando precisión en cada transacción simulada.

El diseño del software sigue principios de **Programación Orientada a Objetos (POO)** y buenas prácticas de desarrollo, separando la lógica de negocio, la interfaz de usuario y la gestión de datos.

---

## Características

*   **Diseño Escalable (Map-based Strategy)**: A diferencia de los enfoques tradicionales con `switch` o `if-else`, la clase `Menu` utiliza un `HashMap` para gestionar las opciones. Esto permite agregar nuevos pares de conversión simplemente añadiendo una línea de código en el método `inicializarOpciones()` de la clase `Menu.java`, sin necesidad de modificar la lógica de control.
*   **Conversión en Tiempo Real**: Obtención de tasas de cambio actualizadas al instante.
*   **Interfaz de Consola Interactiva**: Menú amigable y fácil de navegar.
*   **Múltiples Pares de Divisas**: Soporte para conversiones entre USD, EUR, COP, CNH y MXN.
*   **Seguridad de Configuración**: Manejo seguro de la API Key a través de archivo de propiedades.
*   **Manejo de Errores**: Sistema robusto de captura de excepciones para entradas inválidas o fallos de red.

---

## Arquitectura del Sistema

El proyecto tiene estructura modular para facilitar su mantenimiento y escalabilidad:

| Clase | Responsabilidad                                                                                                                           |
| :--- |:------------------------------------------------------------------------------------------------------------------------------------------|
| **`Principal`** | Punto de entrada de la aplicación (`main`). Gestiona el flujo entre el menú y la lógica de conversión.                                    |
| **`ConversorMonedas`** | Gestiona la comunicación con la API externa. Utiliza `HttpClient` para las peticiones y `Gson` para el parsing.                           |
| **`ApiConfig`** | Clase encargada de leer y validar la configuración de información sensible (API Key) desde el archivo `config.properties`.                |
| **`Menu`** | Controla la interfaz de usuario. Implementa un patrón basado en tablas (`HashMap`) para una gestión flexible y escalable de las opciones. |
| **`MonedaPar`** | Clase `Record` de Java que modela un par de divisas (Base -> Objetivo).                                                                   |
| **`MonedaResponse`** | Clase `Record` que mapea la respuesta JSON de la API a un objeto Java.                                                                    |

---

## Requisitos Previos

Para poder ejecutar el proyecto, asegúrate de tener instalado:

*   **Java Development Kit (JDK)**: Versión 17 o superior (necesario para el uso de `records`).
*   **IntelliJ IDEA** (u otro IDE de tu preferencia).
*   **Librería Gson**: Para el procesamiento de JSON.
*   **API Key**: Una clave válida de [ExchangeRate-API](https://www.exchangerate-api.com/).

---

## Instalación y Configuración

Sigue estos pasos para poder ejecutar el proyecto:

1.  **Clonar el Repositorio**
    ```bash
    git clone https://github.com/ERCulman/conversor-de-monedas.git
    cd conversor-de-monedas
    ```

2.  **Configurar Dependencias**
    *   Descarga el JAR de [Gson](https://mvnrepository.com/artifact/com.google.code.gson/gson).
    *   Agrégalo a las librerías de tu proyecto en el IDE (File > Project Structure > Modules > Dependencies).

3.  **Configurar la API Key**
    *   Crea un archivo llamado `config.properties` en la raíz del proyecto (al mismo nivel que la carpeta `src`).
    *   Añade tu clave de la siguiente manera:
        ```properties
        api_key=TU_CLAVE_API_AQUI
        ```
   

---

## Uso

1.  Ejecuta la clase `Principal.java` desde tu IDE.
2.  Verás un menú con las opciones de conversión disponibles:
    ```text
    ******************************************
    *   BIENVENIDOS AL CONVERSOR DE MONEDAS  *
    *----------------------------------------*
    *     Seleccione una opción del Menú     *
    ******************************************
    1. USD => EUR
    2. EUR => USD
    ...
    0. Salir
    ```
3.  Ingresa el número de la opción deseada.
4.  Ingresa la cantidad a convertir.
5.  El sistema mostrará el resultado y la tasa de cambio actual.

---

## Tecnologías

*   **Lenguaje**: Java 17+
*   **Cliente HTTP**: `java.net.http.HttpClient`
*   **Parsing JSON**: Google Gson
*   **Control de Versiones**: Git

---

## Autor

Desarrollado por Eduardo Culman como parte del desafío de Alura Latam - Oracle Next Education. 
*   **Callenge:** Conversor de Monedas

---

