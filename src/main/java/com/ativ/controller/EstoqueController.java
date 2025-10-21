package com.ativ.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ativ.entidade.Estoque;
import com.ativ.service.EstoqueService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/estoque")
public class EstoqueController {
		private final EstoqueService estoqueService;

		@Autowired
		public EstoqueController(EstoqueService estoqueService) {
			this.estoqueService = estoqueService;
		}

		@GetMapping("/{id}")
		public ResponseEntity<Estoque> buscaEstoqueControlId(@PathVariable Long id) {
			Estoque estoque = estoqueService.buscaEstoqueById(id);
			if (estoque != null) {
				return ResponseEntity.ok(estoque);
			} else {
				return ResponseEntity.notFound().build();
			}
		}

		@GetMapping("/")
		public ResponseEntity<List<Estoque>> buscaTodosEstoqueControl() {
			List<Estoque> Estoque = estoqueService.buscaTodoEstoque();
			return ResponseEntity.ok(Estoque);
		}

		@PostMapping("/")
		public ResponseEntity<Estoque> criarEstoque(@RequestBody @Valid Estoque estoque) {
			Estoque criarEstoque= estoqueService.salvarEstoque(estoque);
			return ResponseEntity.status(HttpStatus.CREATED).body(criarEstoque);
		}

		@PutMapping("/{id}")
		public ResponseEntity<Estoque> alterarEstoque(@PathVariable Long id, @RequestBody Estoque estoque) {
			Estoque alterarEstoque = estoqueService.alterarEstoque(id, estoque);
			if (alterarEstoque != null) {
				return ResponseEntity.ok(alterarEstoque);
			} else {
				return ResponseEntity.notFound().build();
			}
		}

		@DeleteMapping("/{id}")
		public ResponseEntity<Estoque> apagarEstoque(@PathVariable Long id) {
			boolean estoque = estoqueService.ApagarEstoque(id);
			if (estoque) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			} else {
				return ResponseEntity.notFound().build();
			}
		}
}
