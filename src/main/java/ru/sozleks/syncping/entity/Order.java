package ru.sozleks.syncping;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "orders")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description")
    private String description;

    @Column(name = "status", nullable = false)
    private Status status;

    @Column(name = "price", nullable = false)
    private Integer price;

    @Column(name = "master_name", nullable = false)
    private Master master_name;

    @Column(name = "client_name", nullable = false)
    private String client_name;

    @Column(name = "client_email", nullable = false, unique = true)
    private String client_email;

    @Column(name = "creadet_at", nullable = false)
    private Date created_at;
}
