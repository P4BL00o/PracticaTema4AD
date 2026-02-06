package es.studium.ProyectoTema4;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Clase Principal
 * Carga el contexto de Spring, obtiene el bean Casa
 * y muestra sus datos por consola.
 */
public class Principal
{
    public static void main(String[] args)
    {
        // Iniciamos el contexto indicando el fichero XML de configuración
        ApplicationContext appContext =
                new ClassPathXmlApplicationContext("beans.xml");

        // Obtenemos el bean 'casa' definido en beans.xml
        Casa miCasa = (Casa) appContext.getBean("casa");

        // Mostramos los datos por consola
        System.out.println("=== Datos de la Casa ===");
        System.out.println(miCasa);

        // Cierre del contexto
        ((ClassPathXmlApplicationContext) appContext).close();
    }
}