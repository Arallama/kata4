# kata4

**Autor**<br>
  [Aray Castellano Tacoronte](https://github.com/Arallama)

1. **Objetivo de la entrega**<br>
  Proyecto realizado para la asignatura IS2 de la ULPGC, donde el objetivo es practicar la creación de un servicio web que calcula
  la serie de Fibonacci y la devuelve en formato JSON, separando la arquitectura (modelo, puertos y casos de uso)
  de la infraestructura (servidor web y serialización) mediante interfaces.

2. **Cómo compilar y ejecutar**<br>
  En IntelliJ IDEA: abrir la carpeta del proyecto y ejecutar Main con el botón run (▶) junto al método main.
  Maven necesita conexión a internet la primera vez para descargar las dependencias.
  El servidor queda escuchando en el puerto 8080 y se puede probar desde el navegador:<br>
  ```http://localhost:8080/fibonnaci?n=10```<br>
  Respuesta: ```{"values":[0,1,1,2,3,5,8,13,21,34]}```

3. **Dependencias y versión de JDK**<br>
  Gestor de dependencias: Maven<br>
  Dependencias:<br>
  Javalin 7.2.4 (```io.javalin:javalin```)<br>
  Gson 2.15.0 (```com.google.code.gson:gson```)<br>
  SLF4J Simple 2.0.20 (```org.slf4j:slf4j-simple```)<br>
  JDK: Oracle OpenJDK 27

4. **Estructura de la entrega y clases principales**<br>
```text
kata4/
├── src/main/java/software/ulpgc/katas/
│   ├── architecture/
│   │   ├── model/
│   │   │   └── Series.java
│   │   ├── ports/
│   │   │   ├── Input.java
│   │   │   ├── Output.java
│   │   │   └── SeriesSerializer.java
│   │   └── usercases/
│   │       ├── UseCase.java
│   │       └── CalculateFibonnaciSeriesUseCase.java
│   └── infraestructure/
│       ├── adapters/
│       │   ├── JavalinContextInput.java
│       │   └── JsonSeriesSerializer.java
│       └── Main.java
├── pom.xml
├── .gitignore
└── README.md
```
```Series```: Se trata de un ```record``` con ```values``` como atributo. El método ```put``` devuelve una nueva ```Series``` con el valor añadido, y ```first``` y ```last``` devuelven el primer y el último valor.<br>
```Input```: Interfaz con el método ```get```, que devuelve un parámetro que se puede leer como texto o como entero.<br>
```Output```: Interfaz con el método ```result```, que devuelve el resultado como texto.<br>
```SeriesSerializer```: Interfaz con el método ```serialize```, que convierte una ```Series``` en texto.<br>
```UseCase```: Interfaz con el método ```execute```, que recibe un ```Input``` y devuelve un ```Output```.<br>
```CalculateFibonnaciSeriesUseCase```: Implementa ```UseCase```. Lee el parámetro ```n```, calcula los ```n``` primeros términos de la serie y devuelve el resultado serializado.<br>
```JavalinContextInput```: Implementa ```Input``` leyendo los parámetros de la petición HTTP desde el ```Context``` de Javalin.<br>
```JsonSeriesSerializer```: Implementa ```SeriesSerializer``` usando Gson para generar el JSON.<br>
```Main```: Arranca el servidor Javalin en el puerto 8080, define la ruta ```/fibonnaci``` y ejecuta el caso de uso en cada petición.<br>

5. **Flujo Git usado**<br>
  Ramas: ```master```.
  Proceso: el trabajo y los commits se realizaron directamente en ```master```, y se hizo un push al GitHub de la rama.

6. **Video Explicativo**<br>
  https://youtu.be/AT9mtLnvj9s
