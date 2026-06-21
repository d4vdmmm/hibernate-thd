package com.photobank.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "Image")
@Check(constraints = "file_size > 0 and format in ('JPEG', 'PNG', 'DICOM', 'TIFF', 'WEBP')")
public class Image {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "image_id")
    private Integer imageId;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_image_user"))
    private User user;

    @Column(name = "file_path", nullable = false, length = 512)
    private String filePath;

    @Column(name = "file_size")
    private Long fileSize;

    @Column(nullable = false, length = 10)
    private String format;

    @Column(name = "upload_date", nullable = false)
    private LocalDateTime uploadDate = LocalDateTime.now();

    @Column(name = "moderation_date")
    private LocalDateTime moderationDate;

    protected Image() {}

    public Image(User user, String filePath, Long fileSize, String format) {
        this.user = user;
        this.filePath = filePath;
        this.fileSize = fileSize;
        this.format = format;
    }

    public Integer getImageId() { return imageId; }
    public void setImageId(Integer imageId) { this.imageId = imageId; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }
    public Long getFileSize() { return fileSize; }
    public void setFileSize(Long fileSize) { this.fileSize = fileSize; }
    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }
    public LocalDateTime getUploadDate() { return uploadDate; }
    public void setUploadDate(LocalDateTime uploadDate) { this.uploadDate = uploadDate; }
    public LocalDateTime getModerationDate() { return moderationDate; }
    public void setModerationDate(LocalDateTime moderationDate) { this.moderationDate = moderationDate; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Image image)) return false;
        return Objects.equals(imageId, image.imageId);
    }

    @Override
    public int hashCode() { return Objects.hashCode(imageId); }

    @Override
    public String toString() {
        return "Изображение{" +
                "id=" + imageId +
                ", пользовательId=" + (user != null ? user.getUserId() : null) +
                ", путь='" + filePath + '\'' +
                ", размер=" + fileSize +
                ", формат='" + format + '\'' +
                '}';
    }
}
