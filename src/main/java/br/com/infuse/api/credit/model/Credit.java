package br.com.infuse.api.credit.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "credito")
public class Credit {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "numero_credito", nullable = false)
    private String creditNumber;
    
    @Column(name = "numero_nfse", nullable = false)
    private String nfseNumber;
    
    @Column(name = "data_constituicao", nullable = false)
    private LocalDate dateConstitution;
    
    @Column(name = "valor_issqn", nullable = false)
    private BigDecimal issqnValue;
    
    @Column(name = "tipo_credito", nullable = false)
    private String typeCredit;
    
    @Column(name = "simples_nacional", nullable = false)
    private Boolean simpleNational;
    
    @Column(name = "aliquota", nullable = false)
    private BigDecimal aliquot;
    
    @Column(name = "valor_faturado", nullable = false)
    private BigDecimal valueInvoiced;
    
    @Column(name = "valor_deducao", nullable = false)
    private BigDecimal valueDeduction;
    
    @Column(name = "base_calculo", nullable = false)
    private BigDecimal baseCalculate;
}
