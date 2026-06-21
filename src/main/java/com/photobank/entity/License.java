package com.photobank.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;

import java.util.Objects;

@Entity
@Table(name = "License")
@Check(constraints = "validity_days > 0")
public class License {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "license_id")
    private Integer licenseId;

    @Column(name = "license_name", nullable = false, unique = true, length = 100)
    private String licenseName;

    @Column(name = "terms_description", columnDefinition = "TEXT")
    private String termsDescription;

    @Column(name = "validity_days")
    private Integer validityDays = 365;

    protected License() {}

    public License(String licenseName, String termsDescription, Integer validityDays) {
        this.licenseName = licenseName;
        this.termsDescription = termsDescription;
        this.validityDays = validityDays;
    }

    public Integer getLicenseId() { return licenseId; }
    public void setLicenseId(Integer licenseId) { this.licenseId = licenseId; }
    public String getLicenseName() { return licenseName; }
    public void setLicenseName(String licenseName) { this.licenseName = licenseName; }
    public String getTermsDescription() { return termsDescription; }
    public void setTermsDescription(String termsDescription) { this.termsDescription = termsDescription; }
    public Integer getValidityDays() { return validityDays; }
    public void setValidityDays(Integer validityDays) { this.validityDays = validityDays; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof License license)) return false;
        return Objects.equals(licenseName, license.licenseName);
    }

    @Override
    public int hashCode() { return Objects.hashCode(licenseName); }

    @Override
    public String toString() {
        return "Лицензия{" +
                "id=" + licenseId +
                ", название='" + licenseName + '\'' +
                ", срокВДнях=" + validityDays +
                '}';
    }
}
