package br.com.infuse.api.credit.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.infuse.api.credit.exception.BusinessException;
import br.com.infuse.api.credit.mapper.CreditMapper;
import br.com.infuse.api.credit.model.Credit;
import br.com.infuse.api.credit.model.dto.response.CreditResponseDTO;
import br.com.infuse.api.credit.repository.CreditRepository;

@ExtendWith(MockitoExtension.class)
class CreditServiceImplTest {

	@InjectMocks
    private CreditServiceImpl service;
	
	@Mock
    private CreditRepository repository;
	
	@Mock
    private CreditMapper mapper;
	
	private final String NFSE_NUMBER = "7891011";
    private final String CREDIT_NUMBER = "123456";
    private Credit testCredit;
    private CreditResponseDTO testResponseDto;
    
    @BeforeEach
    void setUp() {
        testCredit = new Credit(); 
        testCredit.setNfseNumber(NFSE_NUMBER);
        testCredit.setCreditNumber(CREDIT_NUMBER);
        testResponseDto = new CreditResponseDTO(); 
        testResponseDto.setNfseNumber(NFSE_NUMBER);
        testResponseDto.setCreditNumber(CREDIT_NUMBER);
    }
    
    @Test
    @DisplayName("Deve retornar uma lista de quando créditos são encontrados por NFSE")
    void findByNfseNumber_ShouldReturnList() {
        when(repository.findByNfseNumber(NFSE_NUMBER)).thenReturn(List.of(testCredit));
        when(mapper.modelToResponseDto(testCredit)).thenReturn(testResponseDto);
        List<CreditResponseDTO> response = service.findByNfseNumber(NFSE_NUMBER);
        assertNotNull(response);
        assertFalse(response.isEmpty());
        assertEquals(1, response.size());
        assertEquals(CREDIT_NUMBER, response.get(0).getCreditNumber());
        verify(repository, times(1)).findByNfseNumber(NFSE_NUMBER);
        verify(mapper, times(1)).modelToResponseDto(testCredit);
    }

    @Test
    @DisplayName("Deve retornar uma lista vazia quando nenhum crédito é encontrado por NFSE")
    void findByNfseNumber_ShouldReturnEmptyList() {
        when(repository.findByNfseNumber("000000")).thenReturn(Collections.emptyList());
        List<CreditResponseDTO> response = service.findByNfseNumber("000000");
        assertNotNull(response);
        assertTrue(response.isEmpty());
        verify(mapper, never()).modelToResponseDto(any(Credit.class)); 
    }

    @Test
    @DisplayName("Deve retornar o objeto quando o crédito é encontrado por número")
    void findByCreditNumber_ShouldReturnDto() {
        when(repository.findByCreditNumber(CREDIT_NUMBER)).thenReturn(Optional.of(testCredit));
        when(mapper.modelToResponseDto(testCredit)).thenReturn(testResponseDto);
        CreditResponseDTO response = service.findByCreditNumber(CREDIT_NUMBER);
        assertNotNull(response);
        assertEquals(CREDIT_NUMBER, response.getCreditNumber());
        verify(repository, times(1)).findByCreditNumber(CREDIT_NUMBER);
        verify(mapper, times(1)).modelToResponseDto(testCredit);
    }

    @Test
    @DisplayName("Deve lançar BusinessException quando o crédito não é encontrado por número")
    void findByCreditNumber_ShouldThrowExceptionWhenNotFound() {
        when(repository.findByCreditNumber(CREDIT_NUMBER)).thenReturn(Optional.empty());
        BusinessException exception = assertThrows(BusinessException.class, () -> {
            service.findByCreditNumber(CREDIT_NUMBER);
        });

        assertEquals("Credíto não encontrado!", exception.getMessage());
        verify(mapper, never()).modelToResponseDto(any(Credit.class));
    }

}
