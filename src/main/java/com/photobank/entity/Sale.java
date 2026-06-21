package com.photobank.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "Sale")
@Check(constraints = "deal_amount >= 0 and payment_status in ('pending', 'paid', 'cancelled') and (dataset_id is not null or license_id is not null)")
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sale_id")
    private Integer saleId;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    @JoinColumn(name = "buyer_id", foreignKey = @ForeignKey(name = "fk_sale_buyer"))
    private User buyer;

    @Column(name = "sale_name", nullable = false, length = 100)
    private String saleName;

    @Column(name = "sale_description", columnDefinition = "TEXT")
    private String saleDescription;

    @Column(name = "sale_date", nullable = false)
    private LocalDateTime saleDate = LocalDateTime.now();

    @Column(name = "deal_amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal dealAmount;

    @Column(name = "payment_status", nullable = false, length = 20)
    private String paymentStatus = "pending";

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    @JoinColumn(name = "dataset_id", foreignKey = @ForeignKey(name = "fk_sale_dataset"))
    private Dataset dataset;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    @JoinColumn(name = "license_id", foreignKey = @ForeignKey(name = "fk_sale_license"))
    private License license;

    protected Sale() {}

    public Sale(User buyer, String saleName, String saleDescription, BigDecimal dealAmount,
                String paymentStatus, Dataset dataset, License license) {
        this.buyer = buyer;
        this.saleName = saleName;
        this.saleDescription = saleDescription;
        this.dealAmount = dealAmount;
        this.paymentStatus = paymentStatus;
        this.dataset = dataset;
        this.license = license;
    }

    public Integer getSaleId() { return saleId; }
    public void setSaleId(Integer saleId) { this.saleId = saleId; }
    public User getBuyer() { return buyer; }
    public void setBuyer(User buyer) { this.buyer = buyer; }
    public String getSaleName() { return saleName; }
    public void setSaleName(String saleName) { this.saleName = saleName; }
    public String getSaleDescription() { return saleDescription; }
    public void setSaleDescription(String saleDescription) { this.saleDescription = saleDescription; }
    public LocalDateTime getSaleDate() { return saleDate; }
    public void setSaleDate(LocalDateTime saleDate) { this.saleDate = saleDate; }
    public BigDecimal getDealAmount() { return dealAmount; }
    public void setDealAmount(BigDecimal dealAmount) { this.dealAmount = dealAmount; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public Dataset getDataset() { return dataset; }
    public void setDataset(Dataset dataset) { this.dataset = dataset; }
    public License getLicense() { return license; }
    public void setLicense(License license) { this.license = license; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Sale sale)) return false;
        return Objects.equals(saleId, sale.saleId);
    }

    @Override
    public int hashCode() { return Objects.hashCode(saleId); }

    @Override
    public String toString() {
        return "Продажа{" +
                "id=" + saleId +
                ", покупательId=" + (buyer != null ? buyer.getUserId() : null) +
                ", название='" + saleName + '\'' +
                ", сумма=" + dealAmount +
                ", статусОплаты='" + paymentStatus + '\'' +
                ", датасетId=" + (dataset != null ? dataset.getDatasetId() : null) +
                ", лицензияId=" + (license != null ? license.getLicenseId() : null) +
                '}';
    }
}
