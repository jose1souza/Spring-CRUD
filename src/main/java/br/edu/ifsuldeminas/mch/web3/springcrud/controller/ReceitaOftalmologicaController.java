package br.edu.ifsuldeminas.mch.web3.springcrud.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Oculos;
import br.edu.ifsuldeminas.mch.web3.springcrud.model.ReceitaOftalmologica;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.OculosRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.ReceitaOftalmologicaRepository;
import jakarta.validation.Valid;

@Controller
public class ReceitaOftalmologicaController {

	@Autowired
	private ReceitaOftalmologicaRepository receitaRepo;

	@Autowired
	private OculosRepository oculosRepo;

	@GetMapping("/receitas")
	public String listReceitas(Model model) {
		List<ReceitaOftalmologica> receitas = receitaRepo.findAll();
		model.addAttribute("receitasList", receitas);
		return "receitas";
	}

	@GetMapping("/receitas/form")
	public String receitaForm(@ModelAttribute("receita") ReceitaOftalmologica receita) {
		return "receita_form";
	}

	@PostMapping("/receitas/save")
	public String receitaSave(@Valid @ModelAttribute("receita") ReceitaOftalmologica receita, BindingResult result) {
		if (result.hasErrors()) {
			return "receita_form";
		}
		receitaRepo.save(receita);
		return "redirect:/receitas";
	}

	@GetMapping("/receitas/update/{id}")
	public String receitaUpdate(@PathVariable("id") Integer id, Model model) {
		Optional<ReceitaOftalmologica> receitaOpt = receitaRepo.findById(id);
		if (receitaOpt.isEmpty()) {
			throw new IllegalArgumentException("Id de receita inválido.");
		}
		model.addAttribute("receita", receitaOpt.get());
		return "receita_form";
	}

	@GetMapping("/receitas/delete/{id}")
	public String receitaDelete(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
		Optional<ReceitaOftalmologica> receitaOpt = receitaRepo.findById(id);
		if (receitaOpt.isEmpty()) {
			throw new IllegalArgumentException("Id de receita inválido.");
		}
		ReceitaOftalmologica receita = receitaOpt.get();
		if (receita.getOculos() != null) {
			redirectAttributes.addFlashAttribute("erro",
					"Não é possível excluir esta receita porque ela está vinculada a um óculos.");
			return "redirect:/receitas";
		}
		receitaRepo.deleteById(id);
		return "redirect:/receitas";
	}
}
