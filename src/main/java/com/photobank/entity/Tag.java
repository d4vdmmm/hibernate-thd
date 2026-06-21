package com.photobank.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "Tag")
public class Tag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tag_id")
    private Integer tagId;

    @Column(name = "tag_name", nullable = false, unique = true, length = 100)
    private String tagName;

    protected Tag() {}

    public Tag(String tagName) {
        this.tagName = tagName;
    }

    public Integer getTagId() { return tagId; }
    public void setTagId(Integer tagId) { this.tagId = tagId; }
    public String getTagName() { return tagName; }
    public void setTagName(String tagName) { this.tagName = tagName; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tag tag)) return false;
        return Objects.equals(tagName, tag.tagName);
    }

    @Override
    public int hashCode() { return Objects.hashCode(tagName); }

    @Override
    public String toString() {
        return "Тег{" +
                "id=" + tagId +
                ", название='" + tagName + '\'' +
                '}';
    }
}
