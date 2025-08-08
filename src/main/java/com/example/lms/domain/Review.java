package com.example.lms.domain;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name="reviews")
public class Review {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private Long courseId;
    @Column(nullable=false)
    private Long userId;
    @Column(nullable=false)
    private Integer rating;
    @Lob
    private String comment;
    private Instant createdAt;
    @PrePersist void prePersist(){createdAt=Instant.now();}
    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public Long getCourseId(){return courseId;}
    public void setCourseId(Long courseId){this.courseId=courseId;}
    public Long getUserId(){return userId;}
    public void setUserId(Long userId){this.userId=userId;}
    public Integer getRating(){return rating;}
    public void setRating(Integer rating){this.rating=rating;}
    public String getComment(){return comment;}
    public void setComment(String comment){this.comment=comment;}
    public Instant getCreatedAt(){return createdAt;}
}
