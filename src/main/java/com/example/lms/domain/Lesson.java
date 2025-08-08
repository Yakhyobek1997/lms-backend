package com.example.lms.domain;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name="lessons")
public class Lesson {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private Long courseId;
    @Column(nullable=false)
    private String title;
    @Column(nullable=false)
    private Integer sortOrder;
    private String contentUrl;
    private Integer durationSec;
    private Instant createdAt;
    private Instant updatedAt;
    @PrePersist void prePersist(){createdAt=Instant.now();updatedAt=createdAt;}
    @PreUpdate void preUpdate(){updatedAt=Instant.now();}
    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public Long getCourseId(){return courseId;}
    public void setCourseId(Long courseId){this.courseId=courseId;}
    public String getTitle(){return title;}
    public void setTitle(String title){this.title=title;}
    public Integer getSortOrder(){return sortOrder;}
    public void setSortOrder(Integer sortOrder){this.sortOrder=sortOrder;}
    public String getContentUrl(){return contentUrl;}
    public void setContentUrl(String contentUrl){this.contentUrl=contentUrl;}
    public Integer getDurationSec(){return durationSec;}
    public void setDurationSec(Integer durationSec){this.durationSec=durationSec;}
    public Instant getCreatedAt(){return createdAt;}
    public Instant getUpdatedAt(){return updatedAt;}
}
