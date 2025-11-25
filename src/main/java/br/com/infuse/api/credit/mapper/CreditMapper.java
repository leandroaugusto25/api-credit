package br.com.infuse.api.credit.mapper;

import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import br.com.infuse.api.credit.model.Credit;
import br.com.infuse.api.credit.model.dto.response.CreditResponseDTO;

@Mapper(injectionStrategy = InjectionStrategy.CONSTRUCTOR, unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface CreditMapper {

	CreditResponseDTO modelToResponseDto(Credit model);
}
