package kz.narxoz.Midterm2.controller;

import kz.narxoz.Midterm2.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/brand")
public class BrandApi {

    @Autowired
    private BrandService brandService;

}
