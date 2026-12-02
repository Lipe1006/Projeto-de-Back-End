package br.com.pwbe.doauniforme.controller;

import br.com.pwbe.doauniforme.model.PontoColeta;
import br.com.pwbe.doauniforme.service.PontoColetaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pontos-coleta")
public class PontoColetaController {

    private final PontoColetaService pontoColetaService;

    public PontoColetaController(PontoColetaService pontoColetaService) {
        this.pontoColetaService = pontoColetaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pontos", pontoColetaService.listarTodos());
        model.addAttribute("pontoColeta", new PontoColeta());
        return "pontos/lista";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute PontoColeta pontoColeta, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("pontos", pontoColetaService.listarTodos());
            return "pontos/lista";
        }
        pontoColetaService.salvar(pontoColeta);
        return "redirect:/pontos-coleta";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        pontoColetaService.excluir(id);
        return "redirect:/pontos-coleta";
    }
}
