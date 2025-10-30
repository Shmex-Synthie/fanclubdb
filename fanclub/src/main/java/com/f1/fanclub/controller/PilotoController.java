package com.f1.fanclub.controller;

import com.f1.fanclub.model.Piloto;
import com.f1.fanclub.repository.PilotoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/pilotos")
public class PilotoController {

    private final PilotoRepository repo;

    public PilotoController(PilotoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("pilotos", repo.findAll());
        return "list";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("piloto", new Piloto());
        return "form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Piloto piloto, RedirectAttributes ra) {
        repo.save(piloto);
        ra.addFlashAttribute("msg", "Piloto salvo com sucesso!");
        return "view";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes ra) {
        Optional<Piloto> p = repo.findById(id);
        if (p.isPresent()) {
            model.addAttribute("piloto", p.get());
            return "form";
        } else {
            ra.addFlashAttribute("err", "Piloto não encontrado");
            return "index";
        }
    }

    @GetMapping("/{id}/ver")
    public String ver(@PathVariable Long id, Model model, RedirectAttributes ra) {
        Optional<Piloto> p = repo.findById(id);
        if (p.isPresent()) {
            model.addAttribute("piloto", p.get());
            return "view";
        } else {
            ra.addFlashAttribute("err", "Piloto não encontrado");
            return "index";
        }
    }

    @PostMapping("/{id}/deletar")
    public String deletar(@PathVariable Long id, RedirectAttributes ra) {
        repo.deleteById(id);
        ra.addFlashAttribute("msg", "Piloto removido");
        return "index";
    }
}
