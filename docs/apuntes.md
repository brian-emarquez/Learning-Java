# Apuntes de Java

[← Volver al README](../README.md)

Teoría, fragmentos de código e imágenes que acompañan a los ejercicios. El índice de carpetas por tema está en el [README](../README.md#índice-de-contenidos).

<details>
<summary><b>Índice de los apuntes</b></summary>

- [James Gosling](#james-gosling)
- [Hola Mundo](#hola-mundo)
- [Concatenacion](#concatenacion)
- [Scanner](#scanner)
- [Tipos Primitivos](#tipos-primitivos)
- [Variables](#variables)
- [Variables-II](#variables-ii)
- [Constantes](#constantes)
- [Ingresar Datos Consola](#ingresar-datos-consola)
- [Ingresar Dato ViaShow InputDialog](#ingresar-dato-viashow-inputdialog)
- [Operadores Matematicos](#operadores-matematicos)
- [Operadores Matematicos Cortos](#operadores-matematicos-cortos)
- [Operador Incremental Decremental](#operador-incremental-decremental)
- [Operaciones Matematicas Math](#operaciones-matematicas-math)
- [Calcular volumen de un cilindro](#calcular-volumen-de-un-cilindro)
- [Manejo de Fechas](#manejo-de-fechas)
- [Condicionales](#condicionales)
- [Condicionales II](#condicionales-ii)
- [Condicionales III](#condicionales-iii)
- [Adivinar numero random](#adivinar-numero-random)
- [Ciclo While](#ciclo-while)
- [Ciclo Do While](#ciclo-do-while)
- [Ciclo For](#ciclo-for)
- [Ciclo foreach](#ciclo-foreach)
- [Escalera con For](#escalera-con-for)
- [Arreglos](#arreglos)
- [Mezclar 2 Arreglos](#mezclar-2-arreglos)
- [Palindromos](#palindromos)
- [Ordenamientos Metodo de la Burbuja](#ordenamientos-metodo-de-la-burbuja)
- [Ordenamientos Metodo de la Burbuja Mejorado](#ordenamientos-metodo-de-la-burbuja-mejorado)
- [Ordenamientos por Seleccion](#ordenamientos-por-seleccion)
- [Busqueda Secuencial](#busqueda-secuencial)
- [Busqueda Binaria](#busqueda-binaria)
- [Operadores Java](#operadores-java)
- [Fundamentos Java](#fundamentos-java)
- [Creacion de Metodos](#creacion-de-metodos)
- [Operador This](#operador-this)
- [Constructores](#constructores)
- [Sobrecarga Constructores](#sobrecarga-constructores)
- [Alcance de Variables](#alcance-de-variables)
- [Proyecto caja](#proyecto-caja)
- [Paso por valor](#paso-por-valor)
- [Paso por referencia](#paso-por-referencia)
- [Return Null en Java](#return-null-en-java)
- [Uso del This](#uso-del-this)
- [Uso del This 2](#uso-del-this-2)
- [Encapsulamiento](#encapsulamiento)
- [Metodo toString](#metodo-tostring)
- [Contexto estatico](#contexto-estatico)
- [Contexto estatco 2](#contexto-estatco-2)
- [Herencia](#herencia)
- [Sobrecarga de Contructores](#sobrecarga-de-contructores)
- [Sobrecarga de Metodos](#sobrecarga-de-metodos)
- [Paquetes](#paquetes)
- [Palabra Final](#palabra-final)
- [Arreglo III](#arreglo-iii)
- [Matrices](#matrices)
- [UML](#uml)
- [Sistema de Ventas](#sistema-de-ventas)
- [Proyecto Mundo PC](#proyecto-mundo-pc)
- [Argumentos Variables en Java](#argumentos-variables-en-java)
- [Manejo de Enumeraciones](#manejo-de-enumeraciones)
- [Manejo de Enumeraciones I](#manejo-de-enumeraciones-i)
- [Bloque Inicializacion](#bloque-inicializacion)
- [ForEach](#foreach)
- [Autoboxing Unboxing](#autoboxing-unboxing)
- [Modificadores de acceso](#modificadores-de-acceso)
- [Sobreescritura](#sobreescritura)
- [Polimorfismo](#polimorfismo)
- [Palabra InstaceOf](#palabra-instaceof)
- [Conversion de Objetos](#conversion-de-objetos)
- [Clase Object](#clase-object)
- [Clases Abstractas](#clases-abstractas)
- [Manejo de interfaces](#manejo-de-interfaces)
- [Manejo de JavaBeans](#manejo-de-javabeans)
- [Manejo de Excepciones](#manejo-de-excepciones)
- [API de collections](#api-de-collections)
- [Manejo de Generics](#manejo-de-generics)
- [Manejo de Archvos](#manejo-de-archvos)
- [Java con JDBC](#java-con-jdbc)
- [Creacion Tablas](#creacion-tablas)
- [Ingresar registros](#ingresar-registros)
- [Clave primaria](#clave-primaria)
- [Oracle Database Operaciones](#oracle-database-operaciones)
- [Descargar E Instalar Connector/J para MYSQL](#descargar-e-instalar-connectorj-para-mysql)
- [JDBC Java Database Connectivity](#jdbc-java-database-connectivity)
- [Manejo del JDBC](#manejo-del-jdbc)
- [Transacciones en JDBC](#transacciones-en-jdbc)
- [Manejo JDBC Transaciones](#manejo-jdbc-transaciones)
- [Patrones de Diseño y Buenas Practicas](#patrones-de-diseño-y-buenas-practicas)
- [Creacion de Capas de datos](#creacion-de-capas-de-datos)
- [Manejo del Pool de Conexiones](#manejo-del-pool-de-conexiones)
- [Servlets y JSP'S](#servlets-y-jsps)
- [Introduccion Servlets](#introduccion-servlets)
- [Descargar Glashfish y JDK](#descargar-glashfish-y-jdk)
- [Hola Mundo Java Web](#hola-mundo-java-web)
- [Hola Mundo Servlets](#hola-mundo-servlets)
- [Servlets](#servlets)
- [Manejo de Parametros](#manejo-de-parametros)
- [Manejo Formularios HTML](#manejo-formularios-html)
- [Cabeceros de peticion](#cabeceros-de-peticion)
- [Estado de Codigos con Servlets](#estado-de-codigos-con-servlets)
- [Estado de Codigos con Servlets Ejercicio](#estado-de-codigos-con-servlets-ejercicio)
- [Cabeceros de Respuesta con Servlets](#cabeceros-de-respuesta-con-servlets)
- [Cabeceros de Respuesta con Servlets EJERCICIO](#cabeceros-de-respuesta-con-servlets-ejercicio)
- [Manejo de Cookies](#manejo-de-cookies)
- [Manejo de Cookies EJERCICIO](#manejo-de-cookies-ejercicio)
- [Cookies Contador](#cookies-contador)
- [Sesion HTTP](#sesion-http)
- [Ejemplo HTTP Session](#ejemplo-http-session)
- [Uso de Lombok](#uso-de-lombok)
- [Carrito Compras](#carrito-compras)
- [Introduccion a los JSPS](#introduccion-a-los-jsps)
- [Hola JSPS](#hola-jsps)
- [Elementos de un JSP](#elementos-de-un-jsp)
- [ExpresionesJSP](#expresionesjsp)
- [ScriptletsJSP](#scriptletsjsp)
- [DeclaracionesJSP](#declaracionesjsp)
- [Documentos con JPSX](#documentos-con-jpsx)
- [Directivas con JSPS](#directivas-con-jsps)
- [Excel Jsps con Directivas](#excel-jsps-con-directivas)
- [Inclusión de Archivos con JSPS](#inclusión-de-archivos-con-jsps)
- [Inclusión Estatica](#inclusión-estatica)
- [Inclusión Dinamica](#inclusión-dinamica)
- [Manejo de Javabeans con JSPS](#manejo-de-javabeans-con-jsps)
- [Expression Languaje](#expression-languaje)
- [JSP Standard Tag Libary](#jsp-standard-tag-libary)
- [Proyecto Control Clientes](#proyecto-control-clientes)
- [Introduccion JavaServlet Faces](#introduccion-javaservlet-faces)
- [Introduccion de JavaServer Faces](#introduccion-de-javaserver-faces)
- [Hola Mundo JavaServlet Faces](#hola-mundo-javaservlet-faces)
- [Managed Beans JSF Intoduccion](#managed-beans-jsf-intoduccion)
- [Reglas de Navegacion en JSF](#reglas-de-navegacion-en-jsf)
- [Backing Bean en JSF](#backing-bean-en-jsf)
- [Ciclo de Vida en JSF](#ciclo-de-vida-en-jsf)
- [Ciclo de Vida en JSF Ejercicio](#ciclo-de-vida-en-jsf-ejercicio)
- [Validadores en JSF](#validadores-en-jsf)
- [Convertidores en JSF](#convertidores-en-jsf)
- [Internacionalizacion en JSF](#internacionalizacion-en-jsf)
- [Manejo de Eventos en JSF](#manejo-de-eventos-en-jsf)
- [Spring Boot](#spring-boot)
- [Hola Mundo Spring usando controlador](#hola-mundo-spring-usando-controlador)
- [Personalizar el puerto HTTP](#personalizar-el-puerto-http)
- [Spring MVC](#spring-mvc)
- [Inversion Of Control](#inversion-of-control)
- [Spring MVC](#spring-mvc-1)
- [Teoria Inyeccion de Dependencias](#teoria-inyeccion-de-dependencias)
- [Learning SpringBoot](#learning-springboot)
- [ODBC Java Conector MySQL](#odbc-java-conector-mysql)
- [JODBC Java Conector ORACLE](#jodbc-java-conector-oracle)
- [Configuraciones GIT](#configuraciones-git)
- [Indice TIOBE](#indice-tiobe)
- [Books](#books)

</details>

## James Gosling

<p> James Gosling, OC (19 de mayo de 1955 cerca de Calgary, Alberta, Canadá) es un famoso científico de la computación conocido como el padre del lenguaje de programación Java. </p>

![java](../images/james-gosling.jpg)

<p> En 1977, Gosling se licenció en ciencias de la computación por la Universidad de Calgary. En 1983, se doctoró por la Universidad Carnegie Mellon, su tesis doctoral se tituló La manipulación algebraica de las limitaciones. Su director de tesis fue Raj Reddy. Mientras trabajaba para su doctorado, escribió una versión de Emacs (Gosling Emacs), y antes de unirse a Sun Microsystems, construyó una versión multi-procesador de Unix, así como varios compiladores y sistemas de correo.</p>

[nighthacks.com](http://nighthacks.com/jag/bio/index.html)<br>

### Incluye

- Plataforma Java, Edición Estándar (Java Platform, Standard Edition), o Java SE (antes J2SE).
- Plataforma Java, Edición Empresa (Java Platform, Enterprise Edition), o Java EE (antes J2EE).
- Plataforma Java, Edición Micro (Java Platform, Micro Edition), o Java ME (antes J2ME).

### Caracteristicas

Tendencia -  [Google Trends Java](https://trends.google.es/trends/explore?q=%2Fm%2F07sbkfb&date=now%201-d&geo=PE&hl=es)

- Lenguaje java fuertemente tipado
- Lenguaje Orientao a Objeto (POO)
- Esta en todas partes
- Poupular

### Popularidad a Nivel Nacional

  ![java](../images/popularidad.png)

### Ejemplo Java

  ![java](../images/ejemplo.png)

### Las plataformas de lenguaje de programación Java

_Hay cuatro plataformas del lenguaje de programación Java:_

    Plataforma Java, Edición Estándar (Java SE)

    Plataforma Java, Enterprise Edition (Java EE)

    Plataforma Java, Micro Edition (Java ME)

    Javafx

```bash
######################
### Grafico ###
######################

Java SE [1]
|
| Java EE [2]
|   |
|   | Java ME [3]
|   |   |
|   |   | Java FX [4]
|   |   |  |
|   |   |  |  
|   |   |  |   
|   |   |  |_ _ _ _ _ _ _ _ _ _        
|   |   |_ _ _ _ _ _ _ _       |        
|   |_ _ _ _ _          |      |         
|             |         |      |         
Edición  Enterprise   Java    Web
Estándar   Edition    Micro 
                     Edition

```
### Plataformas

* Java SE
Cuando la mayoría de la gente piensa en el lenguaje de programación Java, piensan en la API de Java SE. La API de Java SE proporciona la funcionalidad principal del lenguaje de programación Java. Define todo, desde los tipos y objetos básicos del lenguaje de programación Java hasta las clases de alto nivel que se utilizan para redes, seguridad, acceso a bases de datos, desarrollo de interfaz gráfica de usuario (GUI) y análisis XML.

     Además de la API principal, la plataforma Java SE consta de una máquina virtual, herramientas de desarrollo, tecnologías de        implementación y otras bibliotecas de clases y kits de herramientas comúnmente utilizados en aplicaciones de tecnología Java.
----
* Java EE
La plataforma Java EE se basa en la plataforma Java SE. La plataforma Java EE proporciona una API y un entorno de tiempo de ejecución para desarrollar y ejecutar aplicaciones de red seguras, escalables, fiables y de gran escalado.

----
* Java ME
La plataforma Java ME proporciona una API y una máquina virtual de espacio pequeño para ejecutar aplicaciones de lenguaje de programación Java en dispositivos pequeños, como teléfonos móviles. La API es un subconjunto de la API de Java SE, junto con bibliotecas de clases especiales útiles para el desarrollo de aplicaciones de dispositivos pequeños. Las aplicaciones Java ME son a menudo clientes de servicios de plataforma Java EE.

----
* Javafx
JavaFX es una plataforma para crear aplicaciones de Internet enriquecidas mediante una API ligera de interfaz de usuario. Las aplicaciones JavaFX utilizan motores de medios y gráficos acelerados por hardware para aprovechar los clientes de mayor rendimiento y una apariencia moderna, así como API de alto nivel para conectarse a orígenes de datos en red. Las aplicaciones JavaFX pueden ser clientes de servicios de plataforma Java EE.

---

  ![java](../images/magnatron1.jpg)

## Hola Mundo

**Código:** [holaMundo](../holaMundo)

## Concatenacion

```java
public static void main(String args[]) {
        var usuario = "Juan";
        var titulo = "Ingeniero";
        var union = titulo + " " + usuario;
        System.out.println("union = " + union);
        
        var i = 3;
        var j = 4;
        
        System.out.println(i + j);//se realiza la suma de numeros
        System.out.println(i + j + usuario); //Evaluación de izq a der, realiza suma
        System.out.println(usuario + i + j);//contexto cadena, todo es una cadena
        System.out.println(usuario + (i + j));//uso de parentesis modifican la prioridad en la evaluacion
        
    }
```

## Scanner

```java
System.out.println("Escribe tu nombre: ");
Scanner consola = new Scanner(System.in);
var usuario = consola.nextLine();
System.out.println("usuario = " + usuario);
```

---

## Tipos Primitivos

`MIN_VALUE` y `MAX_VALUE`

![java](../images/tiposdatos.png)

**Código:** [tiposPrimitivos](../tiposPrimitivos)

### Tipos Primitivos Enteros

```java
public static void main(String args[]) {
        /*
            tipos primitivos enteros: byte, short, int, long
         */
        byte numeroByte = (byte) 129;
        System.out.println("Valor byte:" + numeroByte);
        System.out.println("Valor minimo byte:" + Byte.MIN_VALUE);
        System.out.println("Valor maximo byte:" + Byte.MAX_VALUE);

        short numeroShort = (short)32768;
        System.out.println("numeroShort = " + numeroShort);
        System.out.println("Valor minimo short:" + Short.MIN_VALUE);
        System.out.println("Valor maximo short:" + Short.MAX_VALUE);
        
        int numeroInt = (int)2147483648L;
        System.out.println("numeroInt = " + numeroInt);
        System.out.println("Valor minimo int:" + Integer.MIN_VALUE);
        System.out.println("Valor maximo int:" + Integer.MAX_VALUE);
        
        long numeroLong = 9223372036854775807L;
        System.out.println("numeroLong = " + numeroLong);
        System.out.println("Valor minimo long:" + Long.MIN_VALUE);
        System.out.println("Valor maximo long:" + Long.MAX_VALUE);
    }
```

### Tipos Primitivos Char

```java
ublic static void main(String args[]) {
        char miCaracter = 'a';
        System.out.println("miCaracter = " + miCaracter);
        
        char varChar = '\u0021';
        System.out.println("varChar = " + varChar);
        
        char varCharDecimal = 33;
        System.out.println("varCharDecimal = " + varCharDecimal);
        
        char varCharSimbolo = '!';
        System.out.println("varCharSimbolo = " + varCharSimbolo);
        
        var varChar1 = '\u0021';
        System.out.println("varChar1 = " + varChar1);
        
        var varCharDecimal2 = 33;
        System.out.println("varCharDecimal2 = " + varCharDecimal2);
        
        var varCharSimbolo3 = '!';
        System.out.println("varCharSimbolo3 = " + varCharSimbolo3);
        
        int variableEnteraSimbolo = '!';
        System.out.println("variableEnteraSimbolo = " + variableEnteraSimbolo);
        
        int letra = 'A';
        System.out.println("letra = " + letra);
        
        
    }

```

### Tipos Primitivos Boolean

```java
public static void main(String args[]) {
        /*
            tipos primitivos de tipo flotante: float y double
        */
        
        float numeroFloat = (float)3.4028235E38D;
        System.out.println("numeroFloat = " + numeroFloat);
        System.out.println("Valor minimo tipo float: " + Float.MIN_VALUE);
        System.out.println("Valor maximo tipo float: " + Float.MAX_VALUE);
        
        double numeroDouble = 1.7976931348623157E308;
        System.out.println("numeroDouble = " + numeroDouble);
        System.out.println("Valor minimo tipo double: " + Double.MIN_VALUE);
        System.out.println("Valor maximo tipo double: " + Double.MAX_VALUE);
    }
```

---

<table align="center" >
  <p align="center">Performance</p>
  <tr>
    <td align="center" style="padding=0;width=50%;">
      <img align="center" style="padding=0;" src="../images/d.gif" />
    </td>
  </tr>
</table>

## Variables

```java
    byte - 8 bits
    short - 16 bit
    int - 32 bits
    long - 64 bits
    float  -32 bits
    double  -64 bits
    char - 16 bits
    boolean - 1 bits
```

### Tipos de Datos Primitivos en Java

1. `byte`

  Representa un tipo de dato de 8 bits con signo. De tal manera que puede almacenar los valores numéricos de -128 a 127.

---
2. `short`

  Representa un tipo de dato de 16 bits con signo. De esta manera almacena valores numéricos de -32.768 a 32.767.

---
3. `int`

  Es un tipo de dato de 32 bits con signo para almacenar valores numéricos. Cuyo valor mínimo es -2^31 y el valor máximo 2^31-1.

4. `float`

  Es un tipo dato para almacenar números en coma flotante con precisión simple de 32 bits.

---
5. `double`

  Es un tipo de dato para almacenar números en coma flotante con doble precisión de 64 bits.

---
6. `boolean`

  Sirve para definir tipos de datos booleanos. Es decir, aquellos que tienen un valor de true o false. Ocupa 1 bit de información.

---
7. `char`

  Es un tipo de datos que representa a un carácter Unicode sencillo de 16 bits.

### Valores por defecto de los tipos de datos primitivos

<table>

  <tr>
    <td>Dato Primitivo</td>
    <td>Valor por Defecto</td>
  </tr>

  <tr>
    <td>byte</td>
    <td>0</td>
  </tr>

   <tr>
    <td>short</td>
    <td>0</td>
  </tr>

  <tr>
    <td>int</td>
    <td>0</td>
  </tr>

   <tr>
    <td>long</td>
    <td>0L</td>
  </tr>

   <tr>
    <td>float</td>
    <td>0.0f</td>
  </tr>

  <tr>
    <td>double</td>
    <td>0.0d</td>
  </tr>

  <tr>
    <td>char</td>
    <td>‘u0000’</td>
  </tr>

  <tr>
    <td>String</td>
    <td>null</td>
  </tr>

   <tr>
    <td>boolean</td>
    <td>false</td>
  </tr>

**Código:** [variables](../variables)

## Variables-II

**Código:** [variables_II_Datos_Envoltorio](../variables_II_Datos_Envoltorio)

## Constantes

**Código:** [constantes](../constantes)

## Ingresar Datos Consola

**Código:** [IngresarDatosConsola](../IngresarDatosConsola)

## Ingresar Dato ViaShow InputDialog

**Código:** [IngresarDatosViaShowInputDialog](../IngresarDatosViaShowInputDialog)

## Operadores Matematicos

**Código:** [operadoresMatematicos](../operadoresMatematicos)

## Operadores Matematicos Cortos

**Código:** [operadoresMatematicosCortos](../operadoresMatematicosCortos)

## Operador Incremental Decremental

**Código:** [operadorIncrementalDecremental](../operadorIncrementalDecremental)

## Operaciones Matematicas Math

**Código:** [operacionesMatematicasMath](../operacionesMatematicasMath)

## Calcular volumen de un cilindro

**Código:** [calcularvolumendeuncilindro](../calcularvolumendeuncilindro)

## Manejo de Fechas

**Código:** [fechas](../fechas)

## Condicionales

_Ejemplo de Condiciones_

```java
public static void main(String[] args) {
        // condicionales (Sentencia IF, Else)
        Scanner entra= new Scanner(System.in);
        int numUser, numSis;
        numSis = (int) (Math.random()*10);
        System.out.println("Ingresa este numero "+numSis+": ");
        numUser = entra.nextInt();
        
        if(numUser == numSis){
            System.out.println("Coinciden ");
        }else{
            System.out.println("no coinciden ");
        }
    }
```

**Código:** [condicionales](../condicionales)

---

<table align="center" >
  <p align="center">Escalabilidad</p>
  <tr>
    <td align="center" style="padding=0;width=50%;">
      <img align="center" style="padding=0;" src="../images/c.gif" />
    </td>
  </tr>
</table>

## Condicionales II

```java
Scanner entrada = new Scanner(System.in);
        System.out.println("Sleccione una Opcion: \n1: Acceso\n2: Confguracion\n3: Ayuda");
        int seleccione = entrada.nextInt();
        switch(seleccione){
            case 1: System.out.println("Seleccionaleste el Acceso");
            break;
            
            case 2: System.out.println("Seleccionaleste Configuracion");
            break;
            
            case 3: System.out.println("Seleccionaleste Ayuda");
            break;
            
            default:
            System.out.println("Opcion no Valida"); 
            break;
        }
```

**Código:** [condicionales_II_switch_case](../condicionales_II_switch_case)

## Condicionales III

```java
Scanner entrada = new Scanner(System.in);
        System.out.println("Escriba una opcion:\nacceso\nconfguracion\nayuda");
        String seleccione = entrada.nextLine();
        seleccione = seleccione.toLowerCase();
        switch(seleccione){
            case "acceso" :
                   System.out.println("Seleccionaleste el acceso");
            break;
            
            case "confguracion" :
                System.out.println("Seleccionaleste configuracion");
            break;
            
            case "ayuda":
                System.out.println("Seleccionaleste ayuda");
            break;
            
            default:
            System.out.println("Opcion no Valida"); 
            break;
        }
```

* Ejemplo II

```java
public static void main(String args[]) {
        var mes = 4;
        var estacion = "Estacion desconocida";
        
        switch(mes){
            case 1: case 2: case 12:
                estacion = "Invierno";
                break;
            case 3: case 4: case 5:
                estacion = "Primavera";
                break;
            case 6: case 7: case 8:
                estacion = "Verano";
                break;
            case 9: case 10: case 11:
                estacion = "Otonio";
                break;
        }
        ystem.out.println("estacion = " + estacion);
    }
```

**Código:** [condicionales_III_String](../condicionales_III_String)

## Adivinar numero random

**Código:** [adivinar_numero_random](../adivinar_numero_random)

## Ciclo While

**Código:** [ciclo_While](../ciclo_While)

## Ciclo Do While

**Código:** [ciclo_doWhile](../ciclo_doWhile)

## Ciclo For

**Código:** [ciclo_For](../ciclo_For)

## Ciclo foreach

**Código:** [ciclo_foreach](../ciclo_foreach)

## Escalera con For

**Código:** [escalera_conFor](../escalera_conFor)

## Arreglos

<P> Un array (arreglo) en Java es una estructura de datos que nos permite almacenar un conjunto de datos de un mismo tipo. El tamaño de los arrays se declara en un primer momento y no puede cambiar luego durante la ejecución del programa, como sí puede hacerse en otros lenguajes.</P>

**Código:** [arreglos](../arreglos)

## Mezclar 2 Arreglos

```java

 public static void main(String[] args) {
        // mezclar2Arreglos
          int a[]=new int[5];
          int b[]=new int[5];
          int c[]=new int[10];
          
        for(int i=0;i<5;i++){
            a[i]= Integer.parseInt(JOptionPane.showInputDialog("Ingresa el valor "+ (i+1)+" del arreglo a"));
        }
        for(int i=0;i<5;i++){
            b[i]= Integer.parseInt(JOptionPane.showInputDialog("Ingresa el valor "+ (i+1)+" del arreglo b"));
        }
        
        int j=0;
        for(int i=0;i<5;i++){
            c[j]=a[i];
            j++;
            c[j]=b[i];
            j++;
        }
        for(int elemento:c){
            System.out.println(elemento);
    }

```

**Código:** [mezclar2Arreglos](../mezclar2Arreglos)

## Palindromos

<P>, también llamado palíndromo, palíndroma o palindroma, es una palabra o frase que se lee igual en un sentido que en otro (por ejemplo, Ana) </P>

**Código:** [palidromos](../palidromos)

## Ordenamientos Metodo de la Burbuja

<P>  hace múltiples pasadas a lo largo de una lista. Compara los ítems adyacentes e intercambia los que no están en orden. Cada pasada a lo largo de la lista ubica el siguiente valor más grande en su lugar apropiado. En esencia, cada ítem “burbujea” hasta el lugar al que pertenece.</P>

  ![Spring](../images/burbuja.png)

**Código:** [ordenamiento_burbuja](../ordenamiento_burbuja)

## Ordenamientos Metodo de la Burbuja Mejorado

**Código:** [ordenamientos_burbujaMejorado](../ordenamientos_burbujaMejorado)

## Ordenamientos por Seleccion

**Código:** [ordenamiento_porSeleccion](../ordenamiento_porSeleccion)

## Busqueda Secuencial

**Código:** [Busqueda_Secuencial](../Busqueda_Secuencial)

## Busqueda Binaria

**Código:** [Busqueda_Binaria](../Busqueda_Binaria)

Look at the following code:

```java
 while(inf<=sup){
            centro=(sup+inf)/2;
            if(elementos [centro] == numBuscar){
                bandera = true;
            break;
            }
            else if (numBuscar < elementos[centro]){
                    sup=centro-1;           
            }
             else{
                inf= centro +1;
            }
 
```

  ![java](../images/magnatron2.jpg)

---
## Operadores Java

### Operadores Unitarios

```java
public static void main(String args[]) {
        var a = 3;
        var b = -a;
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        
        var c = true;
        var d = !c;
        System.out.println("c = " + c);
        System.out.println("d = " + d);
        
        //incremento
        //1.preincremento (simbolo antes de la variable)
        var e = 3;
        var f = ++e;//primero se incrementa la variable y despues se usa su valor
        System.out.println("e = " + e);
        System.out.println("f = " + f);
        //2.postincremento (simbolo despues de la variable)
        var g = 5;
        var h = g++;//primero se utiliza el valor y despues se incrementa
        System.out.println("g = " + g);//teniamos pendiente un incremento
        System.out.println("h = " + h);
        
        //decremento
        //1.predecremento
        var i = 2;
        var j = --i;
        System.out.println("i = " + i);//ya esta drecrementada
        System.out.println("j = " + j);
        
        //2.postdecremento
        var k = 4;
        var l = k--;//primero se usa el valor de la variable y queda pendiente decremento
        System.out.println("k = " + k);//tenia pendiente un drecremento
        System.out.println("l = " + l);
    }
```
### Operadores Ternario

**Código:** [OperarioTernario](../OperarioTernario)

### Break y Continue

**Código:** [BreakContinue](../BreakContinue)

---

## Fundamentos Java
### Clases en Java

**Código:** [clasesEnJava](../clasesEnJava)

## Creacion de Metodos

**Código:** [Creacion_Metodos_ Java](../Creacion_Metodos_%20Java)

## Operador This

- Uso opcional es un apractica comun, , hace referecia a un atributo de la clase
- Al ver this nos dice que hace refereciia un atributo de la clases

```java
this.a = a; // El argumento a sse asigna al atributo this.a
this.b = a;
```

![java](../images/this.png)

**Código:** [operador_this](../operador_this)

## Constructores

**Código:** [Constructores](../Constructores)

## Sobrecarga Constructores

**Código:** [Sobrecarga_Constructores](../Sobrecarga_Constructores)

## Alcance de Variables

- Existe dos tipos de Almacenamiento en Memerio Stack y Heeap:

    * Stack : Variables Locales
    * Heap: almacenar objetos

- Recolector de Basura de Memoria

```java
system.gc();
```

**Código:** [Alcance_De_Variables](../Alcance_De_Variables)

## Proyecto caja

**Código:** [Proyecto_Caja](../Proyecto_Caja)

## Paso por valor

**Código:** [Paso por Valor](../Paso%20por%20Valor)

## Paso por referencia

**Código:** [Paso por Referencia](../Paso%20por%20Referencia)

## Return Null en Java

**Código:** [Return_Null_en_Java](../Return_Null_en_Java)

## Uso del This

  ![java](../images/this1.png)

**Código:** [Uso_del_This](../Uso_del_This)

## Uso del This 2

**Código:** [Uso_del_This_2](../Uso_del_This_2)

## Encapsulamiento

`getSueldo()`: retorna
`setSueldo()`: Modifica

### Ejemplo Encapsulamiento

```java
public String getNombre(){
        return this.nombre;
    }    
    
    public void setNombre(String nombre){ // set modificar
        this.nombre = nombre;
    }
```

**Código:** [Encapsulamiento](../Encapsulamiento)

## Metodo toString

**Código:** [Metodo_toString](../Metodo_toString)

## Contexto estatico

Contexto Estatico y Contexto Dinamico

palabra `static`

**Código:** [ContextoStatico](../ContextoStatico)

## Contexto estatco 2

**Código:** [ContextoStatico_2](../ContextoStatico_2)

## Herencia

  ![java](../images/herencia.png)

```
super();
```

<p> La palabra clave super en Java es una variable de referencia que se usa para referir objetos de clase padre.</p>

## Sobrecarga de Contructores

**Código:** [SobrecargaConstructores_Ejercicio](../SobrecargaConstructores_Ejercicio)

## Sobrecarga de Metodos

**Código:** [SobrecarcaMetodos](../SobrecarcaMetodos)

## Paquetes

**Código:** [Paquetes](../Paquetes)

## Palabra Final

_Uso de la Palabra Final_

- En variables: Evita cambiar el valor que almacena la variable

- En Metodos: Evitar que se modifique la definicion de un metodos desde una subclases

- En Clases: Evita que se cree una subclase

```java

/*Ejemplo de constante, no se podra modificar*/
public final static int MI_CONSTATNE = 1;

```

<p align="center"><img src="../images/final.png" alt=""></p>

**Código:** [PalabraFinal](../PalabraFinal)

## Arreglo III

```java
 public static void main(String[] args) {
        int edades[] = new int [3];
        System.out.println("edades = " + edades);
        
        edades[0] = 10;
        System.out.println("edades o  = " + edades[0] );
        
        for (int i = 0; i<edades.length; i++){
            System.out.println("edades elemento" + i + ":" + edades[i]);
        }
        
//        Sintaxis resumida
        String frutas[] = {"Naranja", "Platano", "Manzana"};
        for (int i = 0; i < frutas.length; i++) {
            System.out.println("Frutas = " + frutas[i]);
        }
```   

**Código:** [Arreglos_III](../Arreglos_III)

## Matrices

**Código:** [Matrices](../Matrices) · [Matrices_II](../Matrices_II) · [Matrices_III](../Matrices_III) · [Matrices_IV](../Matrices_IV)

## UML

[https://www.umletino.com/] -  Online Browser <br>
[https://www.umlet.com/] - Plugin Downloads <br>

<p align="center"><img src="../images/uml.png" alt=""></p>

**Código:** [UML](../UML)

## Sistema de Ventas

<p align="center"><img src="../images/ventas.png" alt=""></p>

**Código:** [Ventas](../Ventas)

## Proyecto Mundo PC

**Código:** [MundoPC](../MundoPC)

<table align="center" >
  <tr>
    <td align="center" style="padding=0;width=50%;">
      <h3 align="center"> Programacion Java <h3>
      <img align="center" style="padding=0;" src="../images/programacionJava.jpg" />
    </td>
  </tr>
</table>

## Argumentos Variables en Java

**Código:** [Argumentos Variables](../Argumentos%20Variables)

## Manejo de Enumeraciones

**Código:** [Enumaciones](../Enumaciones)

## Manejo de Enumeraciones I

**Código:** [Enumaciones_I](../Enumaciones_I)

## Bloque Inicializacion

**Código:** [BloqueInicializacion](../BloqueInicializacion)

## ForEach

**Código:** [ForEach](../ForEach)

## Autoboxing Unboxing

```java
  int Integer
  Log - Long
  float - Float
  double - Double
  boolea - Boolean
    byte - Byte
  char -Character
  short - Short
```

**Código:** [AutoboxingUnboxing](../AutoboxingUnboxing)

## Modificadores de acceso

_Uso de Modificadores de Acceso en Java - de menos a mas_

<table>

<tr>
    <td>MODIFICADOR</td>
    <td>CLASE</td>
    <td>VARIABLE</td>
    <td>METODO</td>
    <td>CONSTRUCTOR</td>
</tr>
<tr>
    <td>public</td>
    <td>Si</td>
    <td>Si</td>
    <td>Si</td>
    <td>SI</td>
</tr>
<tr>
    <td>protected</td>
    <td>No</td>
    <td>Si</td>
    <td>Si</td>
    <td>SI</td>
</tr>
<tr>
    <td>default *</td>
    <td>Si</td>
    <td>Si</td>
    <td>Si</td>
    <td>SI</td>
</tr>
<tr>
    <td>private</td>
    <td>No</td>
    <td>Si</td>
    <td>Si</td>
    <td>SI</td>
</tr>
</table>

**Código:** [ModificadorDeAcceso-Public](../ModificadorDeAcceso-Public) · [ModificadorDeAcceso-Protected](../ModificadorDeAcceso-Protected) · [ModificadorDeAcceso-defaultPackage](../ModificadorDeAcceso-defaultPackage) · [ModificadorDeAcceso-private](../ModificadorDeAcceso-private)

## Sobreescritura

<table align="center" >
  <tr>
    <td align="center" style="padding=0;width=50%;">
      <h3 align="center"> Usando Eclpise <h3>
      <img align="center" style="padding=0;" src="../images/eclipse1.png" />
    </td>
  </tr>
</table>

**Código:** [SobreEscritura](../SobreEscritura)

## Polimorfismo

<p align="center"><img src="../images/polimorfismo.png" alt=""></p>

_Polimorfismo en URML_

<p align="center"><img src="../images/polimorfismo2.png" alt=""></p>

**Código:** [Polimorfismo](../Polimorfismo)

## Palabra InstaceOf

```java
¿esta apuntando a gerente? empleado = new Empleado? falso apunta a empleado
```

**Código:** [Palabra_InstanceOf](../Palabra_InstanceOf) · [Palabra_InstanceOf_II](../Palabra_InstanceOf_II)

## Conversion de Objetos

<p align="center"><img src="../images/ConversionObjetos.png" alt=""></p>

**Código:** [Conversión _de_Objetos](../Conversi%C3%B3n%20_de_Objetos)

## Clase Object

- uso de hash
- uso de equal

**Código:** [ClaseObject](../ClaseObject)

## Clases Abstractas

```java

public abstract class FiguraGeometica{
    //las clase padre no define ocomportamiento
    abstract void dibujar();
}
````

---

```java

pulic class Rectangulo extends FiguraGometrica{

    void dibujar(){
        // comportamiento de la subclase
    }
}

```

<p align="center"><img src="../images/caseAbstracta.png" alt=""></p>

**Código:** [ClasesAbstractas](../ClasesAbstractas)

## Manejo de interfaces

<p align="center"><img src="../images/CreacionInterfaces.png" alt=""></p>

**Código:** [Interfaces](../Interfaces)

## Manejo de JavaBeans

**Código:** [JavaBeans](../JavaBeans)

## Manejo de Excepciones

**Código:** [ManejoExcepciones](../ManejoExcepciones) · [ManejoExcepciones_II](../ManejoExcepciones_II) · [ManejoExcepciones_III](../ManejoExcepciones_III)

## API de collections

**Código:** [APIColeccion](../APIColeccion) · [APIColeccion_II](../APIColeccion_II) · [APIColeccion_III](../APIColeccion_III)

## Manejo de Generics

**Código:** [ManejoGenerics](../ManejoGenerics) · [ApiColeccionesGenericas](../ApiColeccionesGenericas)

## Manejo de Archvos

_Ejemplo_

```java
ublic class ManejoArchivos {

    public static void crearArchivo(String nombreArchivo) {
        File archivo = new File(nombreArchivo);

        /* generado automaticamente ayudandonos con netbeans*/
        try {
            PrintWriter salida = new PrintWriter(archivo);
            salida.close();
            System.out.println("Se ha creado el archivo ");

        } catch (FileNotFoundException ex) {
            ex.printStackTrace(System.out);
        }
    }

    public static void escribirArchivo(String nombreArchivo, String contenido) {
        File archivo = new File(nombreArchivo);

        /* generado automaticamente ayudandonos con netbeans*/
        try {
            PrintWriter salida = new PrintWriter(archivo);
            salida.print(contenido);
            salida.close();
            System.out.println("Se ha escrito en el archivo");

        } catch (FileNotFoundException ex) {
            ex.printStackTrace(System.out);
        }
    }

    public static void anexaArchivo(String nombreArchivo, String contenido) {
        File archivo = new File(nombreArchivo);

        /* generado automaticamente ayudandonos con netbeans*/
        try {
            PrintWriter salida = new PrintWriter(new FileWriter(archivo, true));
            salida.print(contenido);
            salida.close();
            System.out.println("Se ha anexado en el archivo");

        } catch (FileNotFoundException ex) {
            ex.printStackTrace(System.out);
        } catch (IOException ex) {
            ex.printStackTrace(System.out);
        }
    }

    public static void leerArchivo(String nombreArchivo) {
        var archivo = new File(nombreArchivo);
        try {
            //BufferredReader nos ayuda a leer archivos
            var entrada = new BufferedReader(new FileReader(archivo));
            var lectura = entrada.readLine();
            while (lectura != null) {
                System.out.println("lectura = " + lectura);
                lectura = entrada.readLine();
            }
            entrada.close();

        } catch (FileNotFoundException ex) {
            ex.printStackTrace(System.out);
        } catch (IOException ex) {
            ex.printStackTrace(System.out);
        }

    }
}
```

**Código:** [ManejoArchivos](../ManejoArchivos) · [ManejoArchivos_II](../ManejoArchivos_II)

---

## Java con JDBC
### Descargar e Instalar Oracle

<p align="center"><img src="../images/Oracle-logo.jpg" alt=""></p>

**Descarga Windows**

_Descargar ORACLE XE 18_

📦 [Instalador Oracle XE](https://www.oracle.com/database/technologies/xe-downloads.html) InstaladorOracle Database Express Edition.   

<p align="center"><img src="../images/OracleXEpage.png" alt=""></p>

_Descargar ORACLE Developer_

<p align="center"><img src="../images/SQLDeveloperPage.png" alt=""></p>

_Ejecutar la Intalacion, creacion de Instancia_

<p align="center"><img src="../images/Oracle-Instalador.png" alt=""></p>

_Creacion de Usuario por la consola SQL PlUS_

**Ingresar modo admin en pasword presionar ENTER**

```sql
Introduzca el nombre de usuario: CONN /AS SYSDBA
Introduzca la contrase±a: /*ENTER*/
```

** Ver los Usuarios ***

```sql
show user;
```

** Eviamos el Errir ORA-65096 **

```sql
ALTER SESSION SET "_ORACLE_SCRIPT" = TRUE
```

** Creamos Usuario **

```sql
CREATE USER users IDENTIFIED BY password
```

** Briandomos Admin **

```sql
GRANT DBA TO briandb;
```

_Ejecutar y Conectar a SQL Developer con las credenciales creadas_

<p align="center"><img src="../images/SQLDeveloper.png" alt=""></p>

## Creacion Tablas

<p align="center"><img src="../images/Oracle-Basic.png" alt=""></p>

**Código:** [CreacionTablasOracle](../CreacionTablasOracle)

## Ingresar registros

**Código:** [IngresarRegistrosOracle](../IngresarRegistrosOracle)

## Clave primaria

**Código:** [ClavePrimariaOracle](../ClavePrimariaOracle)

## Oracle Database Operaciones

**Código:** [Oracle Operaciones](../Oracle%20Operaciones)

## Descargar E Instalar Connector/J para MYSQL

MySQL Connector / J es el controlador JDBC oficial para MySQL. MySQL Connector / J 8.0 es compatible con todas las versiones de MySQL a partir de MySQL 5.6

<p align="center"><img src="../images/MYSQLConecctor.jpeg" alt=""></p>

📦 [Instalador Connector/J MySQL](https://dev.mysql.com/downloads/connector/j/?os=26) Platform Independent (Architecture Independent), ZIP Archive.   

<p align="center"><img src="../images/ConectorJ.png" alt=""></p>

_Establecer Conexion_

- Seleccionar el Driver Descargado

<p align="center"><img src="../images/jdbc_mysql-coneccion.png" alt=""></p>

- Colocar las credenciales

<p align="center"><img src="../images/credencialesMYSQL.png" alt=""></p>

- Hacer el test de conexion para comprobar que todo este correcto

_Conexión a la Base de Datos_

<p align="center"><img src="../images/jdbc_mysql.png" alt=""></p>

## JDBC Java Database Connectivity

- Se utilizará la tecnologia Maven

**Maven**

<p align="center"><img src="../images/apache-maven.png" alt=""></p>

Maven es una herramienta de software para la gestión y construcción de proyectos Java creada por Jason van Zyl, de Sonatype, en 2002. Es similar en funcionalidad a Apache Ant (y en menor medida a PEAR de PHP y CPAN de Perl), pero tiene un modelo de configuración de construcción más simple, basado en un formato XML. Estuvo integrado inicialmente dentro del proyecto Jakarta pero ahora ya es un proyecto de nivel superior de la Apache Software Foundation.

Maven utiliza un Project Object Model (POM) para describir el proyecto de software a construir, sus dependencias de otros módulos y componentes externos, y el orden de construcción de los elementos. Viene con objetivos predefinidos para realizar ciertas tareas claramente definidas, como la compilación del código y su empaquetado. [Maven](https://es.wikipedia.org/wiki/Maven)

_CADENAS DE CONECCION ORACLE_

```xml
    <dependencies>
        <dependency>
            <groupId>com.oracle.database.jdbc</groupId>
            <artifactId>ojdbc6</artifactId>
            <version>11.2.0.4</version>
        </dependency>
    </dependencies>
```

```java
try {
            Conexion _conexion = new Conexion();
            Connection _connection = null;
            
            _connection = _conexion.LinkConnection("jdbc:oracle:thin:@localhost:1521:XE", "briandb", "briandb");
            System.out.println("Connection "+ _connection);
            _connection = _conexion.closeConexion();       
            System.out.println("Connection "+ _connection.isClosed());
        } catch (SQLException ex) {
            Logger.getLogger(Test.class.getName()).log(Level.SEVERE, null, ex);
        }
```

**Test**

<p align="center"><img src="../images/oracleConnectServicios.png" alt=""></p>

<p align="center"><img src="../images/oracleConnect.png" alt=""></p>

**Código:** [IntroduccionJDBC](../IntroduccionJDBC)

_CADENAS DE CONECCION MYSQL_

```xml
   <dependencies>
        <dependency>
            <groupId>mysql</groupId>
            <artifactId>mysql-connector-java</artifactId>
            <version>8.0.24</version>
        </dependency>
    </dependencies>
```
```Java
var url = "jdbc:mysql://localhost:3306/test?useSSL=false&useTimezone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true";
        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conexion = DriverManager.getConnection(url, "root", "");
            Statement instruccion = conexion.createStatement();
            var sql = "SELECT id_persona, nombre, apellido, email FROM persona";
            ResultSet resultado = instruccion.executeQuery(sql);
            while (resultado.next()) { // next : si tenemos un objeto aun por iterar . Veraddero o falso
                System.out.print("id_persona = " + resultado.getInt("id_persona"));
                System.out.print(" Nombre = " + resultado.getString("nombre"));
                System.out.print(" Apellido = " + resultado.getString("apellido"));

                System.out.print(" | ");
            }
            resultado.close();
            instruccion.close();
            conexion.close();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }
```

**Código:** [IntroduccionJDBCMySQL](../IntroduccionJDBCMySQL)

## Manejo del JDBC

**Código:** [ManejoJDBC](../ManejoJDBC) · [ManejoJDBC_II](../ManejoJDBC_II) · [ManejoJDBC_III](../ManejoJDBC_III) · [ManejoJDBC_IV_Oracle](../ManejoJDBC_IV_Oracle) · [ManejoJDBC_V_Oracle](../ManejoJDBC_V_Oracle) · [ManejoJDBC_VI_MySQL](../ManejoJDBC_VI_MySQL) · [ManejoJDBC_VII_MySQL](../ManejoJDBC_VII_MySQL)

## Transacciones en JDBC

**Código:** [TransaccionesJDBC](../TransaccionesJDBC)

```java
/************** MODIFICAR ****************/
        Persona personaModificar = new Persona(2, "brian", "marquez", "marquez@gmail.com");
        personaDao.actualizar(personaModificar);
        
        /*Listado de personas*/
        List<Persona> personas = personaDao.Seleccionar();
        
        personas.forEach(persona -> {
            System.out.println("persona = " + persona);
```

## Manejo JDBC Transaciones

**Código:** [ManejoJDBCTransacciones](../ManejoJDBCTransacciones)

## Patrones de Diseño y Buenas Practicas

**Código:** [Patrones de Diseño y Buenas Practicas](../Patrones%20de%20Dise%C3%B1o%20y%20Buenas%20Practicas)

## Creacion de Capas de datos

**Código:** [ManejoJDBC_CreacionCapas](../ManejoJDBC_CreacionCapas)

## Manejo del Pool de Conexiones

**Código:** [ManejoJDBC_PoolConexiones](../ManejoJDBC_PoolConexiones)

---

## Servlets y JSP'S
## Introduccion Servlets

<p align="center"><img src="../images/arquitectura.png" alt=""></p>

**Proceso de peticion HTTP**

<p align="center"><img src="../images/peticionHTTP.png" alt=""></p>

## Descargar Glashfish y JDK

**Código:** [Descargar Glasfish y JDK](../Descargar%20Glasfish%20y%20JDK)

## Hola Mundo Java Web

**Código:** [HolaMundoWeb](../HolaMundoWeb)

## Hola Mundo Servlets

```java
@WebServlet("/holaMundo")
public class HolaMundo extends HttpServlet{
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        response.setContentType("test/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("Hola Mundo desde servlets");
    }
}
```

**Código:** [HolaMundoServlet](../HolaMundoServlet)

## Servlets

<p align="center"><img src="../images/funcionesServlets.png" alt=""></p>

_Estructura_

```java
package web;

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ejemplo")
public class ejemplo extends HttpServlet{
    
    @Override
     protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
         
        
     }
```

**Código:** [Servlets](../Servlets)

## Manejo de Parametros

**Código:** [ManejoParametros](../ManejoParametros)

## Manejo Formularios HTML

<p align="center"><img src="../images/CambioPuertoSpring.png" alt=""></p>

---

 <table align="center">
    <tr>
      <td colspan="3">A</td>
        <td>B</td>
      </tr>
      <tr>
        <td>C</td>
      <td colspan="2"><img align="center" style="padding=0;" src="../images/falcon.gif" /></td>
        <td>E</td>
      </tr>
      <tr>
      <td colspan="3">F</td>
        <td>G</td>
    </tr>
</table>

## Cabeceros de peticion

```java
        // Imprimos todo los cabeceros
        Enumeration cabeceros = request.getHeaderNames();
        while (cabeceros.hasMoreElements()){
            //cast de comvertir de object a string
            String nombreCabecero = (String) cabeceros.nextElement();
            out.print("<b> " + nombreCabecero + "</b> ");
            out.print(request.getHeader(nombreCabecero));
            out.print("<br>");
        }
```

**Código:** [Cabeceros de Peticion](../Cabeceros%20de%20Peticion)

## Estado de Codigos con Servlets

**Código:** [Codigos de Estado con Servlets](../Codigos%20de%20Estado%20con%20Servlets)

## Estado de Codigos con Servlets Ejercicio

**Código:** [ManejoCodigosEstado](../ManejoCodigosEstado)

## Cabeceros de Respuesta con Servlets

**Código:** [Cabeceros de Respuesta con Servlets](../Cabeceros%20de%20Respuesta%20con%20Servlets)

## Cabeceros de Respuesta con Servlets EJERCICIO

**Código:** [CabecerosRespuesta](../CabecerosRespuesta)

## Manejo de Cookies

**Código:** [Manejo de Cookies](../Manejo%20de%20Cookies)

## Manejo de Cookies EJERCICIO

**Código:** [ManejoCoockies](../ManejoCoockies)

## Cookies Contador

<p align="center"><img src="../images/contadorvisitas.png" alt=""></p>

**Código:** [CoockiesContador](../CoockiesContador)

## Sesion HTTP

-`request.getSession()`: se utiliza para obtener la sesion que se creo a partir de la peticion del cliente.

-`sesion.getAtribute()`: Permite obtener un atributo preciamente agregado a la sesion del cliente.

-`sesion.setAttrbute()`: Permite eliminar un atributo agregado a la sesion

-`sesion.invalidate()`: Invalida la sesion actual del cliente.

-`sesion.isNew()`: Permite saber si la sesion ha sio recien creada

-`sesion.getCreationTime()`: Permite conocer en la fecha y hora cuando se creo la sesion

-`sesion.getLastAccedesTime()`: Permite conocer la ultima ves en que la sesion fue accedisa por el cliente

- `sesion.getMaxInactiveInterval()`: Primite conocer el tiempo de inactividad(en segundos) necesaio  para wu ela sesion se destruya sino recibe una peticion

- `sesion.setMaxInactiveInterval()`: Permite modificar el valor mencionado en funcion anterior. Este valor tambien se puede modificar en el archovo web.xml

**Código:** [Sesion HTTP](../Sesion%20HTTP)

## Ejemplo HTTP Session

```xml
<!--La sesion dura 30 minutos luego se reiniciara-->
        <session-timeout>
            30
</session-timeout>
```

<p align="center"><img src="../images/HttpSesion.png" alt=""></p>

**Código:** [EjemploHTTPSession](../EjemploHTTPSession)

## Uso de Lombok

- Libreria que **tunea** nuestro IDE
- Ademas, una dependencia es nuestro proyecto
> Descargar lomkok.jar de [Lombok Project](https://projectlombok.org/download)
> Ejecutar y seguir el asistente

```java
		<dependency>
			<groupId>org.projectlombok</groupId>
			<artifactId>lombok</artifactId>
			<optional>true</optional>
		</dependency
```

<p align="center"><img src="../images/lombokInstall.png" alt=""></p>

<p align="center"><img src="../images/lombokInstall2.png" alt=""></p>

```java
@Data @AllArgsConstructor @NoArgsConstructor
public class Personas{
  private String dni;
  Private String Nomnre;
  Private String Apellidos

}
```

**Anotaciones Clave**

- @Getter
- @Setter
- @RequiredArgConstructor
- @AllArgsConstructor
- @NoArgsConstructor
- @EqualsAndHashCode
- @ToString

**Anotasciones derivadas**

- Agregan la funcionalidad de mas de una anotacion anterior

- Data:
>Equivalente a @Getter, @Setter, @RequiredArgsConstructor, @EqualsAndHashCode, @ToString

**Código:** [Lombok](../Lombok)

## Carrito Compras

**Código:** [CarritoCompras](../CarritoCompras)

## Introduccion a los JSPS

**Código:** [Introduccion a los JSPS](../Introduccion%20a%20los%20JSPS)

## Hola JSPS

```html
<%-- Directiva --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Hello World!</h1>
    </body>
</html>
```

**Código:** [HolaMundoJSP](../HolaMundoJSP)

## Elementos de un JSP

**Código:** [Elementos de un JSP](../Elementos%20de%20un%20JSP)

## ExpresionesJSP

**Código:** [ExpresionesJSP](../ExpresionesJSP)

## ScriptletsJSP

**Código:** [ScriptletsJSP](../ScriptletsJSP)

## DeclaracionesJSP

**Código:** [DeclaracionesJSP](../DeclaracionesJSP)

## Documentos con JPSX

```xml
<jsp:root xmlns:jsp="http://java.sun.com/JSP/Page" version="2.0">

    <jsp:directive.page contentType="text/html" pageEncoding="UTF-8"/>

    <!-- any content can be specified here, e.g.: -->
    <jsp:element name="text">
        <jsp:attribute name="lang">EN</jsp:attribute>
        <jsp:body>Hello World!</jsp:body>
    </jsp:element>

</jsp:root>
```

**Código:** [DocumentosJSP](../DocumentosJSP)

## Directivas con JSPS

**Código:** [Directivas con JSPS](../Directivas%20con%20JSPS)

## Excel Jsps con Directivas

<p align="center"><img src="../images/porterteJSP.png" alt=""></p>

**Código:** [ExcelJSP](../ExcelJSP)

## Inclusión de Archivos con JSPS

**Código:** [Inclusion de Archivos con JSPS](../Inclusion%20de%20Archivos%20con%20JSPS)

## Inclusión Estatica

**Código:** [InclusionEstatica](../InclusionEstatica)

## Inclusión Dinamica

**Código:** [InclusionDinamica](../InclusionDinamica) · [InclusionDinamica_Ejemplo](../InclusionDinamica_Ejemplo)

## Manejo de Javabeans con JSPS

**Código:** [Manejo de Javabeans con JSPS](../Manejo%20de%20Javabeans%20con%20JSPS) · [ManejoJabaBeans](../ManejoJabaBeans)

## Expression Languaje

**Código:** [Expression Languaje](../Expression%20Languaje) · [EjmploExpressionLanguage](../EjmploExpressionLanguage)

## JSP Standard Tag Libary

- JSTL etiende los tags de los JSPS agregando principalmente las siguiente librerias

- Core: Permite ller y manipular datos, asi como iterar, agregar condiciones y otras funciones basicas

- xml: Permite la manipulacion y transfomacion de documentos XML

-SQL: Permite ejecutar consultas a una bade da datos, asi como crear conexiones a las mismas

- fmt: Permite dar formato a las cadenas, apoyando de concepts como internacionalizaicion (Locale)

### Configuracion de JSTL

- Agregar las siguentes librerias al classpath

standar.jar
stsl.jar

**Configuracion de la directiuva JSP**

* JSP clasico:

```java
<%@ taglib url="http://java.sun.com/jsp/core" prefix="c" %>
```

*  Documentos JSP(JSPX)

```java
<html
    xmlns:c = "http://java,sun.com/jsp/jstl/core">
    xmlns:c = "http://java,sun.com/JSP/Page">
```

### Libreria Core de JSTL

- Tags de Despliegue de informacion

```java
   <c:out value=${persona.nombre}>
```

- Tag de cracion y manipulacion de variables:

```java
   <c:set var="nombre" value="Carlos" scape="page/>
```

- Tags de Elementos condicionales

```java
   <c:text="${i>0}"/> y <c:choose> <c:when text="a">...
```

- Tags de iteeracion de elementos

```java
   <c:forEach var="persona" item=${persnas}>...
```

**Código:** [JSP Standard Tag Libary](../JSP%20Standard%20Tag%20Libary) · [EjemploJSTL](../EjemploJSTL)

### Patron de Diseño MVC

<p align="center"><img src="../images/MVC2.png" alt=""></p>

**Código:** [Patron de diseño MVC](../Patron%20de%20dise%C3%B1o%20MVC) · [Ejemplo1_MVC](../Ejemplo1_MVC) · [Ejemplo2_MVC](../Ejemplo2_MVC)

## Proyecto Control Clientes

**Código:** [ControlClientes](../ControlClientes)

## Introduccion JavaServlet Faces

<table>
    <caption>.:Patron de diseño MVC con JSF:.</caption>
<tr>
    <td colspan="3" align="center">Modelo (ManagedBean de Modelo)</td>
</tr>

<tr>
    <td>Vista (Facelets o JSPs)</td>
    <td>Controlador (ManagedBean COntrolador)</td>
</tr>
</table>

## Introduccion de JavaServer Faces

**Introduccion a JavaServer Faces**

- Es una tecnologia que fue diseñada para simplificar la contruccion la interfaz de usuario para aplicaciones web Java.

- Java server Faces (JSF) es el marco de aplicaciones web estandar para java Enterprive Edition. (JAVA EE)

- Al ser un estandar de java, la tecnilogia cuenta con el apoyo de la industria solida.

- La tecnologia ah crecido en el uso a nivel mundial

**Caracteristicas**

- `MVC`: Implementa el patro de diseño Modelo-Vista-controlador
- `RAD`: Desarrollo rapido de aplicaicones para Web
- `Componentes de interfaz de usuario`: JSF tiene desarrollados componetes reutilizable listo para utilizarse.
- `Render-Kits`: Los compones puede despligarse no solamente en navegadores web sino en dispositivos móviles y utros tipos de clientes
- `Extensibilidad`: JSF es altamente extensible debido a su arquitectura
- `Internacionalizacion`: Las vistas pueden mostrarse en distintos idiomas

**Nuevas Caracteristicas**

- Manejo de condicioones por default mas inteligentes
- Manejo anotaciones para viarias configuraciones
- Soporte nativo para AJAX
- Soporte por default para Facelets
- Mas componentes y valodadores

**Arquitectura JSF**

<p align="center"><img src="../images/ArquitecturaJSF.png" alt=""></p>

**Configuraciones**

```java
@FacesConfig(
    //Activa CDI- build-in beans
    version = JSF_2_3            
)
```

**log4j2**

```java
<?xml version="1.0" encoding="UTF-8"?>
<configuration status="INFO">
    <Appenders>
        <Console name="Console" target="SYSTEM_OUT">
            <PatternLayout pattern="%d{HH:mm:ss} [%t] %-5level %logger{36} -%msg%n"></PatternLayout>
        </console>
    </Appenders>
    <Loggers>
        <Root level="info">
            <AppenderRef ref="Console" /> 
        </Root>
    </Loggers>
</configuration>
```

**web.xml**

```java
<?xml version="1.0" encoding="UTF-8"?>
<web-app xmlns="http://xmlns.jcp.org/xml/ns/javaee"
   xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
   xsi:schemaLocation="http://xmlns.jcp.org/xml/ns/javaee http://xmlns.jcp.org/xml/ns/javaee/web-app_4_0.xsd"
   version="4.0"
    metadata-complete="true">
    <context-param>
        <param-name>javax.faces.PROJECT_STAGE</param-name>
        <param-value>Development</param-value>
    </context-param>     
    <servlet>
        <servlet-name>Faces Servlet</servlet-name>
        <servlet-class>javax.faces.webapp.FacesServlet</servlet-class>
        <load-on-startup>1</load-on-startup>
    </servlet>
    <servlet-mapping>
        <servlet-name>Faces Servlet</servlet-name>
        <url-pattern>/faces/*</url-pattern>
    </servlet-mapping>
    <welcome-file-list>
        <welcome-file>faces/index.xhtml</welcome-file>
    </welcome-file-list>
    
</web-app>
```

<br/>

**Código:** [JavaServerFaces](../JavaServerFaces)

## Hola Mundo JavaServlet Faces

```java
    <dependencies>
        <dependency>
            <groupId>javax</groupId>
            <artifactId>javaee-api</artifactId>
            <version>8.0.1</version>
            <scope>provided</scope>
        </dependency>
        <dependency>
            <groupId>org.apache.logging.log4j</groupId>
            <artifactId>log4j-api</artifactId>
            <version>2.14.1</version>
        </dependency>
    </dependencies>  
```

**Código:** [HolaMundoJSF](../HolaMundoJSF)

## Managed Beans JSF Intoduccion

**Código:** [Managed Beans JSF Intoduccion](../Managed%20Beans%20JSF%20Intoduccion) · [ManagedBeansJSF](../ManagedBeansJSF)

## Reglas de Navegacion en JSF

**Código:** [ReglasNavegacionJSFIntroduccion](../ReglasNavegacionJSFIntroduccion)

## Backing Bean en JSF

**Código:** [BackingBeanJSF](../BackingBeanJSF)

## Ciclo de Vida en JSF

**Código:** [Ciclo de Vida de JSF](../Ciclo%20de%20Vida%20de%20JSF)

## Ciclo de Vida en JSF Ejercicio

**Código:** [CicloVidaJSFEjercicio](../CicloVidaJSFEjercicio)

## Validadores en JSF

**Código:** [Validadores en JSF](../Validadores%20en%20JSF) · [BolsaTrabajoV1](../BolsaTrabajoV1)

## Convertidores en JSF

**Código:** [ConvertidoresJSF](../ConvertidoresJSF) · [BolsaTrabajoV2](../BolsaTrabajoV2)

## Internacionalizacion en JSF

**Código:** [MensajesInternacionalizacion](../MensajesInternacionalizacion) · [BolsaTrabajoV3](../BolsaTrabajoV3) · [Internacionalizacion](../Internacionalizacion)

## Manejo de Eventos en JSF

**Código:** [Manejo de Eventos JSF](../Manejo%20de%20Eventos%20JSF) · [BolsaTrabajoV5](../BolsaTrabajoV5)

---

## Spring Boot

<p align="center"><img src="../images/SpringHome.gif" alt=""></p>

  <p> Spring Boot es una de las tecnologías dentro del mundo de Spring de las que más se esta hablando últimamente.¿Qué es y como funciona Spring Boot? . Para entender el concepto primero debemos reflexionar sobre como construimos aplicaciones con Spring Framework . </p>

  - Spring Boot
  - Spring Framework
  - Spring Cloud Data
  - Spring Cloud (Microservicios)
  - Spring Data (DB)
  - Spring Itegration
  - Spring Security
  - Spring Hateoas
  - Spring REST DOCS
  - Spring Mobile

**Proceso tupico para desarrollar una aplicacion de Spring**

  1. Seleccionar Dependencia necesarias para Maven(deben ser compatibles)
  2. Crear nuestra aplicacion
  3. Relaizar el Deploy en el servidor

<p align="center"><img src="../images/do.png" alt=""></p>

📦 [Spring Tools IDE](https://spring.io/tools) Intalador de Spring Tools 🍃   

**Código:** [Spring Boot](../Spring%20Boot)

## Hola Mundo Spring usando controlador

**Creacion de un Proyecto Spring - Spring Boot IDE**

[Spring.io](https://start.spring.io/)

<p align="center"><img src="../images/spirngInitalizr.png" alt=""></p>

**Configuracion de un Proyecto Spring**

<h5>En este caso ajustamos la version a 11</h5>

<p align="center"><img src="../images/versionJava.png" alt=""></p>

**Ejecucion**

<p align="center"><img src="../images/SpringHome.png" alt=""></p>

```java
http://localhost:8080/
```

```java
@RestController
public class HomeController {
	
	@GetMapping("")
	public String inicio() {
		return "Hola Mundo";
	}
}
```

**Código:** [holaMundoSpring](../holaMundoSpring) · [HolaMundoSpring2](../HolaMundoSpring2) · [HolaMundoThymeleaf](../HolaMundoThymeleaf)

## Personalizar el puerto HTTP

_SE PUEDE DECLARAR PROPIEDADES PARA CAMBIAR VALORES_
_CAMBIO DE PUERTO_

```java
# server.port=7070
```

**Controlador**

<p align="center"><img src="../images/CambioPuertoSpring.png" alt=""></p>

**Thymeleaf plugin**

<p align="center"><img src="../images/thymeleaf.png" alt=""></p>

---

## Spring MVC

- Spring MVC utiliza una arquitectura de aplicaciones seguiendo el patro de diseño MVC (Mode View Controller)
- Spring MVC es un framework web basado en Servlets que viene incluido en Spring Framenwork (Spring-webmvc)
- Spring MVC esta diseñado sifuiendo el patron de diseño Front Controller
- En Spring MVC el Front Controller es mejor conocido como DispatcherServlet

**Funciones** Enviar peticiones(request) a lo manejadores (handlers) para que sean preocesadas

- A Partir de Spring 4.0 se pueden crear RRESFUL Web servives utilizando la anotacion `@RestController`, `@PathVariable`

- Basado en Spring IOC container (Inyeccion de Dependencias)
- Spring MVC se integra facil con otros proyectos de Spring:

* Spring BooT
* Spring Data JPA
* Spirng Security
* Sprint REST

**Ventajas**

- Inyeccion de dependencias (Favorece el "loose coupling")
- Desarrollo sencillo con POJOs (PLain Old Java Object)
- Minimiza el codigo repetitivo (boilerplate code)
- Simplifica el acceso a datos
- Programacion Orientada a Aspectos(AOP): Modularidad Muy alta.

**Modulos**

<table>
<tr>
    <td colspan="5" align="center"> Core</td>
</tr>
<tr>
    <td>Infraestructura</td>
    <td>Acceso a datos</td>
    <td>Contenedor central</td>
    <td>Web/MVC</td>
    <td>Pruebas</td>
</tr>
<tr>
    <td>AOP<br> Aspects<br> Messaging<br> Instrumentation<br></td>
    <td>JDBC<br> Transactions<br> ORM(Object Relational Mapping)<br></td>
    <td>Beans<br>   Beans<br> Spel<br> Context<br> Core<br>   </td>
    <td>Servlets<br> WebRocket<br> Portlet<br> Web<br></td>
    <td>Unit<br> Mock<br> InTegration<br></td>
</tr>
</table>

## Inversion Of Control

- Invierte el flujo de control del programa, externalizando(agente externo: framework) la contruccion y manejo de objetos

_Ventajas_

- Proporciona modularidad
- Permite amplair la funcionalidad de nuestras aplicaciones son modificar las clases
- Evita la dependencia entre clases
- Flexibiliza nustras aplicaciones haciendolas mas configurables

**Código:** [InversionOfControl](../InversionOfControl) · [InversionOfControl2](../InversionOfControl2)

## Spring MVC

**¿Que es un controlador de Spring MVC?**

-Un controlador (Controller) es Spring MVC) es una clase normal a la cual se le arega la anotacion `@controller` a novel de la clase.
- En Una aplicacion web estos metodos principalmente esta marcados con las anotaciones `@GetMapping`, `@PostMapping`, `@ResquestMapping`(Action Controller)
- Los Metodos pueden tener cualquier nombre y deben regresar un String (nombre de la vista)
- Los metodos son ejecutados al ser invocados por medio de la URL espefifica como parametro en las anotaciones `@GetMapping`, etc.

**Código:** [SpringMVC](../SpringMVC)

## Teoria Inyeccion de Dependencias

**Código:** [SpringMVC](../SpringMVC)

---

## Learning SpringBoot

Aprende a desarrollar Microservicios con Spring Boot una de las tecnologías JAVA más usadas y demandadas en el mundo.

<p align="center"><img src="../images/Spring.jpg" alt=""></p>

🏫 Link Spring Boot [Learning SpringBoot](https://github.com/brian-emarquez/Learning-SpringBoot)
🏫 Link SQL SERVER [Learning SQL SERVER](https://github.com/brian-emarquez/Learning-Microsoft-SQL-SERVER)

---

  ## DOC

**Recursos**

  ### Data Access Object

**Código:** [Data Access Object (DAO)](../Data%20Access%20Object%20%28DAO%29)

## ODBC Java Conector MySQL

[Jar-download](https://jar-download.com/artifacts/mysql/mysql-connector-java)

**Código:** [Resources/MySQLConnector](../Resources/MySQLConnector)

## JODBC Java Conector ORACLE

[Oracle](https://www.oracle.com/database/technologies/jdbc-drivers-12c-downloads.html)

**Código:** [Resources/OracleConector](../Resources/OracleConector)

## Configuraciones GIT

**Código:** [GitCambioCuenta](../GitCambioCuenta)

---

## Indice TIOBE

<p>El índice de la comunidad de programación TIOBE es un indicador de la popularidad de los lenguajes de programación.
El índice se actualiza una vez al mes. Las calificaciones se basan en la cantidad de ingenieros calificados en todo el mundo,
cursos y proveedores externos.</p>

[Indice TIOBE](https://www.tiobe.com/tiobe-index/)

## Books

<table>
  <tr>
      <td>Server</td>
      <td>Name</td>
      <td>Authors</td>
      <td>Editorial</td>
      <td>ISBN</td>
      <td>Link</td>
  </tr>

   <tr>
      <td>OneDrive</td>
      <td>Java Como Programar en Java</td>
      <td>Paul Deitel, Harvey Deitel</td>
      <td>Pearson</td>
      <td>978-607-32-3802-1</td>
      <td>—</td>
  </tr>
</table>
