package org.example.utils;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Proporciona una instancia única (Singleton) de la SessionFactory de Hibernate.
 * Se encarga de configurar y construir la SessionFactory a partir del archivo
 * de configuración de Hibernate y las variables de entorno.
 */
public class DataProvider {

    private static SessionFactory sessionFactory = null;

    private DataProvider() {
        // Constructor privado para evitar la instanciación.
    }

    /**
     * Devuelve la instancia Singleton de SessionFactory.
     * Si la SessionFactory no ha sido inicializada, la crea utilizando la configuración
     * de hibernate.cfg.xml y las credenciales de la base de datos de las variables de entorno.
     * @return La instancia de SessionFactory.
     */
    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            var configuration = new Configuration().configure();
            configuration.setProperty("hibernate.connection.username", System.getenv("DB_USER"));
            configuration.setProperty("hibernate.connection.password", System.getenv("DB_PASSWORD"));
            sessionFactory = configuration.buildSessionFactory();
        }
        return sessionFactory;
    }
}
