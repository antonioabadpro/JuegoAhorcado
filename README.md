# Juego del Ahorcado (Java)

![Java](https://img.shields.io/badge/Java-JDK%2021-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![IDE](https://img.shields.io/badge/IDE-NetBeans%2022-1B6AC6?style=for-the-badge&logo=apache-netbeans-ide&logoColor=white)
![Status](https://img.shields.io/badge/Status-Completed-success?style=for-the-badge)

Repositorio de la práctica de desarrollo y medición de software de la asignatura **Calidad, Medición y Estimación de Procesos y Productos Software (CMEPPS)**.

Este proyecto consiste en la implementación del clásico juego del "Ahorcado" desarrollado en Java, sirviendo como caso de estudio para la aplicación de métricas de proceso software mediante la herramienta **Process Dashboard**.

## 📋 Descripción del Proyecto

El objetivo principal de este repositorio no es solo la implementación funcional del juego, sino la **medición rigurosa del proceso de desarrollo**. Se ha seguido una metodología lineal registrando tiempos, defectos y fases utilizando el estándar apoyado por *Process Dashboard* (basado en PSP - Personal Software Process).

### 🎮 Reglas del Juego

La aplicación recrea el juego del ahorcado bajo las siguientes especificaciones:

* **Modo de juego:** Diseñado para **dos jugadores**.
* **Dinámica:** Se juega al **mejor de 5 partidas**.
* **Flujo de la partida:**
    1.  Un jugador escribe una palabra oculta. El sistema la oculta mostrando asteriscos o guiones representando el número de letras.
    2.  El segundo jugador intenta adivinar la palabra sugiriendo letras.
    3.  **Acierto:** Si la letra está en la palabra, se revela en todas sus posiciones correctas.
    4.  **Fallo:** Si la letra no existe, el sistema añade una parte al dibujo del ahorcado.
* **Condiciones de fin de partida:**
    * 🎉 **Victoria:** El jugador adivina la palabra completa antes de agotar los intentos.
    * 💀 **Derrota:** El sistema completa el diagrama del ahorcado (6 intentos fallidos).

## 🛠️ Tecnologías y Herramientas

* **Lenguaje:** Java (JDK 21).
* * **IDE:** NetBeans 22.
* **Medición y Métricas:** Process Dashboard (PD)

## 📊 Metodología de Medición

Este desarrollo sigue un plan de medición estricto para cumplir con los objetivos de la asignatura CMEPPS:

1.  **Registro de Tiempos:** Se ha cronometrado cada fase del ciclo de vida (Planificación, Diseño, Codificación, Pruebas, Post-mortem).
2.  **Registro de Defectos:** Documentación de cada error encontrado, su tiempo de corrección y fase de inyección/eliminación.
3.  **Análisis:** Uso de *Process Dashboard* para generar estadísticas de productividad y calidad (PSP).

## 🚀 Ejecución

Para ejecutar el proyecto localmente:

1.  Clona el repositorio:
    ```bash
    git clone https://github.com/antonioabadpro/JuegoAhorcado.git
    ```
2.  **Abrir en NetBeans:**
    * `File` -> `Open Project` -> Seleccionar la carpeta clonada.
    * Si faltan librerías (como JFreeChart), asegúrate de añadirlas al *Library Path* del proyecto (suelen estar en la carpeta `lib` o gestionadas por dependencias).
3.  **Compilar y Correr:**
    * Ejecuta el archivo principal (Main Class) para lanzar la interfaz Swing.

---

## 👤 Autor

**Antonio Abad Hernández Gálvez**
* GitHub: [@antonioabadpro](https://github.com/antonioabadpro)
* *Proyecto realizado para la Universidad de Huelva (UHU)*

---

## ©️​ Licencia y Derechos de Autor

**© 2025. Antonio Abad Hernández Gálvez**. <br>
Todos los derechos reservados.

Este proyecto es propiedad intelectual de su autor. <br>
El código se proporciona únicamente con fines de **consulta y demostración de portfolio**.

El código fuente de este proyecto es propiedad exclusiva de su autor. 
Se permite su visualización con fines educativos y de evaluación académica.

⛔ **Prohibido su uso:** Queda estrictamente prohibida su reproducción total o parcial, modificación, distribución o uso para fines comerciales o académicos por parte de terceros sin la autorización expresa y por escrito del autor.

Este proyecto es el resultado de una evaluación académica para la Universidad de Huelva. <br>
El plagio o uso indebido de este código en otros proyectos académicos será reportado.
