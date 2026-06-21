package com.photobank.util;

import com.photobank.entity.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.List;

public final class DataSeeder {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private DataSeeder() {}

    public static void seed() {
        EntityManager em = HibernateUtil.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Long userCount = em.createQuery("SELECT COUNT(u) FROM AppUser u", Long.class).getSingleResult();
            if (userCount > 0) {
                tx.commit();
                return;
            }

            User photographer1 = new User("Anna Volnova", "photographer", "bank: ANNA-001");
            User photographer2 = new User("Mikhail Orlov", "photographer", "bank: MIKH-002");
            User customer1 = new User("Vision Lab", "customer", "card: **** 1042");
            User customer2 = new User("MedScan AI", "customer", "invoice account");
            User admin = new User("System Admin", "admin", null);
            List.of(photographer1, photographer2, customer1, customer2, admin).forEach(em::persist);

            License standard = new License("Standard ML", "Training and internal evaluation", 365);
            License medical = new License("Medical Research", "Research use for medical image analysis", 730);
            License commercial = new License("Commercial Extended", "Commercial product use", 1095);
            List.of(standard, medical, commercial).forEach(em::persist);

            Tag urban = new Tag("urban");
            Tag people = new Tag("people");
            Tag medicalTag = new Tag("medical");
            Tag satellite = new Tag("satellite");
            List.of(urban, people, medicalTag, satellite).forEach(em::persist);

            em.flush();

            Image img1 = new Image(photographer1, "/data/images/city_001.jpeg", 2_450_000L, "JPEG");
            Image img2 = new Image(photographer1, "/data/images/crowd_002.png", 3_100_000L, "PNG");
            Image img3 = new Image(photographer2, "/data/images/scan_010.dcm", 25_000_000L, "DICOM");
            Image img4 = new Image(photographer2, "/data/images/sat_200.tiff", 48_000_000L, "TIFF");
            List.of(img1, img2, img3, img4).forEach(em::persist);

            Dataset cityDataset = new Dataset(photographer1, "Urban People Dataset",
                    "Street and crowd photos for CV training", "published", new BigDecimal("1200.00"));
            Dataset medicalDataset = new Dataset(photographer2, "Medical Scan Dataset",
                    "Annotated DICOM scans", "published", new BigDecimal("4500.00"));
            Dataset satelliteDataset = new Dataset(photographer2, "Satellite Landmarks",
                    "High resolution remote sensing images", "draft", new BigDecimal("2800.00"));
            List.of(cityDataset, medicalDataset, satelliteDataset).forEach(em::persist);

            em.flush();

            em.persist(new ImageTag(img1, urban));
            em.persist(new ImageTag(img2, urban));
            em.persist(new ImageTag(img2, people));
            em.persist(new ImageTag(img3, medicalTag));
            em.persist(new ImageTag(img4, satellite));

            em.persist(new Annotation(img2, "person", "[[10,20],[140,220]]"));
            em.persist(new Annotation(img3, "lesion", "{\"x\":42,\"y\":88,\"w\":31,\"h\":27}"));

            em.persist(new DatasetComposition(cityDataset, img1));
            em.persist(new DatasetComposition(cityDataset, img2));
            em.persist(new DatasetComposition(medicalDataset, img3));
            em.persist(new DatasetComposition(satelliteDataset, img4));

            Sale sale1 = new Sale(customer1, "Urban license deal", "Dataset plus standard license",
                    new BigDecimal("1500.00"), "paid", cityDataset, standard);
            Sale sale2 = new Sale(customer2, "Medical research deal", "Medical dataset with research terms",
                    new BigDecimal("6000.00"), "paid", medicalDataset, medical);
            Sale sale3 = new Sale(customer1, "Commercial license reservation", "Pending commercial license",
                    new BigDecimal("3000.00"), "pending", null, commercial);
            List.of(sale1, sale2, sale3).forEach(em::persist);

            em.flush();

            em.persist(new Royalty(photographer1, sale1, new BigDecimal("300.00"), "accrued"));
            em.persist(new Royalty(photographer2, sale2, new BigDecimal("1200.00"), "accrued"));

            tx.commit();
            log.info("Initial image marketplace data added");
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
}
