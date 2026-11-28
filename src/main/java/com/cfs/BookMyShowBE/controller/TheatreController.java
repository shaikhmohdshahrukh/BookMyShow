package com.cfs.BookMyShowBE.controller;


import com.cfs.BookMyShowBE.dto.TheatreResponse;
import com.cfs.BookMyShowBE.service.CatalogService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/theatres")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class TheatreController {

    private final CatalogService catalogService;


    public TheatreController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping
    public List<TheatreResponse> theatres(@RequestParam String city)
    {
        return catalogService.theatres(city);
    }
}
