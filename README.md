
# Sistema de Productividad Belleza

**Versión:** 1.0.0  
**Lenguaje:** Java 11  
**Tipo de aplicación:** Escritorio  
**Estado:** Primera versión funcional  

## Tabla de contenidos

1. [Resumen ejecutivo](#1-resumen-ejecutivo)
2. [Requerimientos](#2-requerimientos)
3. [Instalación](#3-instalación)
4. [Configuración](#4-configuración)
5. [Uso del sistema](#5-uso-del-sistema)
6. [Guía de contribución](#6-guía-de-contribución)
7. [Roadmap](#7-roadmap)
8. [Pruebas y calidad](#8-pruebas-y-calidad)
9. [Descarga del producto](#9-descarga-del-producto)

## 1. Resumen ejecutivo

### Descripción del proyecto

El Sistema de Productividad Belleza es una aplicación desarrollada en Java para facilitar el registro, monitoreo y análisis de la productividad de los centros máquina del área de Belleza.

El sistema permite administrar registros de producción y calcular indicadores que facilitan la identificación de desviaciones respecto a las cantidades programadas.

### Problema identificado

El seguimiento de la productividad mediante registros manuales dificulta la concentración de información, el cálculo oportuno de indicadores y la identificación de desviaciones en los procesos productivos.

Esta situación representa un área de oportunidad para mejorar la disponibilidad de información y facilitar la toma de decisiones.

### Solución propuesta

Desarrollar una herramienta tecnológica que permita centralizar los registros de producción y automatizar el cálculo de indicadores mediante una interfaz gráfica.

La primera versión funcional incluye:

- Registro de producción por centro máquina, fecha y turno.
- Consulta de registros.
- Modificación de información.
- Eliminación de registros.
- Cálculo del porcentaje de cumplimiento.
- Cálculo de unidades producidas por hora.
- Validación de datos de entrada.
- Almacenamiento persistente mediante CSV.

### Arquitectura del sistema

El diseño del sistema contempla una arquitectura por capas que facilita la separación de responsabilidades, el mantenimiento y la incorporación de nuevas funcionalidades.

![Arquitectura del sistema](Arquitectura%20de%20sistema.png)

En la versión 1.0.0 se implementan los siguientes componentes:

| Componente | Responsabilidad |
|---|---|
| ProductividadBelleza.java | Punto de entrada de la aplicación. |
| VentanaProductividad.java | Interfaz gráfica, operaciones CRUD y almacenamiento local. |
| IndicadoresProductividad.java | Lógica de cálculo y validación de indicadores. |
| IndicadoresProductividadTest.java | Pruebas unitarias de los indicadores. |
| pom.xml | Configuración de Maven, dependencias y empaquetado. |
| .github/workflows | Automatización de pruebas mediante GitHub Actions. |

La separación completa de la capa de persistencia y la integración de una base de datos se contemplan como mejoras futuras.

### Estructura del repositorio

    ProductividadBelleza/
    ├── .github/
    │   └── workflows/
    ├── src/
    │   ├── main/
    │   │   └── java/
    │   │       └── com/belleza/productividad/
    │   │           ├── ProductividadBelleza.java
    │   │           ├── VentanaProductividad.java
    │   │           └── IndicadoresProductividad.java
    │   └── test/
    │       └── java/
    │           └── com/belleza/productividad/
    │               └── IndicadoresProductividadTest.java
    ├── pom.xml
    ├── README.md
    └── Arquitectura de sistema.png

## 2. Requerimientos

### Requerimientos técnicos

| Elemento | Especificación |
|---|---|
| Lenguaje | Java 11 |
| Entorno de desarrollo | Apache NetBeans |
| Gestor de dependencias | Apache Maven |
| Interfaz gráfica | Java Swing |
| Pruebas unitarias | JUnit Jupiter 5.10.2 |
| Maven Surefire Plugin | 3.2.5 |
| Maven JAR Plugin | 3.3.0 |
| Control de versiones | Git y GitHub |
| Integración continua | GitHub Actions |
| Almacenamiento | Archivo CSV local |
| Sistema operativo probado | Windows |

### Servidores y bases de datos

La versión 1.0.0 corresponde a una aplicación de escritorio con ejecución local.

No requiere:

- Servidor web.
- Servidor de aplicaciones.
- Hospedaje en la nube.
- Servidor de base de datos.

### Paquetes adicionales

La aplicación utiliza las bibliotecas estándar de Java para la interfaz gráfica y el almacenamiento de información.

JUnit se utiliza únicamente durante la ejecución de pruebas unitarias. Maven administra automáticamente las dependencias necesarias para el desarrollo.

## 3. Instalación

### Instalación del ambiente de desarrollo

1. Instalar Java Development Kit (JDK) 11.
2. Instalar Apache NetBeans.
3. Contar con Apache Maven, integrado en NetBeans o instalado de manera independiente.
4. Instalar Git.
5. Clonar el repositorio mediante el comando:

       git clone https://github.com/DianaAL0706/ProductividadBelleza.git

6. Abrir NetBeans.
7. Seleccionar File > Open Project.
8. Seleccionar la carpeta ProductividadBelleza.
9. Permitir que Maven descargue las dependencias.
10. Ejecutar Clean and Build.
11. Ejecutar el proyecto mediante Run Project o F6.

### Ejecución de pruebas unitarias

Desde NetBeans:

1. Seleccionar el proyecto ProductividadBelleza.
2. Hacer clic derecho sobre el proyecto.
3. Seleccionar Test.
4. Verificar los resultados de ejecución.

También pueden ejecutarse desde una terminal con Maven:

    mvn test

### Ejecución de pruebas manuales

| Prueba | Resultado esperado |
|---|---|
| Registrar producción | Incorporación del registro a la tabla. |
| Consultar producción | Visualización de los datos almacenados. |
| Modificar producción | Actualización del registro seleccionado. |
| Eliminar producción | Eliminación previa confirmación. |
| Persistencia de datos | Recuperación de registros al reiniciar. |
| Validación de datos | Rechazo de valores incorrectos. |

### Generación del archivo ejecutable

Ejecutar Clean and Build desde NetBeans o utilizar:

    mvn clean package

El archivo generado se encuentra en:

    target/ProductividadBelleza-1.0.0.jar

### Implementación en un ambiente local

1. Instalar Java 11.
2. Descargar el archivo JAR desde la sección Releases.
3. Abrir una terminal en la carpeta donde se descargó.
4. Verificar la versión de Java:

       java -version

5. Ejecutar:

       java -jar ProductividadBelleza-1.0.0.jar

6. Verificar que se abra la interfaz gráfica.

La aplicación no requiere NetBeans para su ejecución como producto final.

## 4. Configuración

### Configuración del producto

El archivo pom.xml contiene la configuración principal del proyecto:

- Versión de Java: 11.
- Codificación: UTF-8.
- Versión del producto: 1.0.0.
- Tipo de empaquetado: JAR.
- Dependencias para pruebas unitarias.
- Clase principal: com.belleza.productividad.ProductividadBelleza.

### Configuración del almacenamiento

La aplicación crea automáticamente una carpeta dentro del directorio personal del usuario:

    ProductividadBelleza/produccion.csv

En Windows, la ubicación corresponde a:

    %USERPROFILE%\ProductividadBelleza\produccion.csv

El archivo contiene los registros de producción y utiliza punto y coma como separador.

No es necesario crear manualmente el archivo antes de utilizar el sistema.

### Configuración de los requerimientos

- Java 11 debe estar instalado.
- El usuario debe contar con permisos de lectura y escritura en su directorio personal.
- Maven debe tener acceso a las dependencias durante la compilación.
- El equipo debe contar con un entorno gráfico.

No aplica la configuración de servidores, cadenas de conexión, licencias adicionales o credenciales de bases de datos.

## 5. Uso del sistema

### Manual de usuario final

El usuario operativo puede realizar las siguientes actividades:

#### Registrar producción

1. Abrir la aplicación.
2. Introducir el centro máquina.
3. Capturar la fecha en formato AAAA-MM-DD.
4. Seleccionar el turno.
5. Introducir las unidades programadas.
6. Introducir las unidades producidas.
7. Capturar las horas de operación.
8. Presionar Registrar.

El sistema calculará automáticamente los indicadores y almacenará el registro.

#### Consultar registros

1. Localizar el registro en la tabla inferior.
2. Seleccionar la fila correspondiente.
3. Consultar los datos e indicadores mostrados.

#### Modificar registros

1. Seleccionar el registro.
2. Actualizar los campos necesarios.
3. Presionar Modificar.
4. Verificar los datos actualizados.

#### Eliminar registros

1. Seleccionar el registro.
2. Presionar Eliminar.
3. Confirmar la operación.

#### Limpiar formulario

Presionar Limpiar para restablecer los campos y preparar una nueva captura.

### Indicadores de productividad

**Porcentaje de cumplimiento:**

    (Unidades producidas / Unidades programadas) × 100

**Unidades producidas por hora:**

    Unidades producidas / Horas de operación

### Manual de referencia para el administrador

Las actividades de administración de la versión actual incluyen:

- Verificar la instalación de Java.
- Instalar y actualizar el archivo ejecutable.
- Supervisar el funcionamiento de la aplicación.
- Realizar respaldos del archivo produccion.csv.
- Restaurar respaldos con la aplicación cerrada.
- Consultar las versiones disponibles en GitHub.
- Reportar incidencias mediante Issues.

La versión 1.0.0 no incorpora autenticación ni diferenciación de permisos por usuario. Estas funcionalidades forman parte del crecimiento futuro del sistema.

## 6. Guía de contribución

Los desarrolladores interesados en contribuir al proyecto deberán seguir el flujo de trabajo establecido mediante Git y GitHub.

### Procedimiento

1. Clonar el repositorio:

       git clone https://github.com/DianaAL0706/ProductividadBelleza.git

2. Ingresar a la carpeta del proyecto:

       cd ProductividadBelleza

3. Actualizar la rama principal:

       git checkout master
       git pull origin master

4. Crear una rama de trabajo:

       git checkout -b feature/nueva-funcionalidad

5. Implementar los cambios correspondientes.

6. Ejecutar las pruebas:

       mvn test

7. Registrar los cambios:

       git add .
       git commit -m "Descripción de la mejora implementada"

8. Publicar la rama:

       git push origin feature/nueva-funcionalidad

9. Crear un Pull Request en GitHub dirigido a master.

10. Documentar las modificaciones y las pruebas realizadas.

11. Esperar la revisión del responsable del repositorio y la ejecución de las comprobaciones automáticas.

12. Una vez aprobados los cambios, realizar el merge.

Los colaboradores externos sin permisos de escritura deberán crear primero un fork del repositorio y trabajar sobre su propia copia.

### Lineamientos de contribución

- Mantener la estructura del proyecto.
- Utilizar nombres descriptivos.
- Documentar las modificaciones relevantes.
- Ejecutar las pruebas antes de solicitar la integración.
- No publicar información confidencial.
- No incorporar credenciales ni datos reales de producción.
- Registrar errores y propuestas mediante Issues.

## 7. Roadmap

### Versión 1.0.0 — Implementada

- Interfaz gráfica.
- Operaciones CRUD.
- Indicadores de productividad.
- Almacenamiento local.
- Validación de datos.
- Pruebas unitarias.
- Archivo JAR ejecutable.

### Mejoras futuras propuestas

- Autenticación de usuarios.
- Administración de roles y permisos.
- Integración de una base de datos relacional.
- Separación de la capa de persistencia.
- Catálogo de centros máquina.
- Generación de reportes históricos.
- Visualización gráfica de indicadores.
- Filtros por fecha, máquina y turno.
- Identificación de desviaciones de producción.

La priorización de las mejoras se administrará mediante GitHub Issues y GitHub Projects.

## 8. Pruebas y calidad

Durante el desarrollo se realizaron seis comprobaciones manuales y seis pruebas unitarias.

| Indicador | Resultado |
|---|---|
| Pruebas unitarias ejecutadas | 6 |
| Fallos | 0 |
| Errores | 0 |
| Pruebas omitidas | 0 |
| Compilación Maven | Exitosa |
| Integración continua | Exitosa |
| Ejecución independiente del JAR | Verificada |

El proyecto utiliza GitHub Actions para automatizar las pruebas durante la integración del código.

## 9. Descarga del producto

La primera versión funcional está disponible en:

- [Repositorio GitHub](https://github.com/DianaAL0706/ProductividadBelleza)
- [Listado de Issues](https://github.com/DianaAL0706/ProductividadBelleza/issues)
- [Pull Request de integración](https://github.com/DianaAL0706/ProductividadBelleza/pull/11)
- [Integración continua](https://github.com/DianaAL0706/ProductividadBelleza/actions)
- [Release v1.0.0](https://github.com/DianaAL0706/ProductividadBelleza/releases/tag/v1.0.0)
- [Descargar JAR ejecutable](https://github.com/DianaAL0706/ProductividadBelleza/releases/download/v1.0.0/ProductividadBelleza-1.0.0.jar)

---

Proyecto académico desarrollado para el Taller de Productividad Basada en Herramientas Tecnológicas.

Fase IV. Resultados.
