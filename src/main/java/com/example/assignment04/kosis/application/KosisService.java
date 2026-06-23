package com.example.assignment04.kosis.application;

// KosisApiClient에서 받아온 api를 service로직에서 처리할거임
//  1. KosisApiClient 주입받기
//  2. KosisApiClient로 KOSIS 원본 데이터 리스트 가져오기
//  3. 그중 C1_NM이 "전체"인 데이터만 필터링
//  4. KosisStatisticResponseDto를 RegularSportsParticipationResponseDto로 변환
//  5. unitNm이 "명%"이면 "%"로 바꿔서 넣기
//  6. 변환된 List를 Controller에 반환


import com.example.assignment04.kosis.client.KosisApiClient;
import com.example.assignment04.kosis.dto.KosisStatisticResponseDto;
import com.example.assignment04.kosis.dto.RegularSportsParticipationResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KosisService {

    private final KosisApiClient kosisApiClient; // kosisApiclient 주입받기

    public List<RegularSportsParticipationResponseDto> getRegularSportsParticipation() { // dto를 사용자에게 보여줄 dto로 변환하기
        List<KosisStatisticResponseDto> statistics = kosisApiClient.getRegularSportsParticipation();

        return statistics.stream()
            .filter(statistic -> "전체".equals(statistic.c1Nm()))
            .map(statistic -> new RegularSportsParticipationResponseDto(
                statistic.prdDe(),
                statistic.c1Nm(),
                statistic.dt(),
                convertUnit(statistic.unitNm())
            ))
            .toList();

    }

    private String convertUnit(String unit) {
        if ("명%".equals(unit)) {
            return "%";
        }
        return unit;
    }
}



