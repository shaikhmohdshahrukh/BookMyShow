package com.cfs.BookMyShowBE.controller;


import com.cfs.BookMyShowBE.dto.ShowResponse;
import com.cfs.BookMyShowBE.service.CatalogService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/shows")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class ShowController {

    private final CatalogService catalogService;

    public ShowController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping
    public List<ShowResponse> shows(@RequestParam String city, @RequestParam LocalDate date )
    {
        return catalogService.shows(city,date);
    }
}
