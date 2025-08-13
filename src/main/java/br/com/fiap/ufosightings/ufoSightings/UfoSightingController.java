package br.com.fiap.ufosightings.ufoSightings;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/ufoSighting")
public class UfoSightingController {

    private final UfoSightingService ufoSightingService;

    public UfoSightingController(UfoSightingService ufoSightingService) {
        this.ufoSightingService = ufoSightingService;
    }

    @GetMapping
    public String index(Model model){
        model.addAttribute("ufoSightings", ufoSightingService.getAllUfoSighting());
        return "index";
    }

    @GetMapping("/form")
    public String form(){
        return "form";
    }

    @PostMapping("/form")
    public String create(UfoSighting ufoSighting, RedirectAttributes redirect){
        ufoSightingService.save(ufoSighting);
        redirect.addFlashAttribute("message", "Aparição cadastrada com sucesso!");
        return "redirect:/ufoSighting";
    }
}
