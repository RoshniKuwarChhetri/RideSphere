//package com.jsp.RideSphere.entity;
//
//import com.jsp.RideSphere.entity.util.Role;
//import com.jsp.RideSphere.entity.util.SeatType;
//import jakarta.persistence.*;
//import lombok.*;
//
//@Entity
//@Getter
//@Setter
//@Builder
//@NoArgsConstructor
//@AllArgsConstructor
//public class Seat {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long seatId;
//
//    private String seatNumber;
//
//    @Enumerated(EnumType.STRING)
//    private Role.SeatType seatType;
//
//    @ManyToOne
//    @JoinColumn(name = "bus_no")
//    private Bus bus;
//}
