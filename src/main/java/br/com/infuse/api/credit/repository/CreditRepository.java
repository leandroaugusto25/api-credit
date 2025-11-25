package br.com.infuse.api.credit.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.infuse.api.credit.model.Credit;

public interface CreditRepository extends JpaRepository<Credit, Long>{
	
	List<Credit> findByNfseNumber(String nfseNumber);
	Optional<Credit> findByCreditNumber(String creditNumber);
}
