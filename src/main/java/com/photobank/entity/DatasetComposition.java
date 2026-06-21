package com.photobank.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.Objects;

@Entity
@Table(name = "Dataset_Composition")
public class DatasetComposition {

    @EmbeddedId
    private DatasetCompositionId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("datasetId")
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "dataset_id", nullable = false, foreignKey = @ForeignKey(name = "fk_datasetcomp_dataset"))
    private Dataset dataset;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("imageId")
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "image_id", nullable = false, foreignKey = @ForeignKey(name = "fk_datasetcomp_image"))
    private Image image;

    protected DatasetComposition() {}

    public DatasetComposition(Dataset dataset, Image image) {
        this.dataset = dataset;
        this.image = image;
        this.id = new DatasetCompositionId(dataset.getDatasetId(), image.getImageId());
    }

    public DatasetCompositionId getId() { return id; }
    public void setId(DatasetCompositionId id) { this.id = id; }
    public Dataset getDataset() { return dataset; }
    public void setDataset(Dataset dataset) { this.dataset = dataset; }
    public Image getImage() { return image; }
    public void setImage(Image image) { this.image = image; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DatasetComposition that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() { return Objects.hashCode(id); }

    @Override
    public String toString() {
        return "СоставДатасета{" +
                "датасетId=" + (id != null ? id.getDatasetId() : null) +
                ", изображениеId=" + (id != null ? id.getImageId() : null) +
                '}';
    }
}
