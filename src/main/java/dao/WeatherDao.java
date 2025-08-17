package dao;

import entity.WeatherData;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class WeatherDao {
    // Nje klse dao (data acess object) sherben per te percaktuar cfare te dhenash duam te dergojm dhe
    // cfare te dhenash presim
    // metoda per te ruajtur nje objekt te tipit Weatherdata e databaze
    public void saveWeatherData (WeatherData weatherData){
        Session session = HibernateUtil.getSession();

        // nje transaction eshte nje grup operacionesh qe duhet te perfundojn te gjitha
        // me sukses ose te os behen fare. Nese ndodh nje problem gjate ekzekutimit athere duhet te anullohet transaksioni.
        // sigurojn konsistente dhe integritetin e te dhenave
        Transaction transaction = session.beginTransaction();
        session.persist(weatherData); // ruan objektin weatherData ne databaze
                                     // krijon nje rresht te ri ne tabele
        transaction.commit(); // eshte shum hap i rendesishem sepse siguron qe ndryshimet e bera jane ruajtur ne databaze



    }

}
