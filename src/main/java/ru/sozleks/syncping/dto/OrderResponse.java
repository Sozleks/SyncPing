package ru.sozleks.syncping.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.sozleks.syncping.entity.Status;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private Long id;
    private String description;
    private String clientEmail;
    private Status status;
    private LocalDate createdAt;

}
