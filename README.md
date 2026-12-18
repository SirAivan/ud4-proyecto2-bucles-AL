# Proyecto 2 UD4: Bucles en PaqExpress

## Contexto

En el centro de distribución de PaqExpress hacen falta varias utilidades:

- generar y comprobar los **códigos de seguimiento** de los envíos;
- calcular el **precio** y el **día de entrega**;
- dibujar en texto **etiquetas con código de barras** y pilas de paquetes.

Todo se usará desde un menú de consola.

## Objetivos

- Usar bucles `while`, `do-while` y `for`, también anidados.
- Elegir el bucle adecuado en cada caso.
- Recorrer las cifras de un número con `%` y `/`.
- Escribir un método recursivo.
- Métodos y constantes `static`.
- Leer datos de teclado con `Scanner`, validarlos y repetir un menú hasta una opción de salida (centinela).
- Dar formato a la salida (anchos de columna y decimales) con `String.format` y `printf`.
- Separar los cálculos de la interacción con el usuario.

## Normas

1. **Respeta los nombres y las cabeceras de los métodos públicos** que se indican. El profesorado probará tu código con sus propias pruebas. Puedes añadir todos los métodos privados de ayuda que quieras, y es recomendable para no repetir código.
2. **Solo `IUConsola` lee del teclado y escribe en pantalla.** `Codigos`, `CalculadoraEnvios` y `PintorEtiquetas` devuelven resultados.
3. **No uses arrays, `StringBuilder` ni métodos de `String` para trabajar con las cifras de un número.** Las cifras se obtienen con `%` y `/`.
4. Pon tu nombre detrás de la etiqueta `@author` en las clases que completes.
5. Se valorará que el programa compile y funcione, y que el código esté claro y bien organizado: nombres descriptivos, reglas de estilo de Java, sin código duplicado y con comentarios adecuados.

## Proyecto de partida

Es un proyecto **Maven** para **IntelliJ IDEA**. Las clases están en `src/main/java`, sin paquetes.

### Cómo abrirlo

1. En la pantalla de bienvenida de IntelliJ pulsa **Open**. Si ya tienes un proyecto abierto, usa **File > Open...**
2. Ve a la carpeta del proyecto, selecciona el fichero **`pom.xml`** y pulsa **OK**.
3. Si pregunta, elige **Open as Project** y después **Trust Project**.
4. Espera a que Maven termine de cargar el proyecto. La primera vez necesita conexión a Internet.
5. Si el código aparece en rojo o avisa de que no hay JDK, ve a **File > Project Structure > Project > SDK** y elige un **JDK 25**.

### Clases

| Clase | Qué hay que hacer |
|---|---|
| `Codigos` | Completarla. Solo métodos `static`. |
| `CalculadoraEnvios` | Completarla. |
| `PintorEtiquetas` | Completarla. |
| `IUConsola` | Completar `iniciar`, `leerEntero`, `leerDecimalPositivo`, `calcularEnvio` y `calcularKilosMaximos`. El resto se da hecho. |
| `AppPaqExpress` | Se da completa. Tiene el `main` que arranca la aplicación. |

## Cómo probar tu código

En `src/test/java` tienes pruebas JUnit. **No las modifiques.** Ejecútalas cada vez que termines un método o una clase, sin esperar al final:

- **Un método:** abre la clase de prueba y pulsa la flecha verde que hay a la izquierda de la prueba.
- **Una clase:** pulsa la flecha que hay junto al nombre de la clase de prueba.
- **Todas:** clic derecho en la carpeta `src/test/java` y **Run 'All Tests'**.

Al principio fallan todas: es lo normal. Cada prueba se pone en verde cuando su método funciona. Si falla, el mensaje indica lo que se esperaba (`expected`) y lo que ha devuelto tu código (`but was`).

Sigue este orden, porque algunos métodos necesitan otros anteriores:

