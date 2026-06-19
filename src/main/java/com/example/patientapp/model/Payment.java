package com.example.patientapp.model;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
@Entity
@Table(name = "payment")
@Data
public class Payment {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "six_digit_gen")
	@SequenceGenerator(
	    name = "six_digit_gen",
	    sequenceName = "six_digit_seq",
	    initialValue = 100000,
	    allocationSize = 1
	)
    private Long paymentId;
 
    @ManyToOne
    @JoinColumn(name = "appointmentId", nullable = false)
    private Appointment appointment;
 
    @Column(unique = true)
    private String razorpayOrderId;
 
    private String razorpayPaymentId;
    private String razorpaySignature;
 
    private Integer amount;   // in paise
    private String currency;
 
    @Enumerated(EnumType.STRING)
    private PaymentStatus status;
 
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
 
//    // --- Refund fields ---
//    private String refundId;          // Razorpay refund ID
//    private String refundReason;      // Reason provided for refund
//    private LocalDateTime refundedAt; // Timestamp when refund was processed
}