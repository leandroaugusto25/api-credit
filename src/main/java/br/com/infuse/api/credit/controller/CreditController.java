package br.com.infuse.api.credit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.infuse.api.credit.model.dto.response.CreditResponseDTO;
import br.com.infuse.api.credit.service.CreditService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@CrossOrigin
@RestController
@RequestMapping("api/creditos")
@Tag(name = "Crédito", description = "Consulta de Crédito")	
public class CreditController {

	@Autowired
	private CreditService service;
	
	@GetMapping("{numeroNfse}")
	@Operation(summary = "Consultar crédito por número")
	public ResponseEntity<List<CreditResponseDTO>> getByNfseNumber(@PathVariable(name = "numeroNfse") String nfseNumber){
		return ResponseEntity.ok(service.findByNfseNumber(nfseNumber));
	}
	
	@GetMapping("/credito/{numeroCredito}")
	@Operation(summary = "Consultar crédito por número")
	public ResponseEntity<CreditResponseDTO> getByCreditNumber(@PathVariable(name = "numeroCredito") String creditNumber){
		return ResponseEntity.ok(service.findByCreditNumber(creditNumber));
	}
}
