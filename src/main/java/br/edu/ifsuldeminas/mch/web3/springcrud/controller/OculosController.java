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

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Oculos;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.OculosRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.ReceitaOftalmologicaRepository;
import jakarta.validation.Valid;

@Controller
public class OculosController {

	@Autowired
	private OculosRepository oculosRepo;

	@Autowired
	private ReceitaOftalmologicaRepository receitaRepo;

	@GetMapping("/oculos")
	public String listOculos(Model model) {
		List<Oculos> oculosList = oculosRepo.findAll();
		model.addAttribute("oculosList", oculosList);
		return "oculos";
	}

	@GetMapping("/oculos/form")
	public String oculosForm(@ModelAttribute("oculos") Oculos oculos, Model model) {
		model.addAttribute("receitasList", receitaRepo.findAll());
		return "oculos_form";
	}

	@PostMapping("/oculos/save")
	public String oculosSave(@Valid @ModelAttribute("oculos") Oculos oculos, BindingResult result, Model model) {
		if (result.hasErrors()) {
			model.addAttribute("receitasList", receitaRepo.findAll());
			return "oculos_form";
		}
		if (oculos.getReceita() != null && oculos.getReceita().getId() == null) {
			oculos.setReceita(null);
		}
		oculosRepo.save(oculos);
		return "redirect:/oculos";
	}

	@GetMapping("/oculos/update/{id}")
	public String oculosUpdate(@PathVariable("id") Integer id, Model model) {
		Optional<Oculos> oculosOpt = oculosRepo.findById(id);
		if (oculosOpt.isEmpty()) {
			throw new IllegalArgumentException("Id de óculos inválido.");
		}
		model.addAttribute("oculos", oculosOpt.get());
		model.addAttribute("receitasList", receitaRepo.findAll());
		return "oculos_form";
	}

	@GetMapping("/oculos/delete/{id}")
	public String oculosDelete(@PathVariable("id") Integer id) {
		Optional<Oculos> oculosOpt = oculosRepo.findById(id);
		if (oculosOpt.isEmpty()) {
			throw new IllegalArgumentException("Id de óculos inválido.");
		}
		oculosRepo.delete(oculosOpt.get());
		return "redirect:/oculos";
	}
}
