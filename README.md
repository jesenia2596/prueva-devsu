# Prueba DeVsu - Proyecto de Automatización Java / Serenity BDD

Este repositorio contiene un proyecto de pruebas automatizadas desarrollado en Java usando Gradle y Serenity BDD.

## Estructura del proyecto

- `build.gradle.kts` — configuración del proyecto y dependencias
- `src/main/java/...` — clases Java del proyecto (tests y/o lógica)
- `gradlew`, `gradlew.bat` — wrappers de Gradle
- `settings.gradle.kts` — configuración de Gradle

## Tecnologías principales

- Java 17
- Gradle
- Serenity BDD
- JUnit 4
- Selenium WebDriver (posiblemente para tests UI)
- Maven Central como repositorio

## Requerimientos

Necesitas tener instalado:

1. **Java 17**
2. **Gradle** (opcional, se puede usar el wrapper incluido)
3. **Navegador web** si se ejecutan tests UI

## Cómo ejecutar el proyecto

1. Clona el repositorio:

```bash
git clone https://github.com/jesenia2596/prueva-devsu.git
cd prueva-devsu
./gradlew clean test
gradlew.bat clean test