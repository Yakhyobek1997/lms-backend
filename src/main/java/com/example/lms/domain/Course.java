package com.example.lms.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name="courses")
public class Course {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private String title;
    @Column(nullable=false, unique = true)
    private String slug;
    @Lob
    private String description;
    @Column(nullable=false)
    private Double price;
    @Column(nullable=false)
    private String level;
    private String category;
    @Column(nullable=false)
    private Long instructorId;
    private Instant publishedAt;
    private Instant createdAt;
    private Instant updatedAt;

    @PrePersist
    void prePersist(){ createdAt = Instant.now(); updatedAt = createdAt; }
    @PreUpdate
    void preUpdate(){ updatedAt = Instant.now(); }

    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getTitle(){return title;}
    public void setTitle(String title){this.title=title;}
    public String getSlug(){return slug;}
    public void setSlug(String slug){this.slug=slug;}
    public String getDescription(){return description;}
    public void setDescription(String description){this.description=description;}
    public Double getPrice(){return price;}
    public void setPrice(Double price){this.price=price;}
    public String getLevel(){return level;}
    public void setLevel(String level){this.level=level;}
    public String getCategory(){return category;}
    public void setCategory(String category){this.category=category;}
    public Long getInstructorId(){return instructorId;}
    public void setInstructorId(Long instructorId){this.instructorId=instructorId;}
    public Instant getPublishedAt(){return publishedAt;}
    public void setPublishedAt(Instant publishedAt){this.publishedAt=publishedAt;}
    public Instant getCreatedAt(){return createdAt;}
    public Instant getUpdatedAt(){return updatedAt;}
}
