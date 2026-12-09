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

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Address;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.AddressRepository;
import jakarta.validation.Valid;

@Controller
public class AddressController {

	@Autowired
	private AddressRepository addressRepo;

	@GetMapping("/addresses")
	public String listAddresses(Model model) {
		List<Address> addresses = addressRepo.findAll();
		model.addAttribute("enderecosList", addresses);
		return "enderecos";
	}

	@GetMapping("/addresses/form")
	public String addressForm(@ModelAttribute("endereco") Address address) {
		return "address_form";
	}

	@PostMapping("/addresses/save")
	public String addressSave(@Valid @ModelAttribute("endereco") Address address, BindingResult result) {
		if (result.hasErrors()) {
			return "address_form";
		}
		addressRepo.save(address);
		return "redirect:/addresses";
	}

	@GetMapping("/addresses/update/{id}")
	public String addressUpdate(@PathVariable("id") Integer id, Model model) {
		Optional<Address> addressOpt = addressRepo.findById(id);
		if (addressOpt.isEmpty()) {
			throw new IllegalArgumentException("Id de endereço inválido.");
		}
		model.addAttribute("endereco", addressOpt.get());
		return "address_form";
	}

	@GetMapping("/addresses/delete/{id}")
	public String addressDelete(@PathVariable("id") Integer id) {
		Optional<Address> addressOpt = addressRepo.findById(id);
		if (addressOpt.isEmpty()) {
			throw new IllegalArgumentException("Id de endereço inválido.");
		}
		addressRepo.delete(addressOpt.get());
		return "redirect:/addresses";
	}
}
