
---

### ```java:WebsitePriceList.java
package com.centoro.api.entities;

import jakarta.persistence.*;
import java.util.Date;
import java.util.Objects;

@Entity
@Table(name = "website_price_list")
public class WebsitePriceList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "price_list_id", unique = true, nullable = false, length = 50)
    private String priceListId;

    @Column(nullable = false)
    private String service;

    @Column(columnDefinition = "DECIMAL(18,2)")
    private Double price = 0.0;

    @Column(length = 50)
    private String type = "project";

    @Column(name = "created_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;

    @Column(name = "updated_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt;

    @Column(name = "deleted_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date deletedAt;

    public WebsitePriceList() {
    }

    public WebsitePriceList(Long id, String priceListId, String service, Double price,
                            String type, Date createdAt, Date updatedAt, Date deletedAt) {
        this.id = id;
        this.priceListId = priceListId;
        this.service = service;
        this.price = price;
        this.type = type;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.deletedAt = deletedAt;
    }

    @PrePersist
    protected void onCreate() {
        Date now = new Date();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = new Date();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPriceListId() {
        return priceListId;
    }

    public void setPriceListId(String priceListId) {
        this.priceListId = priceListId;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Date getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(Date deletedAt) {
        this.deletedAt = deletedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WebsitePriceList)) return false;
        WebsitePriceList that = (WebsitePriceList) o;
        return Objects.equals(priceListId, that.priceListId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(priceListId);
    }

    @Override
    public String toString() {
        return "WebsitePriceList{" +
                "id=" + id +
                ", priceListId='" + priceListId + '\'' +
                ", service='" + service + '\'' +
                ", price=" + price +
                ", type='" + type + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", deletedAt=" + deletedAt +
                '}';
    }
}