| Orden | Clase de prueba | Método que terminas → prueba que lo comprueba |
|---|---|---|
| 1 | `CodigosTest` | `contarCifras` → `contarCifras` · `sumarCifras` → `sumarCifras` · `calcularRaizDigital` → `raizDigital` · `calcularDigitoControl` → `digitoDeControl` · `generarCodigo` → `generarCodigo` · `esCodigoValido` → `validarCodigo` |
| 2 | `CalculadoraEnviosTest` | `calcularPrecio` → `precioPorTramos` y `precioRedondeadoACentimos` · `calcularKilosMaximos` → `kilosMaximos` · `calcularDiasNaturales` → `diasNaturalesHastaLaEntrega` · `calcularDiaEntrega` → `diaDeEntrega` |
| 3 | `PintorEtiquetasTest` | `dibujarCaja` → `caja` · `dibujarPila` → `pila` · `dibujarCodigoBarras` → `codigoDeBarras` · `dibujarTablaPrecios` → `tablaDePrecios` (necesita `calcularPrecio`) |

`IUConsola` no tiene pruebas automáticas: ejecuta `AppPaqExpress` y compara lo que sale con el ejemplo de ejecución que hay más abajo. Prueba también a teclear letras y números fuera de rango.

Que las pruebas pasen no garantiza que todo esté bien: no comprueban todos los casos ni el estilo del código.

## Clase `Codigos`

Un **código de seguimiento** es el número de envío seguido de un **dígito de control**. El dígito de control sirve para detectar errores al teclear el código. Por ejemplo, el envío 1234 tiene el código 12348.

- **`contarCifras(int numero)`:** cuántas cifras tiene. El 0 tiene una cifra.
- **`sumarCifras(int numero)`:** la suma de sus cifras. Por ejemplo, 1234 → 10.
- **`calcularRaizDigital(int numero)`**, **de forma recursiva**. La raíz digital se obtiene sumando las cifras del número, después las cifras del resultado, y así hasta que quede una sola cifra. Por ejemplo, 98765 → 35 → 8. La cinta transportadora usa la raíz digital del número de envío para decidir a cuál de sus 9 calles va el paquete.
- **`calcularDigitoControl(int numero)`:**
  1. Recorre las cifras **de derecha a izquierda**. La primera se multiplica por 3, la segunda por 1, la tercera por 3, y así alternando. Suma los productos.
  2. El dígito de control es lo que le falta a esa suma para llegar a la siguiente decena; si ya es múltiplo de 10, es 0.

  Por ejemplo, para 1234: 4·3 + 3·1 + 2·3 + 1·1 = 22, así que el dígito es 8 (faltan 8 para 30).
> Tip: No os centréis en **a qué decena le falta por llegar**. Extraed el último dígito y ved cuánto le falta para llegar a 10. **Y ojo:** Con 0 al final debe devolver 0, no 10. 

- **`generarCodigo(int numero)`:** el número seguido de su dígito de control. Por ejemplo, 1234 → 12348.
- **`esCodigoValido(int codigo)`:** `true` si tiene al menos dos cifras y su última cifra es el dígito de control del resto. Por ejemplo, 12348 → `true` y 12347 → `false`.

## Clase `CalculadoraEnvios`

Los días de la semana se representan con números: 1 lunes, 2 martes… 7 domingo. Las constantes de precios y de días se dan.

- **`calcularPrecio(double peso)`:**
  - El peso se redondea **hacia arriba** a kilos enteros: 6,2 kg son 7 kilos.
  - El precio es `PRECIO_BASE` (2,50 €) más lo que cuesta cada kilo según su posición:

    | Kilos | Precio por kilo |
    |---|---|
    | Del 1.º al 5.º | `PRECIO_KILO_TRAMO1` (1,20 €) |
    | Del 6.º al 10.º | `PRECIO_KILO_TRAMO2` (0,90 €) |
    | Del 11.º en adelante | `PRECIO_KILO_TRAMO3` (0,60 €) |

  - Se redondea a céntimos (a dos decimales). Al sumar muchos `double` se acumulan errores diminutos (por ejemplo, `14.200000000000001` en lugar de `14.2`) y eso rompe las comparaciones exactas. Java no tiene una función que redondee a dos decimales, así que se hace así:

    ```java
    Math.round(valor * 100) / 100.0
    ```

    `Math.round` redondea al entero más próximo, por eso se multiplica por 100 antes y se divide después. Divide entre `100.0` (con decimales), no entre `100`, o se perderían los decimales.
  - Ejemplo: 7 kilos → 2,50 + 5·1,20 + 2·0,90 = 10,30 €.
