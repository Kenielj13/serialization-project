package com.joseph.serialization_api;

import com.joseph.serialization_api.model.SerialStatus;
import com.joseph.serialization_api.model.SerialUnit;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Serialization API is running 🚀";
    }

    @GetMapping("/serials")
    public List<SerialUnit> getSerials() {
        return List.of(
                new SerialUnit("ABC123", SerialStatus.ACTIVE),
                new SerialUnit("XYZ999", SerialStatus.SHIPPED)
        );
    }
}
