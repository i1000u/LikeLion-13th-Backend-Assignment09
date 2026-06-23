package com.example.assignment04.kosis.api;


import com.example.assignment04.common.response.code.SuccessCode;
import com.example.assignment04.common.template.ApiResTemplate;
import com.example.assignment04.kosis.application.KosisService;
import com.example.assignment04.kosis.dto.RegularSportsParticipationResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/kosis")
public class KosisController {

    private final KosisService kosisService;

    @GetMapping("/regular-sports-participation")
    public ApiResTemplate<List<RegularSportsParticipationResponseDto>> getRegularSportsParticipation() {
        List<RegularSportsParticipationResponseDto> response = kosisService.getRegularSportsParticipation();

        return ApiResTemplate.successWithContent(SuccessCode.KOSIS_DATA_FOUND_SUCCESS, response);
    }
}
