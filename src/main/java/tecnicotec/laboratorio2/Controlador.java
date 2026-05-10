package tecnicotec.laboratorio2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Controlador {

    @GetMapping("/s")
    public String single() {
        return "s";
    }

    @GetMapping("/o")
    public String open() {
        return "o";
    }

    @GetMapping("/l")
    public String liskov() {
        return "l";
    }

    @GetMapping("/i")
    public String interfaceSegregation() {
        return "i";
    }

    @GetMapping("/d")
    public String dependency() {
        return "d";
    }
}