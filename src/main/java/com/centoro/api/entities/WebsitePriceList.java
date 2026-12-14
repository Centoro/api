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

    @Column(nullable = false, length = 255)
    private String name;

    @Column(name = "price", nullable = false)
    private Double price = 0.0;

    @Column(name = "currency", length = 10)
    private String currency;

    @Column(name = "type", length = 100)
    private String type;

    @Column(name = "service", length = 255)
    private String service;

    @Column(name = "description", length = 1000)
    private String description;

    @Column(name = "active")
    private Boolean active = true;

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

    public WebsitePriceList(Long id, String priceListId, String name, Double price,
                            String currency, String type, String service,
                            String description, Boolean active,
                            Date createdAt, Date updatedAt, Date deletedAt) {
        this.id = id;
        this.priceListId = priceListId;
        this.name = name;
        this.price = price;
        this.currency = currency;
        this.type = type;
        this.service = service;
        this.description = description;
        this.active = active;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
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
                ", name='" + name + '\'' +
                ", price=" + price +
                ", currency='" + currency + '\'' +
                ", type='" + type + '\'' +
                ", service='" + service + '\'' +
                ", description='" + description + '\'' +
                ", active=" + active +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", deletedAt=" + deletedAt +
                '}';
    }
}
