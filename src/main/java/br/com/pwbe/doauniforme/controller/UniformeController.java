package br.com.pwbe.doauniforme.controller;

import br.com.pwbe.doauniforme.model.Solicitacao;
import br.com.pwbe.doauniforme.model.StatusUniforme;
import br.com.pwbe.doauniforme.model.Uniforme;
import br.com.pwbe.doauniforme.service.PontoColetaService;
import br.com.pwbe.doauniforme.service.UniformeService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/uniformes")
public class UniformeController {

    private final UniformeService uniformeService;
    private final PontoColetaService pontoColetaService;

    public UniformeController(UniformeService uniformeService, PontoColetaService pontoColetaService) {
        this.uniformeService = uniformeService;
        this.pontoColetaService = pontoColetaService;
    }

    @GetMapping
    public String listar(@RequestParam(required = false) String escola,
                         @RequestParam(required = false) String tipo,
                         @RequestParam(required = false) String tamanho,
                         @RequestParam(required = false) StatusUniforme status,
                         Model model) {
        model.addAttribute("uniformes", uniformeService.listarComFiltros(escola, tipo, tamanho, status));
        model.addAttribute("statusList", StatusUniforme.values());
        model.addAttribute("escola", escola);
        model.addAttribute("tipo", tipo);
        model.addAttribute("tamanho", tamanho);
        model.addAttribute("statusSelecionado", status);
        return "uniformes/lista";
    }

    @GetMapping("/novo")
    public String novoForm(Model model) {
        model.addAttribute("uniforme", new Uniforme());
        model.addAttribute("pontosColeta", pontoColetaService.listarTodos());
        model.addAttribute("statusList", StatusUniforme.values());
        return "uniformes/form";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute Uniforme uniforme, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("pontosColeta", pontoColetaService.listarTodos());
            model.addAttribute("statusList", StatusUniforme.values());
            return "uniformes/form";
        }
        uniformeService.salvar(uniforme);
        return "redirect:/uniformes";
    }

    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Long id, Model model) {
        model.addAttribute("uniforme", uniformeService.buscarPorId(id));
        model.addAttribute("pontosColeta", pontoColetaService.listarTodos());
        model.addAttribute("statusList", StatusUniforme.values());
        return "uniformes/form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        uniformeService.excluir(id);
        return "redirect:/uniformes";
    }

    @PostMapping("/{id}/status")
    public String atualizarStatus(@PathVariable Long id, @RequestParam StatusUniforme status) {
        uniformeService.alterarStatus(id, status);
        return "redirect:/uniformes";
    }

    @GetMapping("/{id}/solicitar")
    public String solicitarForm(@PathVariable Long id, Model model) {
        model.addAttribute("uniforme", uniformeService.buscarPorId(id));
        model.addAttribute("solicitacao", new Solicitacao());
        return "uniformes/solicitar";
    }

    @PostMapping("/{id}/solicitar")
    public String registrarSolicitacao(@PathVariable Long id, @ModelAttribute Solicitacao solicitacao) {
        uniformeService.registrarInteresse(id, solicitacao);
        return "redirect:/uniformes";
    }
}
