package pt.ulusofona.cd.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import pt.ulusofona.cd.service.RestaurantService;

@RestController
@RequestMapping("/api/v1/restaurant")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService RestaurantService;
}