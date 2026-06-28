//package com.jsp.RideSphere.entity;
//
//import com.jsp.RideSphere.entity.util.TripStatus;
//import jakarta.persistence.*;
//import lombok.*;
//import org.springframework.util.RouteMatcher;
//
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.util.List;
//
//@Entity
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class Trip {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long tripId;
//
//    private LocalDate travelDate;
//
//    private LocalTime departureTime;
//
//    private LocalTime arrivalTime;
//
//    private double fare;
//
//    private LocalDate arrivalDate;
//
//    private boolean active=true;
//
//    @Enumerated(EnumType.STRING)
//    private TripStatus status;
//
//    @ManyToOne
//    @JoinColumn(name = "bus_no")
//    private Bus bus;
//
//    @ManyToOne
//    @JoinColumn(name = "route_id")
//    private RouteMatcher.Route route;
//
////    @OneToMany(mappedBy = "trip")
////    private List<Booking> bookings;
//}