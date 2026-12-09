package br.edu.ifsuldeminas.mch.web3.springcrud.config;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Address;
import br.edu.ifsuldeminas.mch.web3.springcrud.model.Oculos;
import br.edu.ifsuldeminas.mch.web3.springcrud.model.ReceitaOftalmologica;
import br.edu.ifsuldeminas.mch.web3.springcrud.model.User;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.AddressRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.OculosRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.ReceitaOftalmologicaRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.UserRepository;
import jakarta.transaction.Transactional;

@Component
@Transactional
public class DataBaseInitializer implements CommandLineRunner {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private AddressRepository addressRepository;

	@Autowired
	private OculosRepository oculosRepository;

	@Autowired
	private ReceitaOftalmologicaRepository receitaRepository;

	@Override
	public void run(String... args) throws Exception {
		// Criando os objetos
		User emerson = new User();
		emerson.setName("Emerson Assis de Carvalho");
		emerson.setGender("M");
		emerson.setEmail("assisemerson@gmail.com");

		User luiza = new User();
		luiza.setName("Luiza Oliveira Carvalho");
		luiza.setGender("F");
		luiza.setEmail("lu@gmail.com");

		User elenice = new User();
		elenice.setName("Elenice Silva");
		elenice.setGender("F");
		elenice.setEmail("le@gmail.com");

		Address addEmerson = new Address();
		addEmerson.SetPlace("Rua do Emerson");
		addEmerson.setNumber(1);
		addEmerson.setCity("Alfenas");
		addEmerson.setZipCode(37130000);

		Address addLuiza = new Address();
		addLuiza.SetPlace("Rua da Luiza");
		addLuiza.setNumber(25);
		addLuiza.setCity("Machado");
		addLuiza.setZipCode(37750000);

		Address addElenice = new Address();
		addElenice.SetPlace("Avenida Central");
		addElenice.setNumber(100);
		addElenice.setCity("Poços de Caldas");
		addElenice.setZipCode(37701000);

		// Inserir dados no banco de dados
		userRepository.save(emerson);
		userRepository.save(luiza);
		userRepository.save(elenice);

		addressRepository.save(addEmerson);
		addressRepository.save(addLuiza);
		addressRepository.save(addElenice);

		// Criando ReceitaOftalmologica e Oculos (1:1)
		ReceitaOftalmologica receita1 = new ReceitaOftalmologica();
		receita1.setGrauEsquerdo(-1.50);
		receita1.setGrauDireito(-1.25);
		receita1.setDataEmissao(LocalDate.now());
		receita1.setObservacao("Lentes antirreflexo para miopia");
		receitaRepository.save(receita1);

		Oculos oculos1 = new Oculos();
		oculos1.setMarca("Ray-Ban");
		oculos1.setModelo("Clubmaster");
		oculos1.setCor("Preto/Dourado");
		oculos1.setPreco(650.00);
		oculos1.setReceita(receita1);
		oculosRepository.save(oculos1);

		for (User user : userRepository.findAll()) {
			System.out.println(user.getName() + " " + user.getEmail());
		}
	}
}
