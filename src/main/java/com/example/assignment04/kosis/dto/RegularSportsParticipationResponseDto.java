package com.example.assignment04.kosis.dto;

//사용자에게 반환할 참여율 DTO( KosisStatisticResponseDto -> Json 필드를 받아오는 DTO, 이 클래스는 사용자에게 보여줄 원본 데이터 가공한 DTO)
public record RegularSportsParticipationResponseDto(
    String year,              // 연도
    String category,          // 분류값
    String participationRate, // 참여율
    String unit               // 단위

) {
}
