package com.photobank.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ImageTagId implements Serializable {

    @Column(name = "image_id")
    private Integer imageId;

    @Column(name = "tag_id")
    private Integer tagId;

    protected ImageTagId() {}

    public ImageTagId(Integer imageId, Integer tagId) {
        this.imageId = imageId;
        this.tagId = tagId;
    }

    public Integer getImageId() { return imageId; }
    public void setImageId(Integer imageId) { this.imageId = imageId; }
    public Integer getTagId() { return tagId; }
    public void setTagId(Integer tagId) { this.tagId = tagId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ImageTagId that)) return false;
        return Objects.equals(imageId, that.imageId) && Objects.equals(tagId, that.tagId);
    }

    @Override
    public int hashCode() { return Objects.hash(imageId, tagId); }
}
