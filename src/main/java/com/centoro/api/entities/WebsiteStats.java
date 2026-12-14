
---

### ```java:WebsiteStats.java
package com.centoro.api.entities;

import jakarta.persistence.*;
import java.util.Date;
import java.util.Objects;

@Entity
@Table(name = "website_stats")
public class WebsiteStats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "stats_id", unique = true, nullable = false, length = 50)
    private String statsId;

    @Column(nullable = false)
    private Integer visitors = 0;

    @Column(nullable = false)
    private Integer downloads = 0;

    @Column(name = "conversion_rate")
    private Double conversionRate = 0.0;

    @Column(name = "top_country", length = 100)
    private String topCountry;

    @Column(name = "date")
    @Temporal(TemporalType.DATE)
    private Date date;

    @Column(name = "created_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;

    @Column(name = "updated_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt;

    public WebsiteStats() {
    }

    public WebsiteStats(Long id, String statsId, Integer visitors, Integer downloads,
                        Double conversionRate, String topCountry, Date date,
                        Date createdAt, Date updatedAt) {
        this.id = id;
        this.statsId = statsId;
        this.visitors = visitors;
        this.downloads = downloads;
        this.conversionRate = conversionRate;
        this.topCountry = topCountry;
        this.date = date;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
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

    public String getStatsId() {
        return statsId;
    }

    public void setStatsId(String statsId) {
        this.statsId = statsId;
    }

    public Integer getVisitors() {
        return visitors;
    }

    public void setVisitors(Integer visitors) {
        this.visitors = visitors;
    }

    public Integer getDownloads() {
        return downloads;
    }

    public void setDownloads(Integer downloads) {
        this.downloads = downloads;
    }

    public Double getConversionRate() {
        return conversionRate;
    }

    public void setConversionRate(Double conversionRate) {
        this.conversionRate = conversionRate;
    }

    public String getTopCountry() {
        return topCountry;
    }

    public void setTopCountry(String topCountry) {
        this.topCountry = topCountry;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WebsiteStats)) return false;
        WebsiteStats that = (WebsiteStats) o;
        return Objects.equals(statsId, that.statsId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(statsId);
    }

    @Override
    public String toString() {
        return "WebsiteStats{" +
                "id=" + id +
                ", statsId='" + statsId + '\'' +
                ", visitors=" + visitors +
                ", downloads=" + downloads +
                ", conversionRate=" + conversionRate +
                ", topCountry='" + topCountry + '\'' +
                ", date=" + date +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
