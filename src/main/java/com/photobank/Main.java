package com.photobank;

import com.photobank.ui.ConsoleInterface;
import com.photobank.util.DataSeeder;
import com.photobank.util.HibernateUtil;

public class Main {

    public static void main(String[] args) {
        try {
            HibernateUtil.getEntityManagerFactory();
            DataSeeder.seed();
            System.out.println("Hibernate инициализирован. Схема готова, тестовые данные загружены.");
            new ConsoleInterface().run();
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        } finally {
            HibernateUtil.close();
            System.out.println("Hibernate закрыт.");
        }
    }
}
