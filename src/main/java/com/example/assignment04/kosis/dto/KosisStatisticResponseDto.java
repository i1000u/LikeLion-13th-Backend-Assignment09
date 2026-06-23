package com.example.assignment04.kosis.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// KOSIS API 원본 응답을 받는 DTO
@JsonIgnoreProperties(ignoreUnknown = true) //Json에 DTO가 없는 필드가 있어도 무시해라(오류방지)
public record KosisStatisticResponseDto(
    @JsonProperty("C1_OBJ_NM")
    String c1ObjNm, // 분류명

    @JsonProperty("DT")
    String dt, // 통계값

    @JsonProperty("PRD_DE")
    String prdDe, // 기준 연도

    @JsonProperty("C1_NM")
    String c1Nm, // 분류값

    @JsonProperty("UNIT_NM")
    String unitNm, // 단위

    @JsonProperty("TBL_ID")
    String tblId, // 통계표 ID

    @JsonProperty("ITM_NM")
    String itmNm, // 항목명

    @JsonProperty("TBL_NM")
    String tblNm // 통계표 이름
) {
}
