package com.example.kafkareport.demo01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Точка входа для демонстрации 01: прямая отсылка vs Kafka.
 */
@SpringBootApplication
public class Demo01DirectSendVsKafkaApplication {

    /**
     * Запуск Spring Boot приложения.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        SpringApplication.run(Demo01DirectSendVsKafkaApplication.class, args);
    }
}
