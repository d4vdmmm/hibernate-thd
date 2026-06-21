package com.photobank.service;

import com.photobank.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.util.List;

public class BusinessQueryService {

    public void revenueByDataset() {
        printHeader("Выручка по датасетам");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> rows = em.createQuery("""
                    SELECT d.datasetId, d.name, COUNT(s), COALESCE(SUM(s.dealAmount), 0)
                    FROM Dataset d
                    LEFT JOIN Sale s ON s.dataset = d AND s.paymentStatus = 'paid'
                    GROUP BY d.datasetId, d.name
                    ORDER BY COALESCE(SUM(s.dealAmount), 0) DESC
                    """, Object[].class).getResultList();
            System.out.printf("%-5s %-24s %-8s %-12s%n", "ID", "Датасет", "Продажи", "Выручка");
            rows.forEach(r -> System.out.printf("%-5s %-24s %-8s %-12s%n", r[0], r[1], r[2], r[3]));
        }
    }

    public void topPhotographersByRoyalty() {
        printHeader("Топ фотографов по роялти");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> rows = em.createQuery("""
                    SELECT u.userId, u.name, COALESCE(SUM(r.amount), 0)
                    FROM AppUser u
                    LEFT JOIN Royalty r ON r.author = u AND r.status <> 'cancelled'
                    WHERE u.role = 'photographer'
                    GROUP BY u.userId, u.name
                    ORDER BY COALESCE(SUM(r.amount), 0) DESC
                    """, Object[].class).getResultList();
            System.out.printf("%-5s %-24s %-12s%n", "ID", "Фотограф", "Роялти");
            rows.forEach(r -> System.out.printf("%-5s %-24s %-12s%n", r[0], r[1], r[2]));
        }
    }

    public void imageCountByFormat() {
        printHeader("Количество изображений по форматам");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> rows = em.createQuery("""
                    SELECT i.format, COUNT(i), COALESCE(SUM(i.fileSize), 0)
                    FROM Image i
                    GROUP BY i.format
                    ORDER BY COUNT(i) DESC
                    """, Object[].class).getResultList();
            System.out.printf("%-8s %-8s %-14s%n", "Формат", "Кол-во", "Всего байт");
            rows.forEach(r -> System.out.printf("%-8s %-8s %-14s%n", r[0], r[1], r[2]));
        }
    }

    public void popularTags() {
        printHeader("Популярные теги");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> rows = em.createQuery("""
                    SELECT t.tagName, COUNT(it)
                    FROM Tag t
                    LEFT JOIN ImageTag it ON it.tag = t
                    GROUP BY t.tagName
                    ORDER BY COUNT(it) DESC, t.tagName
                    """, Object[].class).getResultList();
            System.out.printf("%-24s %-8s%n", "Тег", "Кол-во");
            rows.forEach(r -> System.out.printf("%-24s %-8s%n", r[0], r[1]));
        }
    }

    public void datasetContent() {
        printHeader("Состав датасетов");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> rows = em.createQuery("""
                    SELECT d.datasetId, d.name, COUNT(dc.image), COALESCE(SUM(dc.image.fileSize), 0)
                    FROM Dataset d
                    LEFT JOIN DatasetComposition dc ON dc.dataset = d
                    GROUP BY d.datasetId, d.name
                    ORDER BY d.datasetId
                    """, Object[].class).getResultList();
            System.out.printf("%-5s %-24s %-8s %-14s%n", "ID", "Датасет", "Кол-во", "Байты");
            rows.forEach(r -> System.out.printf("%-5s %-24s %-8s %-14s%n", r[0], r[1], r[2], r[3]));
        }
    }

    public void unpaidRoyalties() {
        printHeader("Неоплаченные роялти");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> rows = em.createQuery("""
                    SELECT r.royaltyId, r.author.name, r.sale.saleName, r.amount, r.status
                    FROM Royalty r
                    WHERE r.status = 'accrued'
                    ORDER BY r.amount DESC
                    """, Object[].class).getResultList();
            System.out.printf("%-5s %-20s %-24s %-12s %-10s%n", "ID", "Автор", "Продажа", "Сумма", "Статус");
            rows.forEach(r -> System.out.printf("%-5s %-20s %-24s %-12s %-10s%n", r[0], r[1], r[2], r[3], r[4]));
        }
    }

    public void runAll() {
        revenueByDataset();
        topPhotographersByRoyalty();
        imageCountByFormat();
        popularTags();
        datasetContent();
        unpaidRoyalties();
    }

    private void printHeader(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
