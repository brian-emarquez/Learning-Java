<h1 align="center">Learning Java</h1>

<p align="center">
  Ejercicios y apuntes de Java en español: de <em>Hola Mundo</em> a JDBC, Servlets, JSP, JSF y Spring Boot.
</p>

<p align="center">
  <a href="https://github.com/brian-emarquez/Learning-Java/actions/workflows/maven.yml"><img src="https://github.com/brian-emarquez/Learning-Java/actions/workflows/maven.yml/badge.svg" alt="Estado de la compilación"></a>
  <img src="https://img.shields.io/badge/Java-21-orange" alt="Java 21">
  <img src="https://img.shields.io/badge/Spring%20Boot-4.2-6DB33F" alt="Spring Boot 4.2">
  <a href="./LICENCE"><img src="https://img.shields.io/badge/licencia-MIT-blue" alt="Licencia MIT"></a>
  <a href="https://github.com/brian-emarquez/Learning-Java/stargazers"><img src="https://img.shields.io/github/stars/brian-emarquez/Learning-Java?style=flat" alt="Estrellas"></a>
</p>

<p align="center">
  <img src="./images/java_proyect_1.gif" alt="Learning Java">
</p>

## Contenido

- [Sobre el repositorio](#sobre-el-repositorio)
- [Requisitos](#requisitos)
- [Cómo empezar](#cómo-empezar)
- [Índice de contenidos](#índice-de-contenidos)
- [Bases de datos](#bases-de-datos)
- [Documentación](#documentación)
- [Licencia](#licencia)

## Sobre el repositorio

Cada carpeta es un ejercicio independiente centrado en un solo tema. Puedes seguirlas en el orden del [índice](#índice-de-contenidos) o abrir únicamente la que necesites. Hay tres tipos:

| Tipo | Cómo reconocerlo | Java |
| --- | --- | --- |
| Maven, consola y Spring Boot | Tiene `pom.xml` | 21 |
| Maven, web (Servlets, JSP, JSF) | Tiene `pom.xml` y genera un `.war` | Java EE 8, bytecode de Java 8 |
| Ant / NetBeans | Tiene `build.xml` y `nbproject/` | 21 |

Algunas carpetas contienen solo teoría en su `readme.md`.

## Requisitos

| Herramienta | Versión | Para qué |
| --- | --- | --- |
| JDK | 21 o superior | Todos los ejercicios |
| Maven | 3.9 | Proyectos con `pom.xml` |
| GlassFish o Payara | 5 (Java EE 8) | Proyectos web `.war` |
| MySQL u Oracle XE | — | Ejercicios de JDBC |

Los enlaces de descarga están en la [guía de instalación](./docs/instalacion.md).

> [!IMPORTANT]
> Los proyectos web usan los paquetes `javax.*`. No funcionan en servidores Jakarta EE 9 o superior, como GlassFish 6+ o Tomcat 10+. GlassFish 5 se ejecuta con JDK 8, aunque los proyectos se compilen con JDK 21.

## Cómo empezar

```bash
git clone https://github.com/brian-emarquez/Learning-Java.git
cd Learning-Java
```

**Un ejercicio de consola con Maven**

```bash
mvn package -pl holaMundo
java -cp holaMundo/target/classes com.mycompany.holamundo.hello
```

**Una aplicación Spring Boot**, disponible en <http://localhost:8080>

```bash
mvn package -pl holaMundoSpring
java -jar holaMundoSpring/target/holaMundo-0.0.1-SNAPSHOT.jar
```

**Una aplicación web**: genera el `.war` y despliégalo en tu servidor

```bash
mvn package -pl HolaMundoServlet
```

**Un ejercicio Ant / NetBeans**: abre la carpeta en NetBeans o compílalo a mano

```bash
javac -encoding UTF-8 -d build/herencia Herencia/src/domain/*.java Herencia/src/TestHerencia.java
java -cp build/herencia TestHerencia
```

**Todo el repositorio**

```bash
mvn package                    # proyectos Maven
bash scripts/compilar-ant.sh   # el resto (en Windows, desde Git Bash)
```

## Índice de contenidos

[Primeros pasos](#primeros-pasos) · [Control de flujo](#control-de-flujo) · [Arreglos y algoritmos](#arreglos-y-algoritmos) · [Programación orientada a objetos](#programación-orientada-a-objetos) · [Java intermedio](#java-intermedio) · [Bases de datos y JDBC](#bases-de-datos-y-jdbc) · [Servlets](#servlets) · [JSP y MVC](#jsp-y-mvc) · [JavaServer Faces](#javaserver-faces) · [Spring](#spring) · [Proyectos](#proyectos) · [Recursos](#recursos)

### Primeros pasos

| Tema | Carpetas |
| --- | --- |
| Hola mundo | [holaMundo](./holaMundo) · [HolaMundo2](./HolaMundo2) |
| Entrada de datos | [scanner](./scanner) · [IngresarDatosConsola](./IngresarDatosConsola) · [IngresarDatosViaShowInputDialog](./IngresarDatosViaShowInputDialog) |
| Tipos primitivos y conversiones | [tiposPrimitivos](./tiposPrimitivos) · [ConverdTiposPrimitivos](./ConverdTiposPrimitivos) |
| Variables, envoltorios e inferencia | [variables](./variables) · [variables_II_Datos_Envoltorio](./variables_II_Datos_Envoltorio) · [Inferencia](./Inferencia) |
| Constantes | [constantes](./constantes) |
| Operadores | [operadoresMatematicos](./operadoresMatematicos) · [operadoresMatematicosCortos](./operadoresMatematicosCortos) · [operadorIncrementalDecremental](./operadorIncrementalDecremental) · [OperarioTernario](./OperarioTernario) |
| Prioridad de operadores | [Prioridad en Java](./Prioridad%20en%20Java) |
| Clase Math y fechas | [operacionesMatematicasMath](./operacionesMatematicasMath) · [calcularvolumendeuncilindro](./calcularvolumendeuncilindro) · [fechas](./fechas) |

### Control de flujo

| Tema | Carpetas |
| --- | --- |
| Condicionales | [condicionales](./condicionales) · [condicionales_anidadas](./condicionales_anidadas) · [condicionales_II_switch_case](./condicionales_II_switch_case) · [condicionales_III_String](./condicionales_III_String) |
| Ciclos | [ciclo_While](./ciclo_While) · [ciclo_doWhile](./ciclo_doWhile) · [ciclo_For](./ciclo_For) · [ciclo_foreach](./ciclo_foreach) · [ForEach](./ForEach) |
| Break y continue | [BreakContinue](./BreakContinue) |
| Ejercicios | [escalera_conFor](./escalera_conFor) · [adivinar_numero_random](./adivinar_numero_random) · [palidromos](./palidromos) |

### Arreglos y algoritmos

| Tema | Carpetas |
| --- | --- |
| Arreglos | [arreglos](./arreglos) · [arreglos_II_de_caracteres](./arreglos_II_de_caracteres) · [Arreglos_III](./Arreglos_III) · [mezclar2Arreglos](./mezclar2Arreglos) |
| Matrices | [Matrices](./Matrices) · [Matrices_II](./Matrices_II) · [Matrices_III](./Matrices_III) · [Matrices_IV](./Matrices_IV) |
| Ordenamiento | [ordenamiento_burbuja](./ordenamiento_burbuja) · [ordenamientos_burbujaMejorado](./ordenamientos_burbujaMejorado) · [ordenamiento_porSeleccion](./ordenamiento_porSeleccion) |
| Búsqueda | [Busqueda_Secuencial](./Busqueda_Secuencial) · [Busqueda_Binaria](./Busqueda_Binaria) |

### Programación orientada a objetos

| Tema | Carpetas |
| --- | --- |
| Clases y métodos | [clasesEnJava](./clasesEnJava) · [metodos](./metodos) · [Creacion_Metodos_ Java](./Creacion_Metodos_%20Java) · [Return_Null_en_Java](./Return_Null_en_Java) |
| Constructores y sobrecarga | [Constructores](./Constructores) · [Sobrecarga_Constructores](./Sobrecarga_Constructores) · [SobrecargaConstructores_Ejercicio](./SobrecargaConstructores_Ejercicio) · [SobrecarcaMetodos](./SobrecarcaMetodos) |
| Palabra `this` | [operador_this](./operador_this) · [Uso_del_This](./Uso_del_This) · [Uso_del_This_2](./Uso_del_This_2) |
| Alcance y paso de parámetros | [Alcance_De_Variables](./Alcance_De_Variables) · [Paso por Valor](./Paso%20por%20Valor) · [Paso por Referencia](./Paso%20por%20Referencia) · [Argumentos Variables](./Argumentos%20Variables) |
| Encapsulamiento y `toString` | [Encapsulamiento](./Encapsulamiento) · [Metodo_toString](./Metodo_toString) |
| Contexto estático | [ContextoStatico](./ContextoStatico) · [ContextoStatico_2](./ContextoStatico_2) |
| Herencia | [Herencia](./Herencia) · [Herencia_2](./Herencia_2) · [Herencia_3](./Herencia_3) |
| Sobreescritura y polimorfismo | [SobreEscritura](./SobreEscritura) · [Polimorfismo](./Polimorfismo) |
| `instanceof` y conversión de objetos | [Palabra_InstanceOf](./Palabra_InstanceOf) · [Palabra_InstanceOf_II](./Palabra_InstanceOf_II) · [Conversión _de_Objetos](./Conversi%C3%B3n%20_de_Objetos) |
| Clase Object, abstractas e interfaces | [ClaseObject](./ClaseObject) · [ClasesAbstractas](./ClasesAbstractas) · [Interfaces](./Interfaces) |
| Paquetes y modificadores de acceso | [Paquetes](./Paquetes) · [ModificadorDeAcceso-Public](./ModificadorDeAcceso-Public) · [ModificadorDeAcceso-Protected](./ModificadorDeAcceso-Protected) · [ModificadorDeAcceso-defaultPackage](./ModificadorDeAcceso-defaultPackage) · [ModificadorDeAcceso-private](./ModificadorDeAcceso-private) |
| Palabra `final` | [PalabraFinal](./PalabraFinal) |
| Enumeraciones | [Enumaciones](./Enumaciones) · [Enumaciones_I](./Enumaciones_I) |
| Bloques de inicialización y autoboxing | [BloqueInicializacion](./BloqueInicializacion) · [AutoboxingUnboxing](./AutoboxingUnboxing) |
| JavaBeans | [JavaBeans](./JavaBeans) |
| Diagramas UML | [UML](./UML) |

### Java intermedio

| Tema | Carpetas |
| --- | --- |
| Excepciones | [ManejoExcepciones](./ManejoExcepciones) · [ManejoExcepciones_II](./ManejoExcepciones_II) · [ManejoExcepciones_III](./ManejoExcepciones_III) |
| Colecciones | [APIColeccion](./APIColeccion) · [APIColeccion_II](./APIColeccion_II) · [APIColeccion_III](./APIColeccion_III) · [ApiColeccionesGenericas](./ApiColeccionesGenericas) |
| Genéricos | [ManejoGenerics](./ManejoGenerics) · [ClasesGenericas](./ClasesGenericas) |
| Archivos | [ManejoArchivos](./ManejoArchivos) · [ManejoArchivos_II](./ManejoArchivos_II) |
| Interfaz gráfica | [InterfasGrafica](./InterfasGrafica) |

### Bases de datos y JDBC

| Tema | Carpetas |
| --- | --- |
| SQL en Oracle | [CreacionTablasOracle](./CreacionTablasOracle) · [IngresarRegistrosOracle](./IngresarRegistrosOracle) · [ClavePrimariaOracle](./ClavePrimariaOracle) · [Oracle Operaciones](./Oracle%20Operaciones) |
| Introducción a JDBC | [IntroduccionJDBC](./IntroduccionJDBC) · [IntroduccionJDBCMySQL](./IntroduccionJDBCMySQL) · [com.mycompany_IntroduccionJDBCMySQL_jar_1.0](./com.mycompany_IntroduccionJDBCMySQL_jar_1.0) · [com.mycompany_ManejoJDBC_jar_1.0](./com.mycompany_ManejoJDBC_jar_1.0) |
| CRUD con JDBC (MySQL) | [ManejoJDBC](./ManejoJDBC) · [ManejoJDBC_II](./ManejoJDBC_II) · [ManejoJDBC_III](./ManejoJDBC_III) · [ManejoJDBC_VI_MySQL](./ManejoJDBC_VI_MySQL) · [ManejoJDBC_VII_MySQL](./ManejoJDBC_VII_MySQL) |
| CRUD con JDBC (Oracle) | [ManejoJDBC_IV_Oracle](./ManejoJDBC_IV_Oracle) · [ManejoJDBC_V_Oracle](./ManejoJDBC_V_Oracle) |
| Transacciones | [TransaccionesJDBC](./TransaccionesJDBC) · [ManejoJDBCTransacciones](./ManejoJDBCTransacciones) |
| Patrón DAO y capa de datos | [Data Access Object (DAO)](./Data%20Access%20Object%20%28DAO%29) · [Patrones de Diseño y Buenas Practicas](./Patrones%20de%20Dise%C3%B1o%20y%20Buenas%20Practicas) · [ManejoJDBC_CreacionCapas](./ManejoJDBC_CreacionCapas) |
| Pool de conexiones | [ManejoJDBC_PoolConexiones](./ManejoJDBC_PoolConexiones) |

### Servlets

| Tema | Carpetas |
| --- | --- |
| Preparación e introducción | [Descargar Glasfish y JDK](./Descargar%20Glasfish%20y%20JDK) · [Servlets](./Servlets) · [HolaMundoWeb](./HolaMundoWeb) · [HolaMundoServlet](./HolaMundoServlet) |
| Parámetros y formularios | [ManejoParametros](./ManejoParametros) · [ManejoFormularioHTML](./ManejoFormularioHTML) |
| Cabeceros y códigos de estado | [Cabeceros de Peticion](./Cabeceros%20de%20Peticion) · [ManejoCabeceros](./ManejoCabeceros) · [Codigos de Estado con Servlets](./Codigos%20de%20Estado%20con%20Servlets) · [ManejoCodigosEstado](./ManejoCodigosEstado) · [Cabeceros de Respuesta con Servlets](./Cabeceros%20de%20Respuesta%20con%20Servlets) · [CabecerosRespuesta](./CabecerosRespuesta) |
| Cookies | [Manejo de Cookies](./Manejo%20de%20Cookies) · [ManejoCoockies](./ManejoCoockies) · [CoockiesContador](./CoockiesContador) |
| Sesiones | [Sesion HTTP](./Sesion%20HTTP) · [EjemploHTTPSession](./EjemploHTTPSession) · [CarritoCompras](./CarritoCompras) |

### JSP y MVC

| Tema | Carpetas |
| --- | --- |
| Fundamentos de JSP | [Introduccion a los JSPS](./Introduccion%20a%20los%20JSPS) · [HolaMundoJSP](./HolaMundoJSP) · [Elementos de un JSP](./Elementos%20de%20un%20JSP) · [ExpresionesJSP](./ExpresionesJSP) · [ScriptletsJSP](./ScriptletsJSP) · [DeclaracionesJSP](./DeclaracionesJSP) · [DocumentosJSP](./DocumentosJSP) |
| Directivas y reportes en Excel | [Directivas con JSPS](./Directivas%20con%20JSPS) · [ExcelJSP](./ExcelJSP) · [ExcelSJPExcepciones](./ExcelSJPExcepciones) |
| Inclusión de archivos | [Inclusion de Archivos con JSPS](./Inclusion%20de%20Archivos%20con%20JSPS) · [InclusionEstatica](./InclusionEstatica) · [InclusionDinamica](./InclusionDinamica) · [InclusionDinamica_Ejemplo](./InclusionDinamica_Ejemplo) |
| JavaBeans con JSP | [Manejo de Javabeans con JSPS](./Manejo%20de%20Javabeans%20con%20JSPS) · [ManejoJabaBeans](./ManejoJabaBeans) · [ManejoJavaBeans](./ManejoJavaBeans) |
| Expression Language y JSTL | [Expression Languaje](./Expression%20Languaje) · [EjmploExpressionLanguage](./EjmploExpressionLanguage) · [JSP Standard Tag Libary](./JSP%20Standard%20Tag%20Libary) · [EjemploJSTL](./EjemploJSTL) |
| Patrón MVC | [Patron de diseño MVC](./Patron%20de%20dise%C3%B1o%20MVC) · [Ejemplo1_MVC](./Ejemplo1_MVC) · [Ejemplo2_MVC](./Ejemplo2_MVC) |

### JavaServer Faces

| Tema | Carpetas |
| --- | --- |
| Introducción | [JavaServerFaces](./JavaServerFaces) · [HolaMundoJSF](./HolaMundoJSF) |
| Managed Beans y Backing Beans | [Managed Beans JSF Intoduccion](./Managed%20Beans%20JSF%20Intoduccion) · [ManagedBeansJSF](./ManagedBeansJSF) · [BackingBeanJSF](./BackingBeanJSF) |
| Navegación | [ReglasNavegacionJSFIntroduccion](./ReglasNavegacionJSFIntroduccion) |
| Ciclo de vida | [Ciclo de Vida de JSF](./Ciclo%20de%20Vida%20de%20JSF) · [CicloVidaJSF](./CicloVidaJSF) · [CicloVidaJSFEjercicio](./CicloVidaJSFEjercicio) |
| Validadores | [Validadores en JSF](./Validadores%20en%20JSF) · [BolsaTrabajoV1](./BolsaTrabajoV1) |
| Convertidores | [ConvertidoresJSF](./ConvertidoresJSF) · [BolsaTrabajoV2](./BolsaTrabajoV2) |
| Internacionalización | [MensajesInternacionalizacion](./MensajesInternacionalizacion) · [BolsaTrabajoV3](./BolsaTrabajoV3) · [Internacionalizacion](./Internacionalizacion) |
| Eventos | [Manejo de Eventos JSF](./Manejo%20de%20Eventos%20JSF) · [BolsaTrabajoV5](./BolsaTrabajoV5) |

### Spring

| Tema | Carpetas |
| --- | --- |
| Introducción a Spring Boot | [Spring Boot](./Spring%20Boot) · [InitializrSpringbootProject](./InitializrSpringbootProject) |
| Hola mundo con controlador | [holaMundoSpring](./holaMundoSpring) · [HolaMundoSpring2](./HolaMundoSpring2) · [HolaMundoSpringNetbeans](./HolaMundoSpringNetbeans) · [SpringNetbeans](./SpringNetbeans) |
| Spring MVC y Thymeleaf | [SpringMVC](./SpringMVC) · [HolaMundoThymeleaf](./HolaMundoThymeleaf) |
| Inversión de control | [InversionOfControl](./InversionOfControl) · [InversionOfControl2](./InversionOfControl2) |
| Lombok | [Lombok](./Lombok) |

### Proyectos

| Tema | Carpetas |
| --- | --- |
| Caja: cálculo de volumen | [Proyecto_Caja](./Proyecto_Caja) |
| Sistema de ventas | [Ventas](./Ventas) |
| Mundo PC | [MundoPC](./MundoPC) |
| Control de clientes (Servlets, JSP y MySQL) | [ControlClientes](./ControlClientes) |
| Utilidad para renombrar carpetas | [rename](./rename) |

### Recursos

| Tema | Carpetas |
| --- | --- |
| Conectores JDBC incluidos | [Resources](./Resources) |
| Cambiar de cuenta en Git | [GitCambioCuenta](./GitCambioCuenta) |

## Bases de datos

Los ejercicios de JDBC se conectan a un servidor local. Antes de ejecutarlos, ajusta la URL, el usuario y la contraseña en la clase `Conexion` de cada proyecto (o en la clase `Test`/`TestMySQL` en los de introducción).

| Motor | URL por defecto | Observaciones |
| --- | --- | --- |
| MySQL | `jdbc:mysql://localhost:3306/test` | Tablas `persona` y `usuario` |
| MySQL | `jdbc:mysql://localhost:3306/control_clientes` | Script en [ControlClientes/DB](./ControlClientes/DB/control_clientes.sql) |
| Oracle XE | `jdbc:oracle:thin:@localhost:1521:XE` | |

Maven descarga los conectores automáticamente.

## Documentación

- [Apuntes de Java](./docs/apuntes.md): teoría, fragmentos de código e imágenes por tema.
- [Guía de instalación](./docs/instalacion.md): JDK, entornos de desarrollo y bases de datos.
- [Índice TIOBE](https://www.tiobe.com/tiobe-index/): popularidad de los lenguajes de programación.
- [Diagrams.net](https://www.diagrams.net/): editor de diagramas en línea.
- [Música para programar](https://open.spotify.com/playlist/1UMfu4axebdOMeM996K0xP) en Spotify.

## Licencia

Distribuido bajo la licencia [MIT](./LICENCE). Creado por [Brian Marquez](https://github.com/brian-emarquez).

Si el repositorio te resulta útil, puedes dejar una estrella o [invitar un café](https://www.paypal.com/donate?hosted_button_id=98U3T62494H9Y).
