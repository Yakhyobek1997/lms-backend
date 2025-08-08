package com.example.lms.domain;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name="payments")
public class Payment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private Long enrollmentId;
    @Column(nullable=false)
    private Double amount;
    @Column(nullable=false)
    private String provider; // FAKE, KAKAO, TOSS, etc.
    @Column(nullable=false)
    private String status;   // PENDING, PAID, FAILED
    private Instant paidAt;
    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public Long getEnrollmentId(){return enrollmentId;}
    public void setEnrollmentId(Long enrollmentId){this.enrollmentId=enrollmentId;}
    public Double getAmount(){return amount;}
    public void setAmount(Double amount){this.amount=amount;}
    public String getProvider(){return provider;}
    public void setProvider(String provider){this.provider=provider;}
    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}
    public Instant getPaidAt(){return paidAt;}
    public void setPaidAt(Instant paidAt){this.paidAt=paidAt;}
}
