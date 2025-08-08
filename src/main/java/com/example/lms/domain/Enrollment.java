package com.example.lms.domain;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name="enrollments",
       uniqueConstraints = @UniqueConstraint(name="uq_user_course", columnNames = {"userId","courseId"}))
public class Enrollment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private Long userId;
    @Column(nullable=false)
    private Long courseId;
    @Column(nullable=false)
    private String status; // PENDING, ACTIVE, CANCELED
    private Instant createdAt;
    @PrePersist void prePersist(){createdAt=Instant.now();}
    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public Long getUserId(){return userId;}
    public void setUserId(Long userId){this.userId=userId;}
    public Long getCourseId(){return courseId;}
    public void setCourseId(Long courseId){this.courseId=courseId;}
    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}
    public Instant getCreatedAt(){return createdAt;}
}
