package fiap.com.br.polvilho.poderes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/poderes")
public class PoderesController {

    private final PoderesService poderesService;

    public PoderesController(PoderesService poderesService) {
        this.poderesService = poderesService;
    }

    @GetMapping
    public String index(Model model){

        model.addAttribute("poderes", poderesService.getAllPoderes());
        return "index";
    }

}
