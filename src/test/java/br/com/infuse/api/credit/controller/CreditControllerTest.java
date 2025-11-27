package br.com.infuse.api.credit.controller;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import br.com.infuse.api.credit.model.dto.response.CreditResponseDTO;
import br.com.infuse.api.credit.service.CreditService;

@SpringBootTest
@AutoConfigureMockMvc
class CreditControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private CreditService service;

	private final String NFSE_NUMBER = "7891011";
	private final String CREDIT_NUMBER = "123456";
	private CreditResponseDTO testResponseDto;

	@BeforeEach
	void setUp() {
		testResponseDto = new CreditResponseDTO();
		testResponseDto.setCreditNumber(CREDIT_NUMBER);
		testResponseDto.setNfseNumber(NFSE_NUMBER);
		testResponseDto.setDateConstitution(LocalDate.of(2024, 2, 25));
		testResponseDto.setIssqnValue(new BigDecimal("1500.75"));
		testResponseDto.setTypeCredit("ISSQN");
		testResponseDto.setSimpleNational(Boolean.TRUE);
		testResponseDto.setAliquot(new BigDecimal("5.0"));
		testResponseDto.setValueInvoiced(new BigDecimal("30000.00"));
		testResponseDto.setValueDeduction(new BigDecimal("5000.00"));
		testResponseDto.setBaseCalculate(new BigDecimal("25000.00"));
	}

	@Test
	@DisplayName("GET /api/creditos/{numeroNfse} - Deve retornar lista de créditos com status 200 OK")
	void getByNfseNumberShouldReturnListAndStatusOk() throws Exception {

		List<CreditResponseDTO> response = List.of(testResponseDto);
		when(service.findByNfseNumber(NFSE_NUMBER)).thenReturn(response);

		mockMvc.perform(get("/api/creditos/{numeroNfse}", NFSE_NUMBER).contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$[0].numeroCredito").value(CREDIT_NUMBER))
				.andExpect(jsonPath("$.length()").value(1));

		verify(service, times(1)).findByNfseNumber(NFSE_NUMBER);
	}

	@Test
	@DisplayName("GET /api/creditos/{numeroNfse} - Deve retornar lista vazia com status 200 OK quando não há créditos")
	void getByNfseNumberShouldReturnEmptyListAndStatusOk() throws Exception {
		when(service.findByNfseNumber("000000")).thenReturn(Collections.emptyList());

		mockMvc.perform(get("/api/creditos/{numeroNfse}", "000000").contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$.length()").value(0));
		verify(service, times(1)).findByNfseNumber("000000");
	}

	@Test
	@DisplayName("GET /api/creditos/credito/{numeroCredito} - Deve retornar um crédito com status 200 OK")
	void getByCreditNumberShouldReturnCreditAndStatusOk() throws Exception {
		when(service.findByCreditNumber(CREDIT_NUMBER)).thenReturn(testResponseDto);
		mockMvc.perform(
				get("/api/creditos/credito/{numeroCredito}", CREDIT_NUMBER).contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$.numeroCredito").value(CREDIT_NUMBER))
				.andExpect(jsonPath("$.numeroNfse").value(NFSE_NUMBER));

		verify(service, times(1)).findByCreditNumber(CREDIT_NUMBER);
	}
}
