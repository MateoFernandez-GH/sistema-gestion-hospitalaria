# Sistema de Gestión Hospitalaria

Proyecto desarrollado en Java como Trabajo Práctico Integrador de la materia Programación II, correspondiente a la Tecnicatura Universitaria en Programación a Distancia de la UTN.

## Descripción

El proyecto consiste en el desarrollo de un sistema de gestión hospitalaria orientado a objetos, que permite representar la estructura de una institución médica y administrar sus principales entidades y operaciones.

La aplicación permite gestionar hospitales, departamentos, médicos, pacientes, salas, historias clínicas y citas médicas.

## Funcionalidades principales

- Gestión de hospitales, departamentos y salas.
- Administración de pacientes y médicos.
- Validación de datos personales y matrículas profesionales.
- Generación y administración de historias clínicas.
- Relaciones bidireccionales entre las entidades del sistema.
- Programación y consulta de citas médicas.
- Control de disponibilidad de médicos y salas, con un intervalo mínimo de dos horas entre citas.
- Manejo de excepciones personalizadas para operaciones inválidas.

## Tecnologías y conceptos aplicados

- Java.
- Maven.
- Programación orientada a objetos.
- Herencia, encapsulamiento y polimorfismo.
- Clases abstractas e interfaces.
- Composición y relaciones entre objetos.
- Colecciones de Java (`ArrayList`, `List` y `Collections`).
- Enumeraciones.
- Excepciones personalizadas.
- API de fechas (`LocalDate` y `LocalDateTime`).

## Estructura del proyecto

El código se organiza en los siguientes paquetes:

- `entidades`: clases que representan los componentes del sistema.
- `enums`: enumeraciones utilizadas por las entidades.
- `servicios`: interfaz y lógica de gestión de citas.
- `excepciones`: excepciones personalizadas.

## Pruebas

El proyecto incluye `MainPruebas.java`, utilizado para verificar el cumplimiento de los requisitos funcionales y las reglas de negocio.

**Resultado final: 106 de 106 verificaciones correctas.**

## Ejecución

El proyecto utiliza Maven y requiere Java 17 o superior.

Puede abrirse directamente desde un IDE compatible con proyectos Maven, como Apache NetBeans, o compilarse desde una terminal utilizando:

```bash
mvn clean compile
```