- **`calcularKilosMaximos(double presupuesto)`:** el máximo número de kilos enteros que se pueden enviar con ese dinero, o 0 si no llega ni para uno. Usa `calcularPrecio`. Por ejemplo, con 9 € → 5 kilos, porque 6 kilos ya cuestan 9,40 €.
- **`calcularDiasNaturales(int diaRegistro, int plazoHabiles)`:**
  - Un envío tarda tantos **días hábiles** (de lunes a viernes) como indica su plazo. El día del registro no cuenta.
  - El método devuelve cuántos días naturales pasan hasta la entrega.
  - Ejemplos: lunes con plazo 1 → 1 (el martes); viernes con plazo 1 → 3 (el lunes); jueves con plazo 3 → 5 (el martes).
- **`calcularDiaEntrega(int diaRegistro, int plazoHabiles)`:** el día de la semana de la entrega. Por ejemplo, jueves (4) con plazo 3 → 2 (martes).

## Clase `PintorEtiquetas`

Los métodos devuelven el dibujo como un `String` en el que **cada línea termina con `"\n"`**, también la última.

- **`dibujarCaja(int ancho, int alto)`:** una caja con ese ancho y alto **interiores**. Ejemplo con ancho 4 y alto 2:

  ```
  +----+
  |    |
  |    |
  +----+
  ```

- **`dibujarPila(int niveles)`:** una pila de paquetes en forma de pirámide. El nivel de arriba tiene un paquete y cada nivel tiene uno más. Cada paquete es `[#]` y cada nivel empieza 2 espacios más a la derecha que el de debajo. Ejemplo con 3 niveles:

  ```
      [#]
    [#][#]
  [#][#][#]
  ```

- **`dibujarCodigoBarras(int codigo, int altura)`:**
  - Cada cifra del código, **de izquierda a derecha**, se dibuja con tantas barras `|` como valga la cifra **más una**. Entre una cifra y la siguiente hay un espacio, y **SIN ESPACIO AL FINAL de la línea**.
  - Esa línea se repite tantas veces como indique la altura, y debajo se escribe el código.
  - Ejemplo con el código 102 y altura 2:

    ```
    || | |||
    || | |||
    102
    ```

  Pista: para recorrer las cifras de izquierda a derecha, calcula primero la potencia de 10 por la que hay que dividir para obtener la primera cifra.
- **`dibujarTablaPrecios(CalculadoraEnvios calculadora, int maxKilos)`:** una tabla con el precio de enviar de 1 a `maxKilos` kilos, con las columnas **alineadas a la derecha** y los precios **con dos decimales**. La primera columna mide 5 caracteres y la segunda 9 (el símbolo `€` y el espacio que lo precede cuentan dentro de esos 9). Entre las dos columnas va el separador ` | ` (espacio, barra, espacio). En la línea de guiones, el `+` ocupa el lugar de la barra y hay 6 guiones antes y 10 después. Pide los precios a la calculadora que recibe como parámetro. Ejemplo con `maxKilos` 3:

  ```
  Kilos |    Precio
  ------+----------
      1 |    3,70 €
      2 |    4,90 €
      3 |    6,10 €
  ```

  Con `maxKilos` 0 solo salen las dos primeras líneas. Los decimales salen con coma porque usan el formato del sistema (en español).

  **Cómo dar formato.** `String.format` construye un texto a partir de una plantilla. `System.out.printf` hace lo mismo y lo escribe en pantalla. Dentro de la plantilla:

  | Marcador | Qué hace | Ejemplo |
  |---|---|---|
  | `%5d` | un entero, alineado a la derecha en 5 caracteres | `String.format("%5d", 42)` → `"   42"` |
  | `%7.2f` | un decimal con 2 decimales, en 7 caracteres | `String.format("%7.2f", 3.7)` → `"   3,70"` |
  | `%9s` | un texto, alineado a la derecha en 9 caracteres | `String.format("%9s", "Precio")` → `"   Precio"` |
  | `%-9s` | un texto, alineado a la izquierda | `String.format("%-9s", "Precio")` → `"Precio   "` |
  | `%n` | un salto de línea (solo en `printf`; en un `String` usa `\n`) | |

  Los marcadores se rellenan, por orden, con los valores que van detrás de la plantilla.
