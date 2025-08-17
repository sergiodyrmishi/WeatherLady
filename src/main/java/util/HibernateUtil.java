package util;

import entity.Location;
import entity.WeatherData;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    // eshte nje objekt qe krijon dhe menaxhon sesionet ne hibernate
    // Nje sesion eshte nje lidhje me bazen e te dhenave dhe perdoret per te realizuar operacione si
    // save, update, delete ose search.

    // kur jan static nu kkan nevoj per krijim objektesh dmth.
    private static SessionFactory sessionFactory;

    // ky blloku static ekzekutohet vetem nje here kur inicializohet hibernate
    static {
        try {
            // thirrjen e metodes configure() per te lezuar file-in hibernate.cfg.xml
            // i cili permban te gjitha konfigurimet e hibernate
            sessionFactory = new Configuration().configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Location.class)
                    .addAnnotatedClass(WeatherData.class)
                    // kto rreshta shtojne klasat qe kane annotation si @Entity ose @Table
                    .buildSessionFactory();


        } catch (Throwable ex){
            throw new ExceptionInInitializerError(ex);

        }
    }
    // hapja e nje sessioni te ri
    public static Session getSession(){
        return sessionFactory.openSession();
    }

    // mbyllja e sessionit
    public static void shutdown() {
        sessionFactory.close();
    }
}
