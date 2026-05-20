# Conect4
![Screenshot_20221214_182021](https://user-images.githubusercontent.com/10171562/207663750-57b4b7ea-6a13-4087-a28a-7a2c81336637.png)
# 🔴 Conecta 4 en Java 🟡

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-000000?style=for-the-badge&logo=intellij-idea&logoColor=white)

Una versión clásica y minimalista del juego **Conecta 4** programada para ejecutarse directamente desde la consola de comandos (Terminal). El juego permite a dos jugadores competir por turnos introduciendo el número de columna donde desean dejar caer su ficha.

---

## 🎮 Funcionamiento del Juego

El juego simula un tablero tradicional de **6 filas por 7 columnas**. Las casillas se representan visualmente con círculos de colores mediante caracteres Unicode:
* ⚪ **Casilla vacía**
* 🔴 **Jugador 1**
* 🟡 **Jugador 2**

### Mecánica paso a paso:
1. Al iniciar, el programa dibuja el tablero completamente vacío (`⚪`).
2. Se solicita al **Jugador 1** (`🔴`) que introduzca un número de columna en la consola.
3. El jugador escribe un número del **0 al 6** (las columnas se indexan desde cero de izquierda a derecha) y pulsa `Enter`.
4. La ficha cae automáticamente hasta la posición libre más baja de esa columna.
5. El sistema alterna el turno al **Jugador 2** (`🟡`) para que realice su jugada.
6. El proceso se repite en un bucle continuo hasta que el algoritmo detecta una alineación ganadora o se interrumpe la partida.

---

## 🔍 Algoritmo de Comprobación de Ganador

El núcleo lógico del juego evalúa tras cada movimiento si se cumplen las condiciones de victoria. Una partida finaliza inmediatamente cuando un jugador logra conectar **4 fichas consecutivas** del mismo color en cualquiera de las siguientes direcciones:

* **Horizontal (`-`):** Revisa linealmente las filas de izquierda a derecha.
* **Vertical (`|`):** Revisa de arriba hacia abajo cada columna.
* **Diagonal Ascendente (`/`):** Comprueba las líneas que suben desde la esquina inferior izquierda hacia la superior derecha.
* **Diagonal Descendente (`\`):** Comprueba las líneas que bajan desde la esquina superior izquierda hacia la inferior derecha.

> 💡 *Nota de desarrollo:* La lógica original de escaneo diagonal ha sido optimizada y acotada matemáticamente para prevenir excepciones de desbordamiento de memoria (`ArrayIndexOutOfBoundsException`) al interactuar con los límites de la matriz $6 \times 7$.

---

## 🚀 Cómo Ejecutar el Proyecto

### Requisitos previos
* Tener instalado el **JDK (Java Development Kit)** v11 o superior.
* Un IDE de desarrollo (como **IntelliJ IDEA**, Eclipse o NetBeans) o acceso a la terminal de tu sistema operativo.

### Instrucciones de ejecución (Consola)
1. Clona este repositorio o navega hasta la carpeta del proyecto.
2. Compila el archivo principal de Java:
   ```bash
   javac src/Main.java