- Hay un método privado `repetir(char caracter, int veces)` que te será útil para los dibujos y para la tabla. Complétalo también.

## Clase `IUConsola`

Es la única clase que habla con el usuario. Recibe en el constructor la calculadora y el pintor que va a usar, y crea **un único** `Scanner`.

- **`iniciar()`:**
  - Muestra el menú con `mostrarMenu()`, que ya viene hecho, pide el número de la opción con `leerEntero` (la programas tú, más abajo) y ejecuta la opción elegida. Usa esos dos métodos, no repitas su código.
  - Lo repite **hasta que se elige Salir** y entonces se despide.
  - Después de cada opción hace una pausa.
- **`leerEntero(String mensaje, int min, int max)`:**
  - Muestra el mensaje con el rango (por ejemplo, `Opción [1-7]: `) y lee un número.
  - Si lo tecleado no es un número entero, avisa y vuelve a pedirlo. Usa `hasNextInt()` y descarta la línea con `nextLine()` (mira el cuadro «Cómo leer un número sin que falle»).
  - Si el número está fuera del rango, también avisa y vuelve a pedirlo.
- **`leerDecimalPositivo(String mensaje)`:** igual, pero con un número decimal que debe ser mayor que 0.
- **`calcularEnvio()`:** pide el peso, el día de registro (1 a 7) y el plazo (1 a 10). Muestra el precio **con dos decimales** (con `printf`) y cuándo se entrega, usando `nombreDia`, que se da hecho.
- **`calcularKilosMaximos()`:** pide un presupuesto y muestra cuántos kilos se pueden enviar, o un aviso si no llega para nada. El presupuesto se muestra con dos decimales.
- **`mostrarTablaPrecios()`** se da hecho: pide hasta cuántos kilos y escribe lo que devuelve `PintorEtiquetas.dibujarTablaPrecios`.

> **Cómo leer un número sin que falle.** Si el programa llama a `teclado.nextInt()` y el usuario escribe `abc`, el programa se detiene con un error. Para evitarlo, `Scanner` tiene métodos que **comprueban el tipo antes de leer**:
>
> | Método | Devuelve `true` si lo siguiente que hay en el teclado es... |
> |---|---|
> | `hasNextInt()` | un número entero (`5`, `-3`) |
> | `hasNextDouble()` | un número decimal (con coma en español: `6,2`) |
>
> Igual que `nextInt()`, estos métodos **detienen el programa y esperan a que el usuario teclee algo** y pulse `Intro`. La diferencia es que no consumen lo tecleado: solo comprueban de qué tipo es y lo dejan donde está. Si devuelven `true`, ya puedes leer con `nextInt()` o `nextDouble()` sin riesgo, y no te volverá a pedir nada. Por ejemplo, con lo tecleado `5` la pregunta `hasNextInt()` da `true`; con `abc`, `false`; con `6,2`, `hasNextInt()` da `false` y `hasNextDouble()` da `true`.
>
> Falta un detalle importante. Lo que el usuario teclea queda guardado hasta que se lee, incluido el `Intro`. Si el texto era incorrecto y no lo lees, **sigue ahí** y `hasNextInt()` volverá a dar `false` en cada vuelta: el programa se queda en un bucle infinito. Por eso hay que llamar a `nextLine()`, que descarta el resto de la línea. Hazlo siempre después de intentar leer, haya salido bien o mal, para que el `Intro` tampoco moleste en la siguiente lectura.
>
> El esquema del método es este:
>
> ```
> repetir mientras el valor no sea válido:
>     mostrar el mensaje
>     si el siguiente dato es un número:
>         leerlo y comprobar el rango
>     si no:
>         avisar de que no es un número
>     descartar la línea con nextLine()
> ```

