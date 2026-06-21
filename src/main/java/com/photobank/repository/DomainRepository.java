package com.photobank.repository;

import com.photobank.entity.*;
import com.photobank.util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DomainRepository {

    public void assignTagToImage(int imageId, int tagId) {
        executeInTransaction(em -> {
            Image image = require(em, Image.class, imageId, "Изображение");
            Tag tag = require(em, Tag.class, tagId, "Тег");
            ImageTagId id = new ImageTagId(imageId, tagId);
            if (em.find(ImageTag.class, id) == null) {
                em.persist(new ImageTag(image, tag));
            }
        });
    }

    public void addImageToDataset(int datasetId, int imageId) {
        executeInTransaction(em -> {
            Dataset dataset = require(em, Dataset.class, datasetId, "Датасет");
            Image image = require(em, Image.class, imageId, "Изображение");
            DatasetCompositionId id = new DatasetCompositionId(datasetId, imageId);
            if (em.find(DatasetComposition.class, id) == null) {
                em.persist(new DatasetComposition(dataset, image));
            }
        });
    }

    public void publishDataset(int datasetId) {
        executeInTransaction(em -> {
            Dataset dataset = require(em, Dataset.class, datasetId, "Датасет");
            dataset.setStatus("published");
        });
    }

    public int createPaidSaleWithRoyalty(int buyerId, int datasetId, int licenseId,
                                         String saleName, BigDecimal dealAmount, BigDecimal royaltyPercent) {
        final int[] saleId = new int[1];
        executeInTransaction(em -> {
            User buyer = require(em, User.class, buyerId, "Покупатель");
            Dataset dataset = require(em, Dataset.class, datasetId, "Датасет");
            License license = require(em, License.class, licenseId, "Лицензия");

            Sale sale = new Sale(buyer, saleName, "Console sale", dealAmount, "paid", dataset, license);
            em.persist(sale);
            em.flush();
            saleId[0] = sale.getSaleId();

            BigDecimal royaltyAmount = dealAmount
                    .multiply(royaltyPercent)
                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            em.persist(new Royalty(dataset.getUser(), sale, royaltyAmount, "accrued"));
        });
        return saleId[0];
    }

    private <T> T require(EntityManager em, Class<T> type, Object id, String label) {
        T entity = em.find(type, id);
        if (entity == null) {
            throw new IllegalArgumentException(label + " id=" + id + " не найден");
        }
        return entity;
    }

    private void executeInTransaction(TransactionAction action) {
        EntityManager em = HibernateUtil.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            action.execute(em);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @FunctionalInterface
    private interface TransactionAction {
        void execute(EntityManager em);
    }
}
