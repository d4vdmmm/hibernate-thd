package com.photobank.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "Annotation")
public class Annotation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "annotation_id")
    private Integer annotationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "image_id", nullable = false, foreignKey = @ForeignKey(name = "fk_annotation_image"))
    private Image image;

    @Column(name = "object_type", nullable = false, length = 50)
    private String objectType;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String coordinates;

    @Column(name = "creation_date", nullable = false)
    private LocalDateTime creationDate = LocalDateTime.now();

    protected Annotation() {}

    public Annotation(Image image, String objectType, String coordinates) {
        this.image = image;
        this.objectType = objectType;
        this.coordinates = coordinates;
    }

    public Integer getAnnotationId() { return annotationId; }
    public void setAnnotationId(Integer annotationId) { this.annotationId = annotationId; }
    public Image getImage() { return image; }
    public void setImage(Image image) { this.image = image; }
    public String getObjectType() { return objectType; }
    public void setObjectType(String objectType) { this.objectType = objectType; }
    public String getCoordinates() { return coordinates; }
    public void setCoordinates(String coordinates) { this.coordinates = coordinates; }
    public LocalDateTime getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDateTime creationDate) { this.creationDate = creationDate; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Annotation that)) return false;
        return Objects.equals(annotationId, that.annotationId);
    }

    @Override
    public int hashCode() { return Objects.hashCode(annotationId); }

    @Override
    public String toString() {
        return "Аннотация{" +
                "id=" + annotationId +
                ", изображениеId=" + (image != null ? image.getImageId() : null) +
                ", типОбъекта='" + objectType + '\'' +
                ", координаты='" + coordinates + '\'' +
                '}';
    }
}
