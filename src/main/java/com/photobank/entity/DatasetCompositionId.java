package com.photobank.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class DatasetCompositionId implements Serializable {

    @Column(name = "dataset_id")
    private Integer datasetId;

    @Column(name = "image_id")
    private Integer imageId;

    protected DatasetCompositionId() {}

    public DatasetCompositionId(Integer datasetId, Integer imageId) {
        this.datasetId = datasetId;
        this.imageId = imageId;
    }

    public Integer getDatasetId() { return datasetId; }
    public void setDatasetId(Integer datasetId) { this.datasetId = datasetId; }
    public Integer getImageId() { return imageId; }
    public void setImageId(Integer imageId) { this.imageId = imageId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DatasetCompositionId that)) return false;
        return Objects.equals(datasetId, that.datasetId) && Objects.equals(imageId, that.imageId);
    }

    @Override
    public int hashCode() { return Objects.hash(datasetId, imageId); }
}
