package br.com.infuse.api.credit.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.infuse.api.credit.exception.BusinessException;
import br.com.infuse.api.credit.mapper.CreditMapper;
import br.com.infuse.api.credit.model.Credit;
import br.com.infuse.api.credit.model.dto.response.CreditResponseDTO;
import br.com.infuse.api.credit.repository.CreditRepository;
import br.com.infuse.api.credit.service.CreditService;

@Service
public class CreditServiceImpl implements CreditService {
	
	private final static String MESSAGE_ERROR_NOT_FOUND = "Credíto não encontrado!";

	private final CreditRepository repository;	
	private final CreditMapper mapper;
	
	public CreditServiceImpl(CreditRepository repository, CreditMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public List<CreditResponseDTO> findByNfseNumber(String nfseNumber) {
		return repository.findByNfseNumber(nfseNumber).stream().map(mapper::modelToResponseDto).toList();
	}

	@Override
	public CreditResponseDTO findByCreditNumber(String creditNumber) {
		Credit credit = repository.findByCreditNumber(creditNumber).orElseThrow(() -> new BusinessException(MESSAGE_ERROR_NOT_FOUND));
		return mapper.modelToResponseDto(credit);
	}

}
