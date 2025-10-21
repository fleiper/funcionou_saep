package com.ativ.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ativ.entidade.Estoque;
import com.ativ.repository.EstoqueRepository;

@Service
public class EstoqueService {
private  EstoqueRepository estoqueRepository;
	
	@Autowired
	public EstoqueService(EstoqueRepository estoqueRepository) {
		this.estoqueRepository = estoqueRepository;
	}
	
	public List<Estoque>buscaTodoEstoque(){
		return estoqueRepository.findAll();
	}
	
	public Estoque buscaEstoqueById(Long id) {
		Optional <Estoque> Estoque = estoqueRepository.findById(id);
		return Estoque.orElse(null);
	}
	public Estoque salvarEstoque(Estoque estoque) {
		return estoqueRepository.save(estoque);
	}
	public Estoque alterarEstoque (Long id, Estoque alterarU) {
		Optional <Estoque> existeEstoque = estoqueRepository.findById(id);
		if (existeEstoque.isPresent()) {
			alterarU.setIdEstoque(id);
			return estoqueRepository.save(alterarU);
		}
		return null;
	}
	public boolean ApagarEstoque(Long id) {
		Optional <Estoque> existeEstoque = estoqueRepository.findById(id);
		if (existeEstoque.isPresent()) {
			estoqueRepository.deleteById(id);
			return true;
		}
		return false;

	}
}
