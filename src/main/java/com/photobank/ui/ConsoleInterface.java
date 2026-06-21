package com.photobank.ui;

import com.photobank.entity.*;
import com.photobank.repository.DomainRepository;
import com.photobank.repository.GenericRepository;
import com.photobank.service.BusinessQueryService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class ConsoleInterface {

    private static final BigDecimal DECIMAL_10_2_MAX = new BigDecimal("99999999.99");
    private static final BigDecimal DECIMAL_12_2_MAX = new BigDecimal("9999999999.99");

    private final Scanner scanner = new Scanner(System.in);
    private final BusinessQueryService business = new BusinessQueryService();
    private final DomainRepository domain = new DomainRepository();

    private final GenericRepository<User, Integer> users = new GenericRepository<>(User.class);
    private final GenericRepository<License, Integer> licenses = new GenericRepository<>(License.class);
    private final GenericRepository<Tag, Integer> tags = new GenericRepository<>(Tag.class);
    private final GenericRepository<Image, Integer> images = new GenericRepository<>(Image.class);
    private final GenericRepository<Dataset, Integer> datasets = new GenericRepository<>(Dataset.class);
    private final GenericRepository<com.photobank.entity.Annotation, Integer> annotations =
            new GenericRepository<>(com.photobank.entity.Annotation.class);
    private final GenericRepository<Sale, Integer> sales = new GenericRepository<>(Sale.class);
    private final GenericRepository<Royalty, Integer> royalties = new GenericRepository<>(Royalty.class);

    public void run() {
        while (true) {
            System.out.println();
            System.out.println("=== Маркетплейс датасетов изображений ===");
            System.out.println("1. CRUD");
            System.out.println("2. Операции со связями и бизнес-операции");
            System.out.println("3. Бизнес-запросы");
            System.out.println("0. Выход");

            switch (readInt("Выберите пункт: ")) {
                case 1 -> crudMenu();
                case 2 -> operationsMenu();
                case 3 -> businessMenu();
                case 0 -> { return; }
                default -> System.out.println("Неизвестный пункт меню");
            }
        }
    }

    private void crudMenu() {
        while (true) {
            System.out.println();
            System.out.println("CRUD-сущности:");
            System.out.println("1. Пользователь");
            System.out.println("2. Лицензия");
            System.out.println("3. Тег");
            System.out.println("4. Изображение");
            System.out.println("5. Датасет");
            System.out.println("6. Аннотация");
            System.out.println("7. Продажа");
            System.out.println("8. Роялти");
            System.out.println("0. Назад");
            int entity = readInt("Сущность: ");
            if (entity == 0) return;
            crudAction(entity);
        }
    }

    private void crudAction(int entity) {
        System.out.println("1. Показать все");
        System.out.println("2. Найти по id");
        System.out.println("3. Создать");
        System.out.println("4. Обновить");
        System.out.println("5. Удалить");
        int action = readInt("Действие: ");
        try {
            switch (action) {
                case 1 -> listAll(entity);
                case 2 -> findById(entity);
                case 3 -> create(entity);
                case 4 -> update(entity);
                case 5 -> delete(entity);
                default -> System.out.println("Неизвестное действие");
            }
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void operationsMenu() {
        while (true) {
            System.out.println();
            System.out.println("Операции:");
            System.out.println("1. Назначить тег изображению");
            System.out.println("2. Добавить изображение в датасет");
            System.out.println("3. Опубликовать датасет");
            System.out.println("4. Создать оплаченную продажу и роялти");
            System.out.println("0. Назад");

            try {
                switch (readInt("Выберите пункт: ")) {
                    case 1 -> {
                        domain.assignTagToImage(readInt("ID изображения: "), readInt("ID тега: "));
                        System.out.println("Тег назначен");
                    }
                    case 2 -> {
                        domain.addImageToDataset(readInt("ID датасета: "), readInt("ID изображения: "));
                        System.out.println("Изображение добавлено");
                    }
                    case 3 -> {
                        domain.publishDataset(readInt("ID датасета: "));
                        System.out.println("Датасет опубликован");
                    }
                    case 4 -> {
                        int id = domain.createPaidSaleWithRoyalty(
                                readInt("ID покупателя: "),
                                readInt("ID датасета: "),
                                readInt("ID лицензии: "),
                                readLine("Название продажи: "),
                                readMoney("Сумма сделки: ", DECIMAL_12_2_MAX),
                                readPercent("Процент роялти: ")
                        );
                        System.out.println("Создана продажа id=" + id);
                    }
                    case 0 -> { return; }
                    default -> System.out.println("Неизвестный пункт меню");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void businessMenu() {
        while (true) {
            System.out.println();
            System.out.println("Бизнес-запросы:");
            System.out.println("1. Выручка по датасетам");
            System.out.println("2. Топ фотографов по роялти");
            System.out.println("3. Количество изображений по форматам");
            System.out.println("4. Популярные теги");
            System.out.println("5. Состав датасетов");
            System.out.println("6. Неоплаченные роялти");
            System.out.println("7. Выполнить все");
            System.out.println("0. Назад");

            switch (readInt("Выберите пункт: ")) {
                case 1 -> business.revenueByDataset();
                case 2 -> business.topPhotographersByRoyalty();
                case 3 -> business.imageCountByFormat();
                case 4 -> business.popularTags();
                case 5 -> business.datasetContent();
                case 6 -> business.unpaidRoyalties();
                case 7 -> business.runAll();
                case 0 -> { return; }
                default -> System.out.println("Неизвестный пункт меню");
            }
        }
    }

    private void listAll(int entity) {
        switch (entity) {
            case 1 -> print(users.findAll());
            case 2 -> print(licenses.findAll());
            case 3 -> print(tags.findAll());
            case 4 -> print(images.findAll());
            case 5 -> print(datasets.findAll());
            case 6 -> print(annotations.findAll());
            case 7 -> print(sales.findAll());
            case 8 -> print(royalties.findAll());
            default -> System.out.println("Неизвестная сущность");
        }
    }

    private void findById(int entity) {
        int id = readInt("ID: ");
        Optional<?> found = switch (entity) {
            case 1 -> users.findById(id);
            case 2 -> licenses.findById(id);
            case 3 -> tags.findById(id);
            case 4 -> images.findById(id);
            case 5 -> datasets.findById(id);
            case 6 -> annotations.findById(id);
            case 7 -> sales.findById(id);
            case 8 -> royalties.findById(id);
            default -> Optional.empty();
        };
        System.out.println(found.map(Object::toString).orElse("Запись не найдена"));
    }

    private void create(int entity) {
        switch (entity) {
            case 1 -> System.out.println(users.save(new User(
                    readLine("Имя: "), readLine("Роль (photographer/customer/admin): "), readLine("Платежные данные: "))));
            case 2 -> System.out.println(licenses.save(new License(
                    readLine("Название лицензии: "), readLine("Условия: "), readInt("Срок действия в днях: "))));
            case 3 -> System.out.println(tags.save(new Tag(readLine("Название тега: "))));
            case 4 -> System.out.println(images.save(new Image(
                    require(users, readInt("ID пользователя: "), "Пользователь"),
                    readLine("Путь к файлу: "),
                    readLong("Размер файла: "),
                    readLine("Формат (JPEG/PNG/DICOM/TIFF/WEBP): "))));
            case 5 -> System.out.println(datasets.save(new Dataset(
                    require(users, readInt("ID владельца: "), "Пользователь"),
                    readLine("Название: "),
                    readLine("Описание: "),
                    readLine("Статус (draft/published/archived): "),
                    readMoney("Общая стоимость: ", DECIMAL_10_2_MAX))));
            case 6 -> System.out.println(annotations.save(new com.photobank.entity.Annotation(
                    require(images, readInt("ID изображения: "), "Изображение"),
                    readLine("Тип объекта: "),
                    readLine("Координаты: "))));
            case 7 -> System.out.println(sales.save(new Sale(
                    optional(users, readInt("ID покупателя (0 для null): ")),
                    readLine("Название продажи: "),
                    readLine("Описание: "),
                    readMoney("Сумма сделки: ", DECIMAL_12_2_MAX),
                    readLine("Статус оплаты (pending/paid/cancelled): "),
                    optional(datasets, readInt("ID датасета (0 для null): ")),
                    optional(licenses, readInt("ID лицензии (0 для null): ")))));
            case 8 -> {
                Royalty royalty = new Royalty(
                        require(users, readInt("ID автора: "), "Пользователь"),
                        require(sales, readInt("ID продажи: "), "Продажа"),
                        readMoney("Сумма: ", DECIMAL_10_2_MAX),
                        readLine("Статус (accrued/paid/cancelled): "));
                if ("paid".equals(royalty.getStatus())) {
                    royalty.setActualPaymentDate(LocalDateTime.now());
                }
                System.out.println(royalties.save(royalty));
            }
            default -> System.out.println("Неизвестная сущность");
        }
    }

    private void update(int entity) {
        int id = readInt("ID: ");
        switch (entity) {
            case 1 -> {
                User user = require(users, id, "Пользователь");
                user.setName(readLine("Имя [" + user.getName() + "]: ", user.getName()));
                user.setRole(readLine("Роль [" + user.getRole() + "]: ", user.getRole()));
                user.setPaymentDetails(readLine("Платежные данные [" + nullToEmpty(user.getPaymentDetails()) + "]: ", user.getPaymentDetails()));
                System.out.println(users.update(user));
            }
            case 2 -> {
                License license = require(licenses, id, "Лицензия");
                license.setLicenseName(readLine("Название [" + license.getLicenseName() + "]: ", license.getLicenseName()));
                license.setTermsDescription(readLine("Условия [" + nullToEmpty(license.getTermsDescription()) + "]: ", license.getTermsDescription()));
                license.setValidityDays(readInt("Срок действия в днях [" + license.getValidityDays() + "]: ", license.getValidityDays()));
                System.out.println(licenses.update(license));
            }
            case 3 -> {
                Tag tag = require(tags, id, "Тег");
                tag.setTagName(readLine("Название [" + tag.getTagName() + "]: ", tag.getTagName()));
                System.out.println(tags.update(tag));
            }
            case 4 -> {
                Image image = require(images, id, "Изображение");
                image.setFilePath(readLine("Путь [" + image.getFilePath() + "]: ", image.getFilePath()));
                image.setFileSize(readLong("Размер [" + image.getFileSize() + "]: ", image.getFileSize()));
                image.setFormat(readLine("Формат [" + image.getFormat() + "]: ", image.getFormat()));
                if (readBoolean("Поставить дату модерации сейчас?")) {
                    image.setModerationDate(LocalDateTime.now());
                }
                System.out.println(images.update(image));
            }
            case 5 -> {
                Dataset dataset = require(datasets, id, "Датасет");
                dataset.setName(readLine("Название [" + dataset.getName() + "]: ", dataset.getName()));
                dataset.setDescription(readLine("Описание [" + nullToEmpty(dataset.getDescription()) + "]: ", dataset.getDescription()));
                dataset.setStatus(readLine("Статус [" + dataset.getStatus() + "]: ", dataset.getStatus()));
                dataset.setTotalCost(readMoney("Общая стоимость [" + dataset.getTotalCost() + "]: ", DECIMAL_10_2_MAX, dataset.getTotalCost()));
                System.out.println(datasets.update(dataset));
            }
            case 6 -> {
                com.photobank.entity.Annotation annotation = require(annotations, id, "Аннотация");
                annotation.setObjectType(readLine("Тип объекта [" + annotation.getObjectType() + "]: ", annotation.getObjectType()));
                annotation.setCoordinates(readLine("Координаты [" + annotation.getCoordinates() + "]: ", annotation.getCoordinates()));
                System.out.println(annotations.update(annotation));
            }
            case 7 -> {
                Sale sale = require(sales, id, "Продажа");
                sale.setSaleName(readLine("Название продажи [" + sale.getSaleName() + "]: ", sale.getSaleName()));
                sale.setSaleDescription(readLine("Описание [" + nullToEmpty(sale.getSaleDescription()) + "]: ", sale.getSaleDescription()));
                sale.setDealAmount(readMoney("Сумма сделки [" + sale.getDealAmount() + "]: ", DECIMAL_12_2_MAX, sale.getDealAmount()));
                sale.setPaymentStatus(readLine("Статус [" + sale.getPaymentStatus() + "]: ", sale.getPaymentStatus()));
                System.out.println(sales.update(sale));
            }
            case 8 -> {
                Royalty royalty = require(royalties, id, "Роялти");
                royalty.setAmount(readMoney("Сумма [" + royalty.getAmount() + "]: ", DECIMAL_10_2_MAX, royalty.getAmount()));
                royalty.setStatus(readLine("Статус [" + royalty.getStatus() + "]: ", royalty.getStatus()));
                if ("paid".equals(royalty.getStatus())) {
                    royalty.setActualPaymentDate(LocalDateTime.now());
                }
                System.out.println(royalties.update(royalty));
            }
            default -> System.out.println("Неизвестная сущность");
        }
    }

    private void delete(int entity) {
        int id = readInt("ID: ");
        boolean deleted = switch (entity) {
            case 1 -> users.deleteById(id);
            case 2 -> licenses.deleteById(id);
            case 3 -> tags.deleteById(id);
            case 4 -> images.deleteById(id);
            case 5 -> datasets.deleteById(id);
            case 6 -> annotations.deleteById(id);
            case 7 -> sales.deleteById(id);
            case 8 -> royalties.deleteById(id);
            default -> false;
        };
        System.out.println(deleted ? "Удалено" : "Запись не найдена");
    }

    private <T> T require(GenericRepository<T, Integer> repo, int id, String label) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException(label + " id=" + id + " не найден"));
    }

    private <T> T optional(GenericRepository<T, Integer> repo, int id) {
        return id == 0 ? null : require(repo, id, "Сущность");
    }

    private void print(List<?> values) {
        if (values.isEmpty()) {
            System.out.println("(пусто)");
            return;
        }
        values.forEach(System.out::println);
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private String readLine(String prompt, String defaultValue) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? defaultValue : value;
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число");
            }
        }
    }

    private int readInt(String prompt, int defaultValue) {
        String value = readLine(prompt);
        if (value.isEmpty()) return defaultValue;
        return Integer.parseInt(value);
    }

    private long readLong(String prompt) {
        while (true) {
            try {
                return Long.parseLong(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число");
            }
        }
    }

    private long readLong(String prompt, long defaultValue) {
        String value = readLine(prompt);
        if (value.isEmpty()) return defaultValue;
        return Long.parseLong(value);
    }

    private BigDecimal readDecimal(String prompt) {
        while (true) {
            try {
                return new BigDecimal(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Введите десятичное число");
            }
        }
    }

    private BigDecimal readDecimal(String prompt, BigDecimal defaultValue) {
        String value = readLine(prompt);
        if (value.isEmpty()) return defaultValue;
        return new BigDecimal(value);
    }

    private BigDecimal readMoney(String prompt, BigDecimal maxValue) {
        while (true) {
            BigDecimal value = readDecimal(prompt).setScale(2, RoundingMode.HALF_UP);
            if (isValidMoney(value, maxValue)) {
                return value;
            }
            System.out.println("Значение должно быть от 0.00 до " + maxValue);
        }
    }

    private BigDecimal readMoney(String prompt, BigDecimal maxValue, BigDecimal defaultValue) {
        while (true) {
            String raw = readLine(prompt);
            if (raw.isEmpty()) {
                return defaultValue;
            }
            try {
                BigDecimal value = new BigDecimal(raw).setScale(2, RoundingMode.HALF_UP);
                if (isValidMoney(value, maxValue)) {
                    return value;
                }
                System.out.println("Значение должно быть от 0.00 до " + maxValue);
            } catch (NumberFormatException e) {
                System.out.println("Введите десятичное число");
            }
        }
    }

    private BigDecimal readPercent(String prompt) {
        while (true) {
            BigDecimal value = readDecimal(prompt);
            if (value.compareTo(BigDecimal.ZERO) >= 0 && value.compareTo(BigDecimal.valueOf(100)) <= 0) {
                return value;
            }
            System.out.println("Процент должен быть от 0 до 100");
        }
    }

    private boolean isValidMoney(BigDecimal value, BigDecimal maxValue) {
        return value.compareTo(BigDecimal.ZERO) >= 0 && value.compareTo(maxValue) <= 0;
    }

    private boolean readBoolean(String prompt) {
        String value = readLine(prompt + " (д/Н): ");
        return value.equalsIgnoreCase("д") || value.equalsIgnoreCase("да")
                || value.equalsIgnoreCase("y") || value.equalsIgnoreCase("yes");
    }

    private String nullToEmpty(String value) {
        return value == null ? "" : value;
    }
}
