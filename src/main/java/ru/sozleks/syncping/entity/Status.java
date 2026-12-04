package ru.sozleks.syncping;

public enum Status {
    ACCEPTED(0, "Принят"),
    IN_PROGRESS(1, "В работе"),
    COMPLETED(2, "Готов");

    Status(int code, String status) {}
}
