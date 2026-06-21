package com.photobank.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "Image_Tag")
public class ImageTag {

    @EmbeddedId
    private ImageTagId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("imageId")
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "image_id", nullable = false, foreignKey = @ForeignKey(name = "fk_imagetag_image"))
    private Image image;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("tagId")
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "tag_id", nullable = false, foreignKey = @ForeignKey(name = "fk_imagetag_tag"))
    private Tag tag;

    @Column(name = "assigned_date", nullable = false)
    private LocalDateTime assignedDate = LocalDateTime.now();

    protected ImageTag() {}

    public ImageTag(Image image, Tag tag) {
        this.image = image;
        this.tag = tag;
        this.id = new ImageTagId(image.getImageId(), tag.getTagId());
    }

    public ImageTagId getId() { return id; }
    public void setId(ImageTagId id) { this.id = id; }
    public Image getImage() { return image; }
    public void setImage(Image image) { this.image = image; }
    public Tag getTag() { return tag; }
    public void setTag(Tag tag) { this.tag = tag; }
    public LocalDateTime getAssignedDate() { return assignedDate; }
    public void setAssignedDate(LocalDateTime assignedDate) { this.assignedDate = assignedDate; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ImageTag imageTag)) return false;
        return Objects.equals(id, imageTag.id);
    }

    @Override
    public int hashCode() { return Objects.hashCode(id); }

    @Override
    public String toString() {
        return "ТегИзображения{" +
                "изображениеId=" + (id != null ? id.getImageId() : null) +
                ", тегId=" + (id != null ? id.getTagId() : null) +
                ", датаНазначения=" + assignedDate +
                '}';
    }
}
