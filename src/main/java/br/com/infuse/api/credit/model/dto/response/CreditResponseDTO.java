package br.com.infuse.api.credit.model.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class CreditResponseDTO {

	@JsonProperty(value = "numeroCredito")
    private String creditNumber;
	@JsonProperty(value = "numeroNfse")
    private String nfseNumber;
	@JsonProperty(value = "dataConstituicao")
    private LocalDate dateConstitution;
	@JsonProperty(value = "valorIssqn")
    private BigDecimal issqnValue;
	@JsonProperty(value = "tipoCredito")
    private String typeCredit;
	@JsonProperty(value = "simplesNacional")
    private Boolean simpleNational;
	@JsonProperty(value = "aliquota")
    private BigDecimal aliquot;
	@JsonProperty(value = "valorFaturado")
    private BigDecimal valueInvoiced;
	@JsonProperty(value = "valorDeducao")
    private BigDecimal valueDeduction;
	@JsonProperty(value = "baseCalculo")
    private BigDecimal baseCalculate;
}
