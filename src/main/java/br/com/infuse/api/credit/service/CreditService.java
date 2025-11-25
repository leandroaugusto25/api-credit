package br.com.infuse.api.credit.service;

import java.util.List;

import br.com.infuse.api.credit.model.dto.response.CreditResponseDTO;

public interface CreditService {

	List<CreditResponseDTO> findByNfseNumber(String nfseNumber);
	CreditResponseDTO findByCreditNumber(String creditNumber);

}
