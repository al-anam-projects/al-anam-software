package org.example.backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleController {



    @GetMapping("/public")
    public String products(){

        return "products weolocme users";
    }

    @GetMapping("/admin")
    public String users(){

        return "products weolcome users";
    }
}
