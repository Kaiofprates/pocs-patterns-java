package com.example.estudos.mapper;

import org.mapstruct.Mapper;

import com.example.estudos.dto.CobCreateRequestDto;
import com.example.estudos.entity.CobEntity;

@Mapper(componentModel = "spring")
public interface CobMapper {
	CobEntity toEntity(CobCreateRequestDto dto);

	CobEntity.CalendarioEmbeddable toCalendario(CobCreateRequestDto.CalendarioDto dto);

	CobEntity.LocEmbeddable toLoc(CobCreateRequestDto.LocDto dto);

	CobEntity.DevedorEmbeddable toDevedor(CobCreateRequestDto.DevedorDto dto);

	CobEntity.ValorEmbeddable toValor(CobCreateRequestDto.ValorDto dto);

	CobEntity.RetiradaEmbeddable toRetirada(CobCreateRequestDto.RetiradaDto dto);

	CobEntity.SaqueEmbeddable toSaque(CobCreateRequestDto.SaqueDto dto);
}