Ejemplo de ejecución (lo que teclea el usuario está detrás de cada `:`; los `...` representan la pausa «Pulsa Intro para continuar...» y el menú, que se repiten tras cada opción):

```
========= PaqExpress =========
1. Generar código de seguimiento
2. Validar código de seguimiento
3. Calcular precio y entrega
4. Kilos máximos con un presupuesto
5. Dibujar una pila de paquetes
6. Tabla de precios
7. Salir
Opción [1-7]: abc
Eso no es un número entero
Opción [1-7]: 9
Fuera de rango
Opción [1-7]: 1
Número de envío [1-9999999]: 1234
Código de seguimiento: 12348
Calle de la cinta: 1
|| ||| |||| ||||| |||||||||
|| ||| |||| ||||| |||||||||
|| ||| |||| ||||| |||||||||
12348
Pulsa Intro para continuar...
...
Opción [1-7]: 1
Número de envío [1-9999999]: 0
Fuera de rango
Número de envío [1-9999999]: 1
Código de seguimiento: 17
Calle de la cinta: 1
|| ||||||||
|| ||||||||
|| ||||||||
17
...
Opción [1-7]: 2
Código de seguimiento [0-99999999]: 12348
El código 12348 es válido
...
Opción [1-7]: 2
Código de seguimiento [0-99999999]: 12347
El código 12347 NO es válido
...
Opción [1-7]: 3
Peso (kg): abc
Eso no es un número
Peso (kg): 6,2
Día de registro (1 lunes ... 7 domingo) [1-7]: 5
Plazo en días hábiles [1-10]: 1
Precio: 10,30 €
Se entrega dentro de 3 día/s, el lunes
...
Opción [1-7]: 3
Peso (kg): 1
Día de registro (1 lunes ... 7 domingo) [1-7]: 6
Plazo en días hábiles [1-10]: 2
Precio: 3,70 €
Se entrega dentro de 3 día/s, el martes
...
Opción [1-7]: 4
Presupuesto (€): 0
Debe ser mayor que 0
Presupuesto (€): 9
Con 9,00 € se pueden enviar hasta 5 kg
...
Opción [1-7]: 4
Presupuesto (€): 3
Con 3,00 € no se puede enviar nada
...
Opción [1-7]: 5
Niveles [1-10]: 0
Fuera de rango
Niveles [1-10]: 3
    [#]
  [#][#]
[#][#][#]
...
Opción [1-7]: 6
Hasta cuántos kilos [1-20]: 4
Kilos |    Precio
------+----------
    1 |    3,70 €
    2 |    4,90 €
    3 |    6,10 €
    4 |    7,30 €
...
Opción [1-7]: 7
Hasta pronto
```

> **Decimales.** Con el sistema en español, `Scanner` espera los decimales con coma (`6,2`) y `String.format`/`printf` los escriben con coma (`10,30`).

## Para pensar

No hace falta entregar las respuestas, pero las comentaremos en clase.

1. ¿Qué bucle has usado en cada método y por qué? ¿En cuáles sabías de antemano cuántas vueltas iba a dar?
2. Compara `calcularRaizDigital` (recursivo) con `sumarCifras` (iterativo). ¿Podrías escribir la raíz digital sin recursividad?
3. `PintorEtiquetas` devuelve el dibujo en vez de escribirlo. ¿Qué ventaja tiene si mañana hay que imprimir la etiqueta en una impresora o mostrarla en una ventana?
4. `IUConsola` no crea la calculadora ni el pintor: los recibe en el constructor. ¿Quién los crea? ¿Qué ventaja tiene?
5. ¿Por qué `Codigos` solo tiene métodos `static` y `CalculadoraEnvios` no?

## Valoración orientativa

| Apartado | Peso |
|---|---|
| `Codigos` (incluido el método recursivo) | 25 % |
| `CalculadoraEnvios` | 25 % |
| `PintorEtiquetas` (incluida la tabla con formato) | 25 % |
| `IUConsola`: menú con centinela y lectura validada | 25 % |
