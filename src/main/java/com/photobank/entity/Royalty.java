package com.photobank.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "Royalty")
@Check(constraints = "amount >= 0 and status in ('accrued', 'paid', 'cancelled')")
public class Royalty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "royalty_id")
    private Integer royaltyId;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "author_id", nullable = false, foreignKey = @ForeignKey(name = "fk_royalty_author"))
    private User author;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "sale_id", nullable = false, foreignKey = @ForeignKey(name = "fk_royalty_sale"))
    private Sale sale;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, length = 20)
    private String status = "accrued";

    @Column(name = "accrual_date", nullable = false)
    private LocalDateTime accrualDate = LocalDateTime.now();

    @Column(name = "actual_payment_date")
    private LocalDateTime actualPaymentDate;

    protected Royalty() {}

    public Royalty(User author, Sale sale, BigDecimal amount, String status) {
        this.author = author;
        this.sale = sale;
        this.amount = amount;
        this.status = status;
    }

    public Integer getRoyaltyId() { return royaltyId; }
    public void setRoyaltyId(Integer royaltyId) { this.royaltyId = royaltyId; }
    public User getAuthor() { return author; }
    public void setAuthor(User author) { this.author = author; }
    public Sale getSale() { return sale; }
    public void setSale(Sale sale) { this.sale = sale; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getAccrualDate() { return accrualDate; }
    public void setAccrualDate(LocalDateTime accrualDate) { this.accrualDate = accrualDate; }
    public LocalDateTime getActualPaymentDate() { return actualPaymentDate; }
    public void setActualPaymentDate(LocalDateTime actualPaymentDate) { this.actualPaymentDate = actualPaymentDate; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Royalty royalty)) return false;
        return Objects.equals(royaltyId, royalty.royaltyId);
    }

    @Override
    public int hashCode() { return Objects.hashCode(royaltyId); }

    @Override
    public String toString() {
        return "Роялти{" +
                "id=" + royaltyId +
                ", авторId=" + (author != null ? author.getUserId() : null) +
                ", продажаId=" + (sale != null ? sale.getSaleId() : null) +
                ", сумма=" + amount +
                ", статус='" + status + '\'' +
                '}';
    }
}
