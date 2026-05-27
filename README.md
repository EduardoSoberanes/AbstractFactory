
# Patrón de Diseño: Abstrac Factory


Este proyecto es una implementación práctica del patrón de diseño Abstract Factory (Fábrica de Fabricas) en Java.

## Descripción
El patrón Abstract Factory proporciona una interfaz para crear familias de objetos relacionados o dependientes sin especificar sus clases concretas. A diferencia de otros patrones de creación, este permite gestionar conjuntos de productos que deben trabajar juntos, asegurando la consistencia entre ellos dentro de un ecosistema desacoplado. En este ejemplo, el proyecto demuestra cómo gestionar diferentes familias de productos de computadoras y sus usos asociados (por ejemplo, tipos de monitor y uso del mismo) utilizando una estructura flexible.

## Estructura del Proyecto
- com.educode.apps.Main: Clase principal que ejecuta la demostración.

- com.educode.apps.factories: Contiene la interfaz creadora y sus implementaciones concretas para los diferentes usos del producto.

- com.educode.apps.products: Contiene las interfaces creadoras y sus implementaciones concretas para los diferentes componentes de la computadora. 

- com.educode.apps.client: Contiene al cliente que utilizara las fabricas para crear las computadoras con sus respectivos productos.

## Requisitos
- Java Development Kit (JDK) 8 o superior

- Apache Maven

## Cómo compilar y ejecutar
1. Compilar el proyecto  
   Para generar el archivo .jar, abre una terminal en la raíz del proyecto y ejecuta en la terminal:

``mvn clean package``

2. Ejecutar el proyecto  
   Una vez compilado, puedes ejecutar el JAR resultante:

``java -jar target/AbstractFactory-1.0-SNAPSHOT.jar``
### Estructura del pom.xml (Configuración necesaria)
Para que el archivo sea ejecutable, asegúrate de tener configurado el plugin en tu pom.xml:
```xml
<build> 
    <plugins>
        <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-jar-plugin</artifactId>
            <version>3.3.0</version>
            <configuration>
                <archive>
                    <manifest>
                        <mainClass>com.educode.apps.Main</mainClass>
                    </manifest>
                </archive>
            </configuration>
        </plugin>
    </plugins>
</build>
``` 

## Autor
Proyecto desarrollado por Eduardo Soberanes.